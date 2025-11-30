package thinmatrix.toolbox.hashIds;

public class HashId {

	public static final HashId NULL = new HashId(0);
	
	private final int hash;
	public final String stringId;

	public HashId(int hashId){
		this(hashId, null);
	}

	private HashId(int hash, String stringId) {
		this.hash = hash;
		this.stringId = stringId;
	}
	
	@Override
	public boolean equals(Object obj) {
		if(!(obj instanceof HashId))
			return false;
		HashId otherId = (HashId) obj;
		if(this.hash != otherId.hash)
			return false;
		if(this.stringId == null || otherId.stringId == null)
			return true;
		return stringId.equals(otherId.stringId);
	}

	@Override
	public String toString() {
		return stringId;
	}

	@Override
	public int hashCode() {
		return hash;
	}

	public static HashId gen(String id) {
		return new HashId(id.hashCode(), id);
	}
	

}
