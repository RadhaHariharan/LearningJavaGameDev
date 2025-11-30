package thinmatrix.lowPolyEngine.guis.layout;

import thinmatrix.lowPolyEngine.guis.uiComponent.UiComponent;
import thinmatrix.lowPolyEngine.guis.uiMain.Ui;
import thinmatrix.toolbox.misc.Listener;
import thinmatrix.toolbox.readWrite.tagFormat.DataObject;

public abstract class BaseLayout implements Listener {

	protected final UiComponent component;
	private final ValueSheet valueSheet;
	public DataObject values;

	public BaseLayout(UiComponent component, String valueSheetId){
		this(component, Ui.res.getValueSheet(valueSheetId));
	}

	public BaseLayout(UiComponent component, ValueSheet valueSheet){
		this.component = component;
		this.valueSheet = valueSheet;
		this.values = valueSheet.getValues();
	}

	public final void initializeLayout(){
		valueSheet.addChangeListener(this);
		init();
	}

	public abstract void init();

	public void removeChangeListener(){
		valueSheet.removeChangeListener(this);
	}

	public abstract void reloadConfigs();

	@Override
	public void eventOccurred() {//on file edited
		this.values = valueSheet.getValues();
		reloadConfigs();
		component.reload();
	}
}
