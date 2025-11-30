package thinmatrix.toolbox.readWrite.tagFormat.binaryReadWrite;

public abstract class HashedSerializer {

	protected abstract void writeData(DataObjectWriter writer) throws Exception;

	protected boolean hasExport(){
		return true;
	}

}
