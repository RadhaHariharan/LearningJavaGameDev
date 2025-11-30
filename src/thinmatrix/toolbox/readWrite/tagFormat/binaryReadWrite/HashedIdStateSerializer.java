package thinmatrix.toolbox.readWrite.tagFormat.binaryReadWrite;

import thinmatrix.toolbox.hashIds.HashId;
import thinmatrix.toolbox.readWrite.tagFormat.DataObject;

public abstract class HashedIdStateSerializer extends HashedIdSerializer {

	public HashedIdStateSerializer() {
		super();
	}

	public HashedIdStateSerializer(HashId id) {
		super(id);
	}

	public HashedIdStateSerializer(String id) {
		super(id);
	}

	public final void loadFromParentData(DataObject parentDataObject) throws Exception {
		HashId id = getHashId();
		if(id == null)
			return;
		DataObject data = parentDataObject.getObject(id);
		if(data == null)
			return;
		loadStateFromThisData(data);
	}

	public abstract void loadStateFromThisData(DataObject data) throws Exception;

	public static HashedIdStateSerializer NO_SERIALIZING = new HashedIdStateSerializer() {

		@Override
		public void writeData(DataObjectWriter writer) {
		}

		@Override
		public void loadStateFromThisData(DataObject data) {
		}

		@Override
		public boolean hasExport() {
			return false;
		}
	};

}
