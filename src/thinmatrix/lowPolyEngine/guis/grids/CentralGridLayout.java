package thinmatrix.lowPolyEngine.guis.grids;

import thinmatrix.lowPolyEngine.guis.constraints.ConstraintUtils;
import thinmatrix.lowPolyEngine.guis.uiComponent.UiComponent;
import thinmatrix.lowPolyEngine.guis.uiComponent.UiConstraints;
import thinmatrix.lowPolyEngine.guis.utils.Padding;

/**
 * Creates a grid of items in the center of a panel. The whole thing is centered vertically, and the rows are also all
 * centered horizontally. The item size is set. A minimum outer and inner padding can be set and either can be fixed. The number of items needs to be known in advance.
 */
public class CentralGridLayout {

	//TODO need a more comprehensive grid class

	private final int topPad;
	private final int bottomPad;
	private final float innerPadding;
	private final int outerPad;
	private final int itemWidth;
	private final int itemHeight;
	private final int maxItemsPerRow;
	private final int rowCount;
	private final int fullRowStartX;
	private final int lastRowStartX;
	private final int startY;

	private final UiComponent parent;
	private int index = 0;

	public CentralGridLayout(UiComponent parent, int itemCount, int itemWidth, int itemHeight, int innerPad, Padding outerPadding, boolean fixOuterPadding, boolean centerY) {
		if (!parent.isInitialized())
			throw new IllegalStateException("Parent must be initialized before creating a layout.");
		this.parent = parent;
		this.outerPad = outerPadding.sides;
		this.itemWidth = itemWidth;

		this.topPad = outerPadding.top;
		this.bottomPad = outerPadding.bottom;
		this.itemHeight = itemHeight;
		int parentWidth = (int) parent.positioning.getPixelWidth();
		this.maxItemsPerRow = (parentWidth - 2 * outerPad + innerPad) / (itemWidth + innerPad);
		this.rowCount = (int) Math.ceil((float) itemCount / maxItemsPerRow);
		int itemsInLastRow = itemCount - (rowCount - 1) * maxItemsPerRow;
		this.innerPadding = fixOuterPadding ? (float) (parentWidth - 2 * outerPad - maxItemsPerRow * itemWidth) / (maxItemsPerRow - 1) : innerPad;
		this.fullRowStartX = fixOuterPadding ? outerPadding.sides : (parentWidth - maxItemsPerRow * (itemWidth + innerPad) + innerPad) / 2;
		this.lastRowStartX = Math.round((parentWidth - itemsInLastRow * (itemWidth + innerPadding) + innerPadding) / 2);
		int parentHeight = (int) parent.positioning.getPixelHeight() - (topPad + bottomPad);
		this.startY = centerY ? Math.round(topPad + ((parentHeight - rowCount * itemHeight - (rowCount - 1) * innerPadding) / 2)) : topPad;
	}

	//TODO so much duplicated - improved grid class needed!
	public CentralGridLayout(UiComponent parent, int itemCount, int itemWidth, int itemHeight, int innerPad, Padding outerPadding, boolean fixOuterPadding, int fixedItemsPerRow, boolean centerY) {
		if (!parent.isInitialized())
			throw new IllegalStateException("Parent must be initialized before creating a layout.");
		this.parent = parent;
		this.outerPad = outerPadding.sides;
		this.itemWidth = itemWidth;

		this.topPad = outerPadding.top;
		this.bottomPad = outerPadding.bottom;
		this.itemHeight = itemHeight;
		int parentWidth = (int) parent.positioning.getPixelWidth();
		this.maxItemsPerRow = fixedItemsPerRow;
		this.rowCount = (int) Math.ceil((float) itemCount / maxItemsPerRow);
		int itemsInLastRow = itemCount - (rowCount - 1) * maxItemsPerRow;
		this.innerPadding = fixOuterPadding ? (float) (parentWidth - 2 * outerPad - maxItemsPerRow * itemWidth) / (maxItemsPerRow - 1) : innerPad;
		this.fullRowStartX = fixOuterPadding ? outerPadding.sides : (parentWidth - maxItemsPerRow * (itemWidth + innerPad) + innerPad) / 2;
		this.lastRowStartX = Math.round((parentWidth - itemsInLastRow * (itemWidth + innerPadding) + innerPadding) / 2);
		int parentHeight = (int) parent.positioning.getPixelHeight() - (topPad + bottomPad);
		this.startY = centerY ? Math.round(topPad + ((parentHeight - rowCount * itemHeight - (rowCount - 1) * innerPadding) / 2)) : topPad;
	}

	public CentralGridLayout(UiComponent parent, int itemCount, int itemWidth, int itemHeight, int innerPadding, Padding outerPadding) {
		this(parent, itemCount, itemWidth, itemHeight, innerPadding, outerPadding, false, true);
	}

	public int getPixelHeight(){
		return (int) (topPad + rowCount * itemHeight + (rowCount - 1) * innerPadding + bottomPad);

	}

	public void addItem(UiComponent item) {
		int row = index / maxItemsPerRow;
		int col = index % maxItemsPerRow;
		int rowStart = row == rowCount - 1 ? lastRowStartX : fullRowStartX;
		int x = Math.round(rowStart + col * (itemWidth + innerPadding));
		int y = Math.round(startY + row * (itemHeight + innerPadding));
		UiConstraints cons = ConstraintUtils.getPixel(x, y, itemWidth, itemHeight);
		parent.add(item, cons);
		index++;
	}

}
