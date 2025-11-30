package thinmatrix.toolbox.readWrite.tagFormat.tagReadWrite;

import thinmatrix.toolbox.colours.Colour;
import thinmatrix.toolbox.errors.ProgramError;
import thinmatrix.toolbox.fileUtils.FileUtils;
import thinmatrix.toolbox.hashIds.HashId;
import thinmatrix.toolbox.readWrite.tagFormat.DataObject;
import thinmatrix.toolbox.readWrite.tagFormat.primitives.*;

import java.io.BufferedReader;
import java.io.File;

/**
 * Reads in a tag text file. Could eventually be used to replace cba files, as this format automatically detects
 * primitive types and converts during initial reading (and not when querying the data like in cba format). But for now it's missing a lot of features.
 */
public class TagReader implements AutoCloseable{

	private final BufferedReader reader;
	private final DataObject referenceObject;

	private String currentLine;

	private TagReader(BufferedReader reader, DataObject referenceObject) throws Exception {
		this.reader = reader;
		this.referenceObject = referenceObject;
		nextLine();
	}

	public DataObject readObject() throws Exception{
		DataObject object = new DataObject();
		nextLine();
		while(!currentLine.trim().startsWith("}")) {
			readAttribute(object);
		}
		nextLine();
		return object;
	}

	@Override
	public void close() throws Exception {
		reader.close();
	}

	private void readAttribute(DataObject object) throws Exception{
		String[] data = currentLine.split("=");
		String name = data[0].trim();
		String value = data[1].trim();
		char firstChar = value.charAt(0);
		if(firstChar == '{') {
			DataObject valueObject = readObject();
			object.addObject(HashId.gen(name), valueObject);
		}else if(firstChar == '[') {
			//readArray(object, name);
			System.err.println("Not supported yet");
		}else {
			try {
				readPrimitive(object, name, value);
			}catch (Exception e){
				System.err.println("Error reading primitive: "+name+" = "+value);
				throw e;
			}
		}
	}

	private void readPrimitive(DataObject object, String name, String value) throws Exception{
		PrimitiveData primitive;
		char firstChar = value.charAt(0);
		if(firstChar == '"'){
			value = value.substring(1, value.length()-1);
			primitive = new StringData(value);
		}else if(firstChar == '#'){
			primitive = new ColourData(Colour.hex(value));
		}else if(firstChar == '$'){
			primitive = fetchReference(value);
		}else if(value.contains(".")) {
			primitive = new FloatData(Float.parseFloat(value));
		}else {
			primitive = new IntData(Integer.parseInt(value));
		}
		object.addPrimitive(HashId.gen(name), primitive);
		nextLine();
	}

	private PrimitiveData fetchReference(String reference){
		reference = reference.substring(1);
		if(referenceObject == null)
			throw new ProgramError("No reference object provided for fetching reference: "+reference);
		PrimitiveData primitive = referenceObject.getPrimitive(reference);
		if(primitive == null)
			throw new ProgramError("No reference found for: "+reference);
		return primitive;
	}

	private void nextLine() throws Exception {
		this.currentLine = reader.readLine();
	}

	//******INIT********

	public static TagReader open(File file) throws Exception  {
		return open(file, null);
	}

	public static TagReader open(File file, DataObject referenceData) throws Exception  {
		BufferedReader reader = FileUtils.getReader(file);
		return new TagReader(reader, referenceData);
	}

}
