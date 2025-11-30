package thinmatrix.toolbox.memory;

public class MemorySlot {

	private final MemorySlotChain chain;

	private int startIndex;
	private int length;
	private MemorySlot previousSlot = null;
	private MemorySlot nextSlot = null;

	protected MemorySlot(MemorySlotChain chain, int length) {
		this.chain = chain;
		this.length = length;
	}

	public int getStartIndex() {
		return startIndex;
	}

	public int getEndIndex() {
		return startIndex + length;
	}

	public int getLength() {
		return length;
	}

	public MemorySlot getNextSlot() {
		return nextSlot;
	}

	public MemorySlot getPreviousSlot() {
		return previousSlot;
	}

	public MemorySlot fillWith(MemorySlot slot) {
		System.err.println("Can't fill a data slot!");
		return null;
	}

	public MemorySlot remove() {
		MemorySlot gap = createGap(chain, getLength());
		gap.connectToPrevious(previousSlot);
		gap.connectToNext(nextSlot);
		return gap;
	}

	public boolean isGap() {
		return false;
	}

	protected void connectToNext(MemorySlot next) {
		this.nextSlot = next;
		if (next == null) {
			chain.setTailSlot(this);
		} else {
			next.previousSlot = this;
		}
	}

	protected void connectToPrevious(MemorySlot previous) {
		this.previousSlot = previous;
		if(previous == null) {
			chain.setHeadSlot(this);
			this.startIndex = 0;
		}else {
			previous.nextSlot = this;
			this.startIndex = previous.getEndIndex();
		}

	}

	protected void increaseLength(int increase) {
		this.length += increase;
	}

	protected static MemorySlot createGap(MemorySlotChain chain, int length) {
		GapSlot gap = new GapSlot(chain, length);
		chain.registerGap(gap);
		return gap;
	}

	protected static MemorySlot createDataSlot(MemorySlotChain chain, int length) {
		return new MemorySlot(chain, length);
	}
}