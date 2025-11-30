package thinmatrix.toolbox.memory;

import java.util.HashSet;
import java.util.Set;

/**
 * Represents the layout of memory in a VAO (or other memory structure).
 *
 */
public class MemorySlotChain {

	private MemorySlot head = null;
	private MemorySlot tail = null;

	private Set<MemorySlot> gaps = new HashSet<MemorySlot>();

	public MemorySlot allocateMemory(int dataLength) {
		MemorySlot slot = MemorySlot.createDataSlot(this, dataLength);
		MemorySlot sufficientGap = findFittingGap(slot.getLength());
		if (sufficientGap != null) {
			sufficientGap.fillWith(slot);
		} else {
			append(slot);
		}
		return slot;
	}
	
	public MemorySlot appendMemory(int dataLength) {
		MemorySlot slot = MemorySlot.createDataSlot(this, dataLength);
		append(slot);
		return slot;
	}

	private MemorySlot findFittingGap(int desiredLength) {
		for (MemorySlot gap : gaps) {
			if (gap.getLength() >= desiredLength)
				return gap;
		}
		return null;
	}

	private void append(MemorySlot slot) {
		slot.connectToPrevious(tail);
		slot.connectToNext(null);
	}

	public void remove(MemorySlot slot) {
		slot.remove();
	}

	public MemorySlot getHeadSlot() {
		return head;
	}
	
	public int getCurrentByteSize() {
		if (tail == null)
			return 0;
		return tail.getEndIndex();
	}

	protected void setHeadSlot(MemorySlot slot) {
		this.head = slot;
	}

	protected void setTailSlot(MemorySlot slot) {
		this.tail = slot;
	}

	protected void registerGap(MemorySlot gap) {
		gaps.add(gap);
	}

	protected void unregisterGap(MemorySlot gap) {
		gaps.remove(gap);
	}

}
