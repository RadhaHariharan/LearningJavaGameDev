package thinmatrix.toolbox.fileWatcher;

import java.io.File;
import java.io.IOException;
import java.nio.file.*;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class FileChangeWatcher {
	
	private final WatchService watchService;
	private final Map<WatchKey, File> watchedFolders = new HashMap<>();
	private final Set<File> watchedFiles = new HashSet<>();

	private FileChangeWatcher(WatchService watchService) {
		this.watchService = watchService;
	}

	public void registerFileToWatch(File file) {
		if(watchService == null)
			return;
		watchedFiles.add(file);
		File folder = file.getParentFile();
		if(watchedFolders.containsValue(folder))
			return;
		try {
			WatchKey key = folder.toPath().register(watchService, StandardWatchEventKinds.ENTRY_MODIFY);
			watchedFolders.put(key, folder);
		} catch (IOException e) {
			System.err.println("Failed to watch file: "+file);
			e.printStackTrace();
		}
	}
	
	public Set<File> getChangedFiles(){
		Set<File> changedFiles = new HashSet<>();
		if(watchService == null)
			return changedFiles;
		WatchKey watchKey;
		while((watchKey = watchService.poll())!=null) {
			for(WatchEvent<?> event : watchKey.pollEvents()) {
				WatchEvent.Kind<?> kind = event.kind();
		        if (kind == StandardWatchEventKinds.OVERFLOW)
		            continue;    
		        Path filename = (Path) event.context();
		        Path folder = watchedFolders.get(watchKey).toPath();
		        File file = folder.resolve(filename).toFile();
		        if(watchedFiles.contains(file)) {
		        	changedFiles.add(file);
		        }
			}
			watchKey.reset();
		}
		return changedFiles;
	}
	
	public static FileChangeWatcher init() {
		try {
			WatchService watchService = FileSystems.getDefault().newWatchService();
			return new FileChangeWatcher(watchService);
		} catch (IOException e) {
			System.err.println("File change watcher failed to init!");
			e.printStackTrace();
			return new FileChangeWatcher(null);
		}
	}

}
