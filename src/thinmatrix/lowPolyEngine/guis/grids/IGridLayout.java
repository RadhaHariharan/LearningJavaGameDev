package thinmatrix.lowPolyEngine.guis.grids;

import thinmatrix.lowPolyEngine.guis.uiComponent.UiComponent;

public interface IGridLayout {

	void init(UiComponent parent);
	void addItem(UiComponent item);
	void addItem(int index, UiComponent item);

	/**Gets the height of the grid's content. Can be called at any time, even before initialization.
	 * @return The height of the content of the grid.
	 */
	int getHeightPx();
}
