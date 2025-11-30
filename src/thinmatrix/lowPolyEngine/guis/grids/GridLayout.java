package thinmatrix.lowPolyEngine.guis.grids;

import thinmatrix.lowPolyEngine.guis.constraints.PixelConstraint;
import thinmatrix.lowPolyEngine.guis.uiComponent.UiComponent;
import thinmatrix.lowPolyEngine.guis.uiComponent.UiConstraints;

public class GridLayout {
	
	private UiComponent container;
	
	private final int itemWidth, itemHeight;
	
	private final int itemPad;
	private int outerPadX, outerPadY;
	
	private int itemsPerRow;
	private float actualPadding;
	private int itemCount = 0;
	
	public GridLayout(int itemWidth, int itemHeight, int outerPad, int padding) {
		this.itemWidth = itemWidth;
		this.itemHeight = itemHeight;
		this.itemPad = padding;
		this.outerPadX = outerPad;
		this.outerPadY = outerPad;
	}
	
	public void init(UiComponent container) {
		this.container = container;
		float innerWidth = (float)container.positioning.getPixelWidth() - (outerPadX*2f + itemWidth);
		float itemAndGapWidth = itemWidth + itemPad;
		this.itemsPerRow = (int) (1 + innerWidth/itemAndGapWidth);
		float remainingSpace = (float)container.positioning.getPixelWidth() - (outerPadX*2f + itemsPerRow * itemWidth);
		this.actualPadding = remainingSpace / (itemsPerRow - 1);
	}

	public void setOuterPadX(int outerPadX) {
		this.outerPadX = outerPadX;
	}

	public void setOuterPadY(int outerPadY) {
		this.outerPadY = outerPadY;
	}

	public void addItem(UiComponent item, int position) {
		int row = position/itemsPerRow;
		int col = position%itemsPerRow;
		UiConstraints cons = createConstraints(col, row);
		container.add(item, cons);
		itemCount++;
	}
	
	public void addItem(UiComponent item) {
		int position = itemCount;
		int row = position/itemsPerRow;
		int col = position%itemsPerRow;
		UiConstraints cons = createConstraints(col, row);
		container.add(item, cons);
		itemCount++;
	}
	
	private UiConstraints createConstraints(int col, int row) {
		UiConstraints cons = new UiConstraints();
		cons.setX(new PixelConstraint((int) (outerPadX + col * (itemWidth + actualPadding))));
		cons.setY(new PixelConstraint((int) (outerPadY + row * (itemHeight + actualPadding))));
		cons.setWidth(new PixelConstraint(itemWidth));
		cons.setHeight(new PixelConstraint(itemHeight));
		return cons;
	}

}
