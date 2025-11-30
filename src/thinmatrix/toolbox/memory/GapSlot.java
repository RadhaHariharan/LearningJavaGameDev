package thinmatrix.toolbox.memory;

public class GapSlot extends MemorySlot {

	private final MemorySlotChain chain;

	protected GapSlot(MemorySlotChain chain, int length) {
		super(chain, length);
		this.chain = chain;
	}

	@Override
	public MemorySlot remove() {
		System.err.println("Can't remove gap!");
		return null;
	}

	@Override
	public MemorySlot fillWith(MemorySlot dataSlot) {
		dataSlot.connectToPrevious(getPreviousSlot());
		increaseLength(-dataSlot.getLength());
		if (getLength() == 0) {
			dataSlot.connectToNext(getNextSlot());
			chain.unregisterGap(this);
		} else {
			super.connectToPrevious(dataSlot);
		}
		return dataSlot;
	}

	@Override
	public boolean isGap() {
		return true;
	}

	@Override
	protected void connectToNext(MemorySlot next) {
		if (next == null) {
			reduceEnd();
		} else if (next.isGap()) {
			mergeWithNextGap(next);
		} else {
			super.connectToNext(next);
		}
	}

	@Override
	protected void connectToPrevious(MemorySlot previous) {
		if (previous != null && previous.isGap()) {
			mergeWithPreviousGap(previous);
		} else {
			super.connectToPrevious(previous);
		}
	}

	private void mergeWithPreviousGap(MemorySlot previousGap) {
		chain.unregisterGap(previousGap);
		increaseLength(previousGap.getLength());
		connectToPrevious(previousGap.getPreviousSlot());
	}

	private void mergeWithNextGap(MemorySlot nextGap) {
		chain.unregisterGap(nextGap);
		increaseLength(nextGap.getLength());
		connectToNext(nextGap.getNextSlot());
	}

	private void reduceEnd() {
		chain.unregisterGap(this);
		if (getPreviousSlot() != null) {
			getPreviousSlot().connectToNext(null);
		} else {
			chain.setTailSlot(null);
			chain.setHeadSlot(null);
		}
	}

}
