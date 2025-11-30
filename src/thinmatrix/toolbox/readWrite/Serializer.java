package thinmatrix.toolbox.readWrite;

public interface Serializer {
	
	Serializer NO_EXPORT = writer -> {

	};

	void export(Writer writer) throws Exception;
	
}
