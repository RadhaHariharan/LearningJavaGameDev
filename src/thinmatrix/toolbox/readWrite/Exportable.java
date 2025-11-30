package thinmatrix.toolbox.readWrite;

public interface Exportable {
	
	default Serializer getSerializer() {
		return Serializer.NO_EXPORT;
	}

}
