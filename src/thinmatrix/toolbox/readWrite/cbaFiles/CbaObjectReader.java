package thinmatrix.toolbox.readWrite.cbaFiles;

import thinmatrix.toolbox.fileUtils.FileUtils;

import java.io.BufferedReader;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class CbaObjectReader implements AutoCloseable {
	
	private final BufferedReader reader;
	
	private String currentLine;
	
	private CbaObjectReader(BufferedReader reader) throws Exception {
		this.reader = reader;
		nextLine();
	}
	
	@Override
	public void close() throws Exception {
		reader.close();
	}
	
	public boolean isEndOfFile() {
		return currentLine == null;
	}
	
	public String getNextComponentName() {
		return currentLine.split("=")[0].trim();
	}
	
	public CbaObject readObject()  throws Exception{
		String name = null;
		if(currentLine.contains("=")) {
			name = getNextComponentName();
		}
		CbaObject object = new CbaObject(name);
		nextLine();
		while(!currentLine.trim().startsWith("}")) {
			readAttribute(object);
		}
		nextLine();
		return object;
	}
	
	private void readAttribute(CbaObject object)   throws Exception{
		String[] data = currentLine.split("=");
		String name = data[0].trim();
		String value = data[1].trim();
		if(value.charAt(0) == '{') {
			CbaObject valueObject = readObject();
			object.add(name, valueObject);
		}else if(value.charAt(0) == '[') {
			readArray(object, name);
		}else if(value.charAt(0) == '(') {
			String stringData = readLargeString();
			object.add(name, stringData);
		}else {
			object.add(name, value);
			nextLine();
		}		
	}
	
	private void readArray(CbaObject object, String name) throws Exception{
		nextLine();
		if(currentLine.contains("{")) {
			object.add(name, readObjectArray());
		}else if(currentLine.contains("(")){
			object.addBigStringArray(name, readValueArray());
		}else{
			nextLine();
			object.add(name, new ArrayList<>());
		}
	}
	
	private List<CbaObject> readObjectArray() throws Exception{
		List<CbaObject> list = new ArrayList<>();
		while(!currentLine.trim().startsWith("]")) {
			list.add(readObject());
		}
		nextLine();
		return list;
	}
	
	private List<String> readValueArray() throws Exception{
		List<String> list = new ArrayList<>();
		while(!currentLine.trim().startsWith("]")) {
			list.add(readLargeString());
		}
		nextLine();
		return list;
	}
	
	private String readLargeString() throws Exception {
		nextLine();
		StringBuilder builder = new StringBuilder();
		while(!currentLine.trim().startsWith(")")) {
			builder.append(currentLine.trim());
			builder.append(System.lineSeparator());
			nextLine();
		}
		nextLine();
		return builder.toString();
	}

	private void nextLine() throws Exception {
		this.currentLine = reader.readLine();
	}
	
	//******INIT********
	
	public static CbaObjectReader open(File file) throws Exception  {
		BufferedReader reader = FileUtils.getReader(file);
		return new CbaObjectReader(reader);
	}
}
