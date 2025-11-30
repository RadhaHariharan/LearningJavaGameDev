package thinmatrix.lowPolyEngine.resourceManagement.certificates;

import thinmatrix.toolbox.errors.ErrorManager;
import thinmatrix.toolbox.hashIds.Id;

import java.util.HashSet;
import java.util.Set;

public class Certificate {
	
	private final byte[] key;
	private final Set<Id> ids;
	private final boolean valid;
	
	private final CertificateExporter saver;
	
	protected Certificate(byte[] key, Set<Id> ids, CertificateExporter saver) {
		this.key = key;
		this.ids = ids;
		this.saver = saver;
		this.valid = true;
	}
	
	protected Certificate() {
		this.valid = false;
		this.key = new byte[0];
		this.ids = new HashSet<>();
		this.saver = null;
	}
	
	public Set<Id> getIds() {
		return ids;
	}
	
	/**
	 * @param id
	 * @return true if this is a new ID
	 */
	public boolean unlockId(Id id) {
		return ids.add(id);
	}
	
	public void save() {
		if(!valid)
			return;
		try {
			saver.save(this);
		} catch (Exception e) {
			ErrorManager.createErrorLog("Couldn't save certificate", e);
		}
	}
	
	protected byte[] getKey() {
		return key;
	}

}
