package thinmatrix.toolbox.readWrite.tagFormat.binaryReadWrite;

import thinmatrix.toolbox.readWrite.tagFormat.DataObject;

public abstract class HashedStateSerializer extends HashedSerializer{

	public final void loadState(String id, DataObject parentDataObject) throws Exception {
		DataObject data = parentDataObject.getObject(id);
		if(data == null)
			return;
		loadState(data);
	}

	public final void loadStateFromThisData(DataObject data) throws Exception {//TODO I don't get the point of this method? Does it do anything?
		loadState(data);
	}

	protected abstract void loadState(DataObject data) throws Exception;

}
