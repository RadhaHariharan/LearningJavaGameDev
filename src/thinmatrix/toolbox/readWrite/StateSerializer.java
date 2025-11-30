package thinmatrix.toolbox.readWrite;

public interface StateSerializer extends Serializer{
	
	public static StateSerializer NO_SAVE = new StateSerializer() {

		@Override
		public void export(Writer writer) throws Exception {
		}

		@Override
		public void loadState(Reader reader) throws Exception {
		}};
	
	void loadState(Reader reader)throws Exception;

}
