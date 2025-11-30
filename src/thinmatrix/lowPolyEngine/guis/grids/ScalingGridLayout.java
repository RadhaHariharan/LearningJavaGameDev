package thinmatrix.lowPolyEngine.guis.grids;

import thinmatrix.lowPolyEngine.guis.constraints.PixelConstraint;
import thinmatrix.lowPolyEngine.guis.uiComponent.UiComponent;
import thinmatrix.lowPolyEngine.guis.uiComponent.UiConstraints;

/**
 * A layout for organizing square components in a grid. The min padding and
 * number of rows and columns are fixed, and the size of the grid components
 * scale to fill the space.
 *
 */
public class ScalingGridLayout {
	//TODO slight rounding errors cause far-side outerPadding to be a bit off
	
	private final int cols;
	private final int rows;
	private final int minOuterPadding;
	private final int innerPadding;
	
	private UiComponent container;
	private float outerPaddingX;
	private float outerPaddingY;
	private float itemSize;
	

	public ScalingGridLayout(int cols, int rows, int minOuterPadding, int innerPadding) {
		this.cols = cols;
		this.rows = rows;
		this.minOuterPadding = minOuterPadding;
		this.innerPadding = innerPadding;
	}
	
	public void init(UiComponent container) {
		this.container = container;
		float width = container.positioning.getPixelWidth() - minOuterPadding * 2;
		float height = container.positioning.getPixelHeight() - minOuterPadding * 2;
		float itemWidth = (width - innerPadding * (cols - 1))/cols;
		float itemHeight = (height - innerPadding * (rows-1))/rows;
		this.itemSize =  Math.min(itemWidth, itemHeight);
		if(itemHeight > itemWidth) {
			outerPaddingX = minOuterPadding;
			outerPaddingY = (container.positioning.getPixelHeight() - (itemSize * rows + innerPadding * (rows-1)))/2f;
		}else {
			outerPaddingX = (container.positioning.getPixelWidth() - (itemSize * cols + innerPadding * (cols-1)))/2f;
			outerPaddingY = minOuterPadding;
		}
	}
	
	public void addItem(UiComponent item, int index) {
		int row = index/cols;
		int col = index%cols;
		UiConstraints cons = createConstraints(col, row);
		container.add(item, cons);
	}
	
	private UiConstraints createConstraints(int col, int row) {
		UiConstraints cons = new UiConstraints();
		cons.setX(new PixelConstraint((int) (outerPaddingX + col * (itemSize + innerPadding))));
		cons.setY(new PixelConstraint((int) (outerPaddingY + row * (itemSize + innerPadding))));
		cons.setWidth(new PixelConstraint((int) itemSize));
		cons.setHeight(new PixelConstraint((int) itemSize));
		return cons;
	}
	
}
