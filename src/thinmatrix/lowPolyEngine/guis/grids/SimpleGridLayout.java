package thinmatrix.lowPolyEngine.guis.grids;

import thinmatrix.lowPolyEngine.guis.constraints.ConstraintUtils;
import thinmatrix.lowPolyEngine.guis.uiComponent.UiComponent;
import thinmatrix.lowPolyEngine.guis.utils.Padding;

/**
 * A simplified grid layout. Just create this in the parent's init() method and it's ready to go. Aligns items to the
 * left. Outer padding and item size is set. Inner padding is variable.
 */
public class SimpleGridLayout {

	private final int topPad;
	private final int bottomPad;
	private final int minInnerPad;
	private final float innerPad;
	private final int outerPad;
	private final int itemWidth;
	private final int itemHeight;
	private final int maxItemsPerRow;

	private final UiComponent parent;
	private int index = 0;

	public SimpleGridLayout(UiComponent parent, int itemWidth, int itemHeight, int minInnerPadding, Padding outerPadding) {
		if(!parent.isInitialized())
			throw new IllegalStateException("Parent must be initialized before creating a layout.");
		this.parent = parent;
		this.outerPad = outerPadding.sides;
		this.itemWidth = itemWidth;
		this.minInnerPad = minInnerPadding;
		this.topPad = outerPadding.top;
		this.bottomPad = outerPadding.bottom;
		this.itemHeight = itemHeight;
		int parentWidth = (int) parent.positioning.getPixelWidth();
		this.maxItemsPerRow = (parentWidth - 2*outerPad + minInnerPadding) / (itemWidth + minInnerPadding);
		this.innerPad = (float) (parentWidth - 2 * outerPad - maxItemsPerRow * itemWidth) / (maxItemsPerRow - 1);
	}

	public void addItem(UiComponent item) {
		int row = index / maxItemsPerRow;
		int col = index % maxItemsPerRow;
		int x = Math.round(outerPad + col * (itemWidth + innerPad));
		int y = topPad + row * (itemHeight + minInnerPad);//TODO minInner or actual inner pad? Change below if changed!
		parent.add(item, ConstraintUtils.getPixel(x, y, itemWidth, itemHeight));
		index++;
	}

	public void addItem(int index, UiComponent item) {
		this.index = index;
		addItem(item);
	}

	/**Gets the height of the grid's content, given the number of items.
	 * @param itemCount The number of items in the grid.
	 * @return The height of the content of the grid.
	 */
	public int getHeightPx(int itemCount) {
		int rows = (int) Math.ceil((float)itemCount / maxItemsPerRow);
		return topPad + bottomPad + rows * itemHeight + (rows-1) * minInnerPad;//TODO minInner or actual inner pad? same as above!
	}
}
