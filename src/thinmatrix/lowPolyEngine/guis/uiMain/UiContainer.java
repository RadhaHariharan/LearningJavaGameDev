package thinmatrix.lowPolyEngine.guis.uiMain;

import thinmatrix.lowPolyEngine.guis.uiComponent.UiComponent;

public class UiContainer extends UiComponent{
	
	protected UiContainer(){
		super.forceInitialization(0, 0, 1, 1);
	}

	@Override
	protected void init() {

	}

	@Override
	protected void updateSelf() {

	}

	@Override
	public boolean isMouseOver() {
		for(UiComponent child : super.getChildren()) {
			if(child.isMouseOver()) {
				return true;
			}
		}
		return false;
	}
	
	

}
