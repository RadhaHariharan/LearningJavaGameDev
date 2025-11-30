package thinmatrix.lowPolyEngine.guis.uiComponent;

import thinmatrix.lowPolyEngine.guis.constraints.TextHeightConstraint;
import thinmatrix.lowPolyEngine.guis.layout.BaseLayout;
import thinmatrix.lowPolyEngine.guis.text.basics.Text;
import thinmatrix.lowPolyEngine.guis.transitions.Animator;
import thinmatrix.lowPolyEngine.guis.uiMain.Ui;
import thinmatrix.lowPolyEngine.inputsOutputs.userInputs.Mouse;
import thinmatrix.lowPolyEngine.inputsOutputs.userInputs.MouseButton;

import java.util.ArrayList;
import java.util.List;

public abstract class UiComponent {

	public final UiPositioner positioning;
	public final AlphaControl alpha;
	public final UiDisplayer displayer;
	Animator animator = null;// does lazy init even work - getAnim() is called in displayer. Maybe just init
	// in constructor?

	protected UiComponent parent;

	private final List<UiComponent> children = new ArrayList<>();
	private final List<UiComponent> childrenToAdd = new ArrayList<>();
	private final List<UiComponent> childrenToRemove = new ArrayList<>();

	private boolean initialized = false;// true after adding to parent and having screen space and alpha calced
	private boolean reloadOnSizeChange = false;
	private boolean baseMouseoverOnChildren = false;

	private ClippingBounds clippingBounds = null;

	private List<BaseLayout> layouts;

	private boolean shown = true;// This component's self shown state. Not affected by parent's shown state.
	private boolean visible = true;// This component's shown state, affected by all parents' shown state.

	private boolean manualLevelSet = false;
	private int level = 0;

	public UiComponent() {
		this.positioning = new UiPositioner(this);
		this.alpha = new AlphaControl(this);
		this.displayer = new UiDisplayer(this);
	}

	public <T extends BaseLayout> T registerLayout(T layout) {
		if(layouts == null){
			layouts = new ArrayList<>();
		}
		layouts.add(layout);
		return layout;
	}

	// ***************ADD SHOW HIDE REMOVE**************

	public void add(UiComponent component, UiConstraints constraints) {
		component.parent = this;
		component.positioning.setConstraints(constraints);
		if (initialized) {
			component.doSetUp();
		} else {
			childrenToAdd.add(component);
		}
	}

	public void addInStyle(UiComponent component, UiConstraints constraints) {
		if (!initialized)
			throw new IllegalStateException(
					"Cannot add in style to a parent component that hasn't yet been initialized.");
		add(component, constraints);
		component.displayer.displayOnInit();// TODO maybe not displayed by default, then just call display here?
	}

	public void addText(Text text, UiConstraint x, UiConstraint y, UiConstraint width) {
		UiConstraints constraints = new UiConstraints();
		constraints.setX(x);
		constraints.setY(y);
		constraints.setWidth(width);
		constraints.setHeight(new TextHeightConstraint());
		add(text, constraints);
	}

	/**
	 * Instantly puts the component in a displayed or undisplayed state, without the transition. Often used for
	 * resetting a UI panel to have its original contents
	 *
	 * @param displayed true to display, false to undisplay
	 */
	public void setDisplayed(boolean displayed) {
		show(displayed);
		displayer.setDisplayed(displayed);
	}

	/**
	 * Directly and instantly removes a Ui component (and all its children). A preferred way of removing a component is
	 * to use the {@link #close()} method. The component is deleted after this call and so shouldn't be used again.
	 */
	public void remove() {
		if (!initialized)
			return;
		show(false);
		parent.childrenToRemove.add(this);
	}

	/**
	 * The recommended way of removing a UI component or panel. This will remove the component from its parent after
	 * doing any un-displaying animations. The component should not be used again after calling this - it will be
	 * deleted.
	 */
	public void close() {
		displayer.close();
	}

	/**
	 * Clips all the component's children to the bounds of this component. This is useful for things like scroll
	 * panels.
	 */
	public void clipChildrenToBounds() {
		ClippingBounds bounds = new ClippingBounds(positioning.screenSpace);
		setClippingBounds(bounds);
	}

	/**
	 * Clips this component and its children to the shape of a guide component.
	 *
	 * @param guide The component to clip to.
	 */
	public void clipToGuideBounds(UiComponent guide) {
		ClippingBounds bounds = new ClippingBounds(guide.positioning.screenSpace);
		setClippingBounds(bounds);
	}

	/**
	 * Sets the clipping bounds for this component and all its children. Will be applied to all future children (and
	 * their children etc) too. Currently, doesn't support nested clipping bounds, and would overwrite any existing.
	 *
	 * @param bounds The clipping bounds to use.
	 */
	private void setClippingBounds(ClippingBounds bounds) {
		this.clippingBounds = bounds;
		for (UiComponent child : children) {
			child.setClippingBounds(bounds);
		}
	}

	protected ClippingBounds getClippingBounds() {
		return clippingBounds;
	}

	public void show(boolean show) {
		if (shown == show)
			return;
		this.shown = show;
		changeVisibility(parent == null || parent.visible);
	}

	private void changeVisibility(boolean parentVisibility) {
		boolean newVisibility = shown && parentVisibility;
		if (newVisibility == visible)
			return;
		setVisibility(newVisibility);
		for (UiComponent child : children) {
			child.changeVisibility(visible);
		}
	}

	/**
	 * This is called when the visibility of this component changes. Essentially, if the "shown" value of this component
	 * or any of its parents higher up in the heirarchy changes.This refers to any change in visibility, whether the
	 * component is added, removed, shown or not, displayed or not (or a parent is any of the above). If the component
	 * is removed from rendering (or added to rendering) for any reason, this gets called. Does not include changes in
	 * alpha or going off-screen as the component would still be sent to the renderer in those cases.
	 *
	 * @param newVisibility The new visibility of this component.
	 */
	protected void setVisibility(boolean newVisibility) {
		this.visible = newVisibility;
	}

	/**
	 * @return The shown state of this component and this component only, regardless of the shown state of parent
	 * components. This can be true but the component is still hidden, due to parents being hidden. To test if this
	 * component is at all visible, use the isVisible() method.
	 */
	public boolean isShown() {
		return shown;
	}

	/**
	 * @return true if this component will be rendered. If any parent components are hidden then this component will not
	 * be visible. It however does not take into account whether this component is cut off by the scissor test or off
	 * the limits of the screen (as it will still be sent to the renderer).
	 */
	public boolean isVisible() {
		return visible;
	}

	public void display(boolean display) {
		displayer.display(display);
	}

	public void toggleDisplay(){
		display(!isDisplayed());
	}

	public boolean isDisplayed() {
		return displayer.isDisplayed();
	}

	// *******************ANIMATION****************

	private void updateAnimation(float delta) {
		if (animator != null) {
			animator.update(delta);
		}

	}

	public Animator getAnimator() {
		if (animator == null) {
			this.animator = new Animator(this);
		}
		return animator;
	}

	// ****************************

	public boolean isInitialized() {
		return initialized;
	}

	public boolean isClickedOn(MouseButton button) {
		Mouse mouse = Ui.getMouse();
		return isMouseOver() && mouse.isClickEvent(button);
	}

	public void setReloadOnSizeChange() {
		this.reloadOnSizeChange = true;
	}

	private void removeOldComponents() {
		if (childrenToRemove.isEmpty())
			return;
		int index = 0;
		while (index < childrenToRemove.size()) {
			UiComponent component = childrenToRemove.get(index++);
			children.remove(component);
			component.delete();
		}
		onChildrenRemoved();
		childrenToRemove.clear();
	}

	/**
	 * Called when children are removed from this component. Called once in a frame, regardless of how many children are
	 * removed. Would also be called during a reload(). Can be overridden to provide functionality on the removal of a
	 * child (e.g. recalculate scroll bar when an item is removed).
	 */
	protected void onChildrenRemoved() {

	}

	/**
	 * Used to initialize the container component, the parent of all UI components. Has to be initialized this way as it
	 * doesn't have a parent.
	 *
	 * @param absX      the absolute x position of the component.
	 * @param absY      the absolute y position of the component.
	 * @param absWidth  the absolute width of the component.
	 * @param absHeight the absolute height of the component.
	 */
	protected void forceInitialization(float absX, float absY, float absWidth, float absHeight) {
		Dimensions screenSpace = positioning.screenSpace;
		screenSpace.set(absX, absY, absWidth, absHeight);
		this.initialized = true;
	}

	protected abstract void init();

	protected void getRenderData(UiRenderBundle renderData) {
		// usually empty. Override in sub class if providing some render capability.
	}

	/**
	 * Gets called when a component is removed and will not be reused. Basically just needed to delete text VAOs from
	 * memory.
	 */
	public void delete() {
		if(layouts != null) {
			for(BaseLayout layout : layouts) {
				layout.removeChangeListener();
			}
		}
		for (UiComponent component : children) {
			component.delete();
		}
		for (UiComponent component : childrenToAdd) {
			component.delete();
		}
		for (UiComponent component : childrenToRemove) {
			component.delete();
		}
	}

	public List<UiComponent> getChildren() {
		return children;
	}

	public UiComponent getParent() {
		return parent;
	}

	public final void getRenderDataFromUi(UiRenderBundle renderData){
		if(!shown)
			return;
		getRenderData(renderData);
		for(UiComponent child : children){
			child.getRenderDataFromUi(renderData);
		}

	}

	public final void update(float delta, boolean parentsDisplayed) {
		if (!shown)// TODO maybe !visible? But would that affect displaying stuff below?
			return;

		if (displayer.isDisplayed() && parentsDisplayed)
			updateSelf();
		updateAnimation(delta);
		displayer.update();

		removeOldComponents();
		int index = 0;
		while (index < children.size()) {// TODO look into a better way of doing this
			children.get(index++).update(delta, displayer.isDisplayed() && parentsDisplayed);
		}
	}

	/**
	 * Switch out this component for another component. This component is undisplayed and then (after the transition)
	 * the new component is displayed. This method does not add the new component to the parent, it just displays it.
	 *
	 * @param newComponent       the new component to display. Must have already been added to the parent!
	 * @param removeOldComponent Whether this component should be permanently removed after the transition.
	 */
	public void replaceInStyle(UiComponent newComponent, boolean removeOldComponent) {
		displayer.undisplayThenDisplay(newComponent, removeOldComponent);
	}

	public void replace(UiComponent component) {
		remove();
		parent.add(component, positioning.getConstraints());
	}

	protected abstract void updateSelf();

	public void clear() {
		childrenToAdd.clear();
		for (UiComponent child : children) {
			child.remove();
		}
	}

	public void clearInStyle() {
		for (UiComponent child : children) {
			child.close();
		}
	}

	public final void notifyDimensionChange(boolean scaleChange) {
		notifyDimensionChange(scaleChange, false);
	}

	public void notifyDimensionChange(boolean scaleChange, boolean modifierChange) {
		positioning.notifyDimensionChange(scaleChange);
		if (scaleChange && reloadOnSizeChange && !modifierChange) {
			reload();
			return;
		}
		for (UiComponent child : children) {
			child.notifyDimensionChange(scaleChange, modifierChange);
		}
	}

	/**
	 * When this component is checked for mouseover, it will test whether the mouse cursor is within any of the children
	 * of this component, rather that the testing against dimensions of this component itself. Useful for if the
	 * component has any "holes" in it, of if some children lie outside the bounds of this component.
	 */
	protected void testMouseoverOnChildren() {
		this.baseMouseoverOnChildren = true;
	}

	public boolean isMouseOver() {
		if (!Ui.isMouseEnabled() || !isShown()) {
			return false;
		}
		Mouse mouse = Ui.getMouse();
		boolean mousedOver = baseMouseoverOnChildren ? isMouseOverChildren()
				: isMouseCursorWithinUiBounds(mouse.getX(), mouse.getY());
		return mousedOver && mouseWithinClippingBounds(mouse);
	}

	private boolean mouseWithinClippingBounds(Mouse mouse) {
		if (clippingBounds == null)
			return true;
		return clippingBounds.screenSpace.contains(mouse.getX(), mouse.getY());
	}

	protected boolean isMouseOverChildren() {
		for (UiComponent child : getChildren()) {
			if (child.isMouseOver())
				return true;
		}
		return false;
	}

	protected boolean isMouseCursorWithinUiBounds(float mouseX, float mouseY) {
		Dimensions screenSpace = positioning.screenSpace;
		return screenSpace.contains(mouseX, mouseY);
	}

	public void setLevel(int level) {
		this.level = level;
		this.manualLevelSet = true;
		for (UiComponent child : children) {
			if (!child.manualLevelSet) {
				child.setLevelFromParent(level);
			}
		}
	}

	private void setLevelFromParent(int level){
		this.level = level;
		for (UiComponent child : children) {
			if (!child.manualLevelSet) {
				child.setLevelFromParent(level);
			}
		}
	}

	public void resetLevel(){
		this.manualLevelSet = false;
		setLevelFromParent(parent.level);
	}

	public int getLevel() {
		return level;
	}

	public void reload() {
		clear();
		initComponent();
	}

	private void doSetUp() {
		parent.children.add(this);
		this.level = (manualLevelSet) ? this.level : parent.level;
		if (clippingBounds == null) {
			this.clippingBounds = parent.clippingBounds;
		}
		positioning.notifyDimensionChange(true);
		alpha.calcTotalAlpha();
		setVisibility(parent.visible && shown);
		this.initialized = true;
		initComponent();
		initAllChildren();
		// notify parent constraints of new child
	}

	private void initComponent(){
		if(layouts!=null){
			for(BaseLayout layout : layouts) {
				layout.initializeLayout();
			}
		}
		init();
	}

	private void initAllChildren() {
		for (UiComponent child : childrenToAdd) {
			child.doSetUp();
		}
		childrenToAdd.clear();
	}

}
