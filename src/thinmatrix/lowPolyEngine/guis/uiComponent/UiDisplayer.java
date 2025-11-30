package thinmatrix.lowPolyEngine.guis.uiComponent;

import thinmatrix.lowPolyEngine.guis.transitions.AnimationBlueprint;
import thinmatrix.toolbox.misc.Listener;
import thinmatrix.toolbox.misc.ListenerSet;

/**
 * Handles the displaying and undisplaying process of a UI component, such as the display transitions and making the
 * component visible/hidden at the right times during (un)displaying. This class is used by the {@link UiComponent}.
 */
public class UiDisplayer {

	private final UiComponent component;

	private final ListenerSet onUndisplayListeners = new ListenerSet();
	private AnimationBlueprint displayTransition;
	private float displayDelay;
	private float hideDelay;

	private boolean removeFlag = false;
	private boolean displayed = true;

	private UiComponent replacement;

	protected UiDisplayer(UiComponent component) {
		this.component = component;
	}

	void displayOnInit() {
		this.displayed = false;
		display(true);
	}

	boolean isDisplayed() {
		return displayed;
	}

	void setDisplayed(boolean displayed){
		this.displayed = displayed;
		this.replacement = null;//needed?
		if(displayed) {//this moves the component to its usual, un-transitioned position
			component.getAnimator().removeAnimation(displayTransition);
		}
	}

	/**
	 * Undisplays this component first. Once the transition is finished it will display the new component. The new
	 * component must already be initialized! This does not add the new component, just displays it. Any further calls
	 * to display or undisplay this component will cancel the replacement.
	 *
	 * @param newComponent An already initialized component to be displayed once this component is undisplayed.
	 * @param removeFlag   Whether this component should be permanently removed from the parent after it is
	 *                     undisplayed.
	 */
	void undisplayThenDisplay(UiComponent newComponent, boolean removeFlag) {
		if (removeFlag) {
			close();
		} else {
			display(false);
		}
		this.replacement = newComponent;
	}

	void display(boolean display) {

		if (display == this.displayed)
			return;
		this.displayed = display;
		if (display) {
			component.show(true);
		} else {
			onUndisplayListeners.notifyListeners();
		}
		doTransition(display, 0, true);
	}

	void close() {
		//TODO if no transitions to do, remove immediately (but then be careful with replaceWith() and not having the replacement ready yet)
		this.removeFlag = true;
		display(false);
		//update();
	}

	void update() {
		if (!displayed && isTransitionFinished()) {
			completeUndisplay();
		}
	}

	private void completeUndisplay(){
		component.show(false);
		if (replacement != null) {
			replacement.display(true);
			this.replacement = null;
		}
		if (removeFlag) {
			component.remove();
		}
	}

	/**
	 * Provide functionality that will get carried out when the component is un-displayed.
	 *
	 * @param closureListener the functionality to be carried out.
	 */
	public void onClosure(Listener closureListener) {
		onUndisplayListeners.addListener(closureListener);
	}

	/**
	 * Sets a transition animation that will play when this component is displayed or un-displayed. This animation plays
	 * forward when the component gets hidden, and is played in reverse when the component gets displayed.
	 *
	 * @param displayTransition The transition animation.
	 */
	public void setTransition(AnimationBlueprint displayTransition) {
		this.displayTransition = displayTransition;
		this.displayDelay = 0;
		this.hideDelay = 0;
	}

	public void setTransition(AnimationBlueprint displayTransition, float displayDelay, float hideDelay) {
		this.displayTransition = displayTransition;
		this.displayDelay = displayDelay;
		this.hideDelay = hideDelay;
	}

	void doTransition(boolean display, float parentDelay, boolean head) {
		this.replacement = null;
		if (!component.isShown() || (!this.displayed && !head))
			return;
		float totalDelay = parentDelay + (display ? displayDelay : hideDelay);
		if (displayTransition != null) {
			component.getAnimator().applyTransition(displayTransition, display, totalDelay);
		}
		for (UiComponent child : component.getChildren()) {
			child.displayer.doTransition(display, totalDelay, false);
		}
	}

	private boolean hasTransition() {
		return displayTransition != null;
	}

	public boolean isTransitionFinished() {
		if (component.isShown() && hasTransition() && component.getAnimator().isDoingAnimation(displayTransition))
			return false;
		for (UiComponent child : component.getChildren()) {
			if (!child.displayer.isTransitionFinished())
				return false;
		}
		return true;
	}

}
