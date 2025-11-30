package thinmatrix.toolbox.readWrite.tagFormat.binaryReadWrite;

import thinmatrix.toolbox.hashIds.HashId;

public abstract class HashedIdSerializer extends HashedSerializer{

	private final HashId id;

	public HashedIdSerializer(HashId id) {
		this.id = id;
	}

	public HashedIdSerializer(String id) {
		this.id = HashId.gen(id);
	}

	HashedIdSerializer() {
		this.id = null;
	}

	HashId getHashId() {
		return id;
	}

	public static HashedIdSerializer NO_EXPORT = new HashedIdSerializer() {

		@Override
		public void writeData(DataObjectWriter writer) {
		}

		@Override
		public boolean hasExport() {
			return false;
		}
	};


}
