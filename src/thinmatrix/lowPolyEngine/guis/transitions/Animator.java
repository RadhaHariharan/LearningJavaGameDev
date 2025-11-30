package thinmatrix.lowPolyEngine.guis.transitions;

import thinmatrix.lowPolyEngine.guis.uiComponent.UiComponent;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;

public class Animator {

	private final UiComponent component;
	private final Map<AnimationBlueprint, Animation> animations = new HashMap<>();

	private boolean posChange = false;
	private boolean scaleChange = false;
	private boolean alphaChange = false;
	private float xValue, yValue, width, height, alpha;

	public Animator(UiComponent component) {
		this.component = component;
		resetValues();
	}

	public void applyTransition(AnimationBlueprint animBlueprint, boolean reverse, float delay) {
		Animation oldAnim = animations.remove(animBlueprint);
		Animation newAnim = animBlueprint.createInstance(oldAnim, reverse, delay);
		animations.put(animBlueprint, newAnim);
	}

	public void doEffect(EffectBlueprint effectBlueprint) {
		Animation oldEffect = animations.remove(effectBlueprint);
		Animation newAnim = effectBlueprint.createInstance(oldEffect, false, 0);
		animations.put(effectBlueprint, newAnim);
	}
	
	public void doEffect(EffectBlueprint effectBlueprint, float delay) {
		Animation oldEffect = animations.remove(effectBlueprint);
		Animation newAnim = effectBlueprint.createInstance(oldEffect, false, delay);
		animations.put(effectBlueprint, newAnim);
	}

	public void stopEffect(EffectBlueprint effectBlueprint) {
		Effect effect = (Effect) animations.get(effectBlueprint);
		if (effect == null)
			return;
		effect.stop();
	}

	public void removeAnimation(AnimationBlueprint animBlueprint) {
		Animation animation = animations.remove(animBlueprint);
		if(animation == null)
			return;
		// TODO only change the relevant flags
		posChange = true;
		scaleChange = true;
		alphaChange = true;
	}

	public boolean isDoingAnimation(AnimationBlueprint animBlueprint) {
		Animation animation = animations.get(animBlueprint);
		if (animation == null) {
			return false;
		}
		return !animation.hasFinished();
	}

	public void update(float delta) {
		if (animations.isEmpty() && !posChange && !scaleChange && !alphaChange) {
			return;
		}
		resetValues();
		Iterator<Entry<AnimationBlueprint, Animation>> iterator = animations.entrySet().iterator();
		while (iterator.hasNext()) {
			updateNextAnimation(iterator, delta);
		}
		updateComponentAsNecessary();
		resetFlags();
	}

	private void updateComponentAsNecessary() {
		if (posChange || scaleChange) {
			component.notifyDimensionChange(scaleChange, true);
		}
		if (alphaChange) {
			component.alpha.notifyTotalAlphaChange();
		}
	}

	private void updateNextAnimation(Iterator<Entry<AnimationBlueprint, Animation>> iterator, float delta) {
		Animation animation = iterator.next().getValue();
		animation.update(delta, this);
		if (animation.shouldBeRemoved()) {
			iterator.remove();
		}
	}

	private void resetValues() {
		this.xValue = 0;
		this.yValue = 0;
		this.width = 1;
		this.height = 1;
		this.alpha = 1;
	}

	private void resetFlags() {
		// TODO The whole flag thing is a bit wrong - ideally would check if there has
				// been any change since last frame. All values being 0 could also be a
				// scale/pos change, if last frame they weren't 0.
		this.posChange = false;
		this.scaleChange = false;
		this.alphaChange = false;
	}

	public float getX() {
		return xValue;
	}

	protected void applyX(float xValue, boolean change) {
		this.xValue += xValue;
		this.posChange |= change;
	}

	public float getY() {
		return yValue;
	}

	protected void applyY(float yValue, boolean change) {
		this.yValue += yValue;
		this.posChange |= change;
	}

	public float getWidth() {
		return width;
	}

	protected void applyWidth(float width, boolean change) {
		this.width *= width;
		this.scaleChange |= change;
		this.posChange |= change;
	}

	public float getHeight() {
		return height;
	}

	protected void applyHeight(float height, boolean change) {
		this.height *= height;
		this.scaleChange |= change;
		this.posChange |= change;
	}

	public float getAlpha() {
		return alpha;
	}

	public void applyAlpha(float alpha, boolean change) {
		this.alpha *= alpha;
		this.alphaChange = change;
	}

}
