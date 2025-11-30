package thinmatrix.lowPolyEngine.resourceManagement.certificates;

import thinmatrix.toolbox.byteWork.DataUtils;
import thinmatrix.toolbox.errors.ErrorManager;
import thinmatrix.toolbox.hashIds.Id;
import thinmatrix.toolbox.math3d.Maths;
import thinmatrix.toolbox.readWrite.binary.BinaryReader;

import java.io.File;
import java.util.HashSet;
import java.util.Set;

public class CertificateCreator {

	private static final int KEY_LENGTH = 16;

	public static Certificate init(File file) {
		if (file.exists()) {
			return loadCertificate(file);
		} else {
			return createNewCertificateFile(file);
		}
	}

	private static Certificate loadCertificate(File file) {
		try (BinaryReader reader = new BinaryReader(file)) {
			byte[] key = reader.readByteArray();
			byte[] encodedIds = reader.readByteArray();
			Encoder encoder = new Encoder(key);
			byte[] decodedIds = encoder.decrypt(encodedIds);
			Set<Id> ids = extractIds(decodedIds);
			return new Certificate(key, ids, new CertificateExporter(file, encoder));
		} catch (Exception e) {
			ErrorManager.createErrorLog("Failed to load Certificate File", e);
			return new Certificate();
		}
	}

	private static Set<Id> extractIds(byte[] decodedIds) throws Exception {
		Set<Id> ids = new HashSet<>();
		int count = decodedIds.length / Id.BYTES_PER_ID;
		for (int i = 0; i < count; i++) {
			byte[] idAsBytes = DataUtils.subData(decodedIds, i * Id.BYTES_PER_ID, Id.BYTES_PER_ID);
			ids.add(Id.fromByteArray(idAsBytes));
		}
		return ids;
	}

	private static Certificate createNewCertificateFile(File file) {
		byte[] key = generateNewKey();
		CertificateExporter exporter = new CertificateExporter(file, new Encoder(key));
		return new Certificate(key, new HashSet<>(), exporter);
	}

	private static byte[] generateNewKey() {
		return Maths.RAND.randBytes(KEY_LENGTH);
	}

}
