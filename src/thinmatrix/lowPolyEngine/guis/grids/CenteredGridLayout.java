package thinmatrix.lowPolyEngine.guis.grids;

import thinmatrix.lowPolyEngine.guis.constraints.ConstraintUtils;
import thinmatrix.lowPolyEngine.guis.uiComponent.UiComponent;
import thinmatrix.lowPolyEngine.guis.uiComponent.UiConstraints;

/**
 * A grid layout that can be given the parent width and item count before
 * initialization, so that the height can be predetermined. Items are arranged in centered rows. Item dimensions are
 * set, as are inner padding values. The outer padding is therefore flexible.
 * flexible.
 *
 */
public class CenteredGridLayout implements IGridLayout{
	
	private final int innerPad;
	private final int topPad;
	private final int itemWidth;
	private final int itemHeight;
	private final int rows;
	private final int maxItemsPerRow;
	private final int fullRowStartX;
	private final int lastRowStartX;
	private final int bottomPad;

	private UiComponent parent;
	private int index = 0;
	
	public CenteredGridLayout(int itemWidth, int itemHeight, int innerPadding, int minOuterPadding, int itemCount, int parentWidth, int topPad, int bottomPad) {
		this.innerPad = innerPadding;
		this.itemWidth = itemWidth;
		this.topPad = topPad;
		this.itemHeight = itemHeight;
		this.maxItemsPerRow = (parentWidth - 2*minOuterPadding + innerPadding) / (itemWidth + innerPadding);
		this.rows = (int) Math.ceil((float)itemCount / maxItemsPerRow);
		int itemsInLastRow = itemCount - (rows-1) * maxItemsPerRow;
		this.fullRowStartX = (parentWidth - maxItemsPerRow * (itemWidth + innerPadding) + innerPadding) / 2;
		this.lastRowStartX = (parentWidth - itemsInLastRow * (itemWidth + innerPadding) + innerPadding) / 2;
		this.bottomPad = bottomPad;
	}

	@Override
	public void init(UiComponent parent) {
		this.parent = parent;
	}

	@Override
	public void addItem(UiComponent item){
		int row = index / maxItemsPerRow;
		int col = index % maxItemsPerRow;
		int rowStart = row == rows-1 ? lastRowStartX : fullRowStartX;
		int x = rowStart + col * (itemWidth + innerPad);
		int y = topPad + row * (itemHeight + innerPad);
		UiConstraints cons = ConstraintUtils.getPixel(x, y, itemWidth, itemHeight);
		parent.add(item, cons);
		index++;
	}

	@Override
	public void addItem(int index, UiComponent item) {
		this.index = index;
		addItem(item);
	}

	@Override
	public int getHeightPx() {
		return topPad + rows * itemHeight + (rows-1) * innerPad + bottomPad;
	}

}
