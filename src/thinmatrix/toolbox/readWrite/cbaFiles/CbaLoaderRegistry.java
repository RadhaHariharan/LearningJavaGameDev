package thinmatrix.toolbox.readWrite.cbaFiles;

import thinmatrix.toolbox.hashIds.HashRegistry;
import thinmatrix.toolbox.hashIds.Id;

public class CbaLoaderRegistry<T> {

	private final HashRegistry<RegistrableCbaLoader<T>> loaderRegistry;

	private DefaultCreator<T> defaultCreator;

	public CbaLoaderRegistry(String name){
		this.loaderRegistry = new HashRegistry<>(name);
	}

	public void setDefaultCreator(DefaultCreator<T> defaultCreator) {
		this.defaultCreator = defaultCreator;
	}

	public void register(RegistrableCbaLoader<T> loader){
		loaderRegistry.register(loader);
	}

	public T load(CbaObject parentData, String subObjectName) throws Exception{
		CbaObject data = parentData.getObjectOrNull(subObjectName);
		return load(data);
	}

	public T load(CbaObject data) throws Exception{
		if(data == null){
			if(defaultCreator == null)
				throw new IllegalStateException("No info found for loading from " + loaderRegistry.getName() + " registry.");

			return defaultCreator.createDefault();
		}
		Id id = data.getId("id");
		RegistrableCbaLoader<T> loader = loaderRegistry.getNotNull(id);
		return loader.load(data);
	}

	public interface DefaultCreator<T> {
		T createDefault();
	}

}
