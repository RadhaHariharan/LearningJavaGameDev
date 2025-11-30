package thinmatrix.lowPolyEngine.resourceManagement.certificates;

import thinmatrix.toolbox.byteWork.DataUtils;
import thinmatrix.toolbox.hashIds.Id;
import thinmatrix.toolbox.readWrite.binary.BinaryWriter;

import java.io.File;
import java.util.Set;

public class CertificateExporter {
	
	private final File certificateFile;
	private final Encoder encoder;
	
	public CertificateExporter(File certificateFile, Encoder encoder) {
		this.certificateFile = certificateFile;
		this.encoder = encoder;
	}
	
	public void save(Certificate certificate) throws Exception{
		byte[] idBytes = getIdBytes(certificate.getIds());
		byte[] encodedBytes = encoder.encrypt(idBytes);
		writeToFile(certificate.getKey(), encodedBytes);
	}

	private byte[] getIdBytes(Set<Id> ids) {
		byte[] allBytes = new byte[ids.size() * Id.BYTES_PER_ID];
		int pointer = 0;
		for(Id id : ids) {
			byte[] idInBytes = id.toByteArray();
			pointer = DataUtils.storeBytesInArray(allBytes, idInBytes, pointer);
		}
		return allBytes;
	}
	
	private void writeToFile(byte[] key, byte[] idBytes)  throws Exception{
		if(!certificateFile.exists())
			certificateFile.createNewFile();
		try(BinaryWriter writer = new BinaryWriter(certificateFile)){
			writer.writeByteArray(key);
			writer.writeByteArray(idBytes);
		}
	}

}
