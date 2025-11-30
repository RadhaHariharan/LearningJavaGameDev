package thinmatrix.lowPolyEngine.guis.grids;

import thinmatrix.lowPolyEngine.guis.constraints.ConstraintUtils;
import thinmatrix.lowPolyEngine.guis.uiComponent.UiComponent;

/**
 * A grid layout that can be given the parent width and item count before
 * initialization, so that the height can be predetermined. Items are arranged in rows. Item dimensions are
 * set, as are outer padding values. The inner padding is therefore flexible (bigger than a predefined minimum).
 * The final line of items is left-aligned.
 *
 */
public class LeftGridLayout implements IGridLayout{

	private final int topPad;
	private final int bottomPad;
	private final int minInnerPad;
	private final float innerPad;
	private final int outerPad;
	private final int itemWidth;
	private final int itemHeight;
	private final int rows;
	private final int maxItemsPerRow;
	private final int parentWidth;

	private UiComponent parent;
	private int index = 0;

	public LeftGridLayout(int itemWidth, int itemHeight, int minInnerPadding, int fixedOuterPadding, int itemCount, int parentWidth, int topPad) {
		this(itemWidth, itemHeight, minInnerPadding, fixedOuterPadding, itemCount, parentWidth, topPad, 0);
	}

	public LeftGridLayout(int itemWidth, int itemHeight, int minInnerPadding, int fixedOuterPadding, int itemCount, int parentWidth, int topPad, int bottomPad) {
		this.outerPad = fixedOuterPadding;
		this.itemWidth = itemWidth;
		this.parentWidth = parentWidth;
		this.minInnerPad = minInnerPadding;
		this.topPad = topPad;
		this.bottomPad = bottomPad;
		this.itemHeight = itemHeight;
		this.maxItemsPerRow = (parentWidth - 2*fixedOuterPadding + minInnerPadding) / (itemWidth + minInnerPadding);
		this.rows = (int) Math.ceil((float)itemCount / maxItemsPerRow);
		this.innerPad = (float) (parentWidth - 2 * fixedOuterPadding - maxItemsPerRow * itemWidth) / (maxItemsPerRow - 1);
	}

	@Override
	public void init(UiComponent parent) {
		this.parent = parent;
		this.index = 0;
		if((int)parent.positioning.getPixelWidth() != parentWidth)
			throw new IllegalStateException("Parent width does not match the width given to the layout.");
	}

	@Override
	public void addItem(UiComponent item) {
		int row = index / maxItemsPerRow;
		int col = index % maxItemsPerRow;
		int x = Math.round(outerPad + col * (itemWidth + innerPad));
		int y = topPad + row * (itemHeight + minInnerPad);//TODO minInner or actual inner pad? Change below if changed!
		parent.add(item, ConstraintUtils.getPixel(x, y, itemWidth, itemHeight));
		index++;
	}

	@Override
	public void addItem(int index, UiComponent item) {
		this.index = index;
		addItem(item);
	}

	@Override
	public int getHeightPx() {
		return topPad + bottomPad + rows * itemHeight + (rows-1) * minInnerPad;//TODO minInner or actual inner pad? same as above!
	}


}
