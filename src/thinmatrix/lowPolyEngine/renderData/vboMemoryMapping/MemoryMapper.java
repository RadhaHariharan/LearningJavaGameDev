package thinmatrix.lowPolyEngine.renderData.vboMemoryMapping;

import thinmatrix.toolbox.errors.ProgramError;
import thinmatrix.toolbox.memory.MemorySlot;
import thinmatrix.toolbox.memory.MemorySlotChain;

import java.util.HashMap;
import java.util.Map;

public class MemoryMapper <T>{
	
	private MemorySlotChain memoryLayout = new MemorySlotChain();
	private Map<T, MemorySlot> memoryMapping = new HashMap<>();
	
	public MemorySlot append(T key, byte[] data) {
		MemorySlot slot = memoryLayout.appendMemory(data.length);
		MemorySlot oldMapping = memoryMapping.put(key, slot);
		if(oldMapping!=null)
			throw new ProgramError("Mapping already exists for data that is being appended!");
		return slot;
	}
	
	public MemorySlot store(T key, byte[] data) {
		MemorySlot slot = memoryLayout.allocateMemory(data.length);
		memoryMapping.put(key, slot);
		return slot;
	}
	
	public MemorySlot remove(T key) {
		MemorySlot slot = memoryMapping.remove(key);
		if(slot == null) {
			return null;
		}
		memoryLayout.remove(slot);
		return slot;
	}
	
	public int getCurrentByteSize() {
		return memoryLayout.getCurrentByteSize();
	}

}
