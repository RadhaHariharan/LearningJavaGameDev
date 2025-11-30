package thinmatrix.toolbox.fileUtils;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URL;

public class MyFile {
	//another commit

	private final String path;
	private final String name;

	public MyFile(String path) {
		this.path = FileUtils.FILE_SEPARATOR + path;
		this.name = extractName(path);
	}

	public MyFile(MyFile file, String subFile) {
		this.path = file.path + FileUtils.FILE_SEPARATOR + subFile;
		this.name = subFile;
	}
	
	public MyFile(String... paths) {
		this.path = constructFullPath("", paths);
		this.name = extractName(path);
	}
	
	public MyFile(MyFile file, String... subFiles) {
		this.path = constructFullPath(file.path, subFiles);
		this.name = extractName(path);
	}
	
	public String getPath() {
		return path;
	}
	
	@Override
	public String toString(){
		return getPath();
	}

	public InputStream getInputStream() {
		return this.getClass().getResourceAsStream(path);
	}
	
	public URL getUrl(){
		return this.getClass().getResource(path);
	}

	public BufferedReader getReader() throws Exception {
		InputStreamReader isr = new InputStreamReader(getInputStream());
		return new BufferedReader(isr);
	}

	public String getName() {
		return name;
	}

	private static String extractName(String path){
		String[] dirs = path.split(FileUtils.FILE_SEPARATOR);
		return dirs[dirs.length - 1];
	}

	private static String constructFullPath(String startPath, String[] parts){
		StringBuilder startPathBuilder = new StringBuilder(startPath);
		for (String part : parts) {
			startPathBuilder.append(FileUtils.FILE_SEPARATOR).append(part);
		}
		return startPathBuilder.toString();
	}
	
}
