package thinmatrix.toolbox.readWrite.cbaFiles;

import thinmatrix.toolbox.hashIds.Registrable;

public interface RegistrableCbaLoader<T> extends Registrable {

	T load(CbaObject data) throws Exception;

}
