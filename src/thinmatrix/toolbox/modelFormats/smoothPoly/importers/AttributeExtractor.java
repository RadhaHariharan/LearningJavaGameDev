package thinmatrix.toolbox.modelFormats.smoothPoly.importers;

public class AttributeExtractor {

	private static final String DIVIDER = ":";

	public AttributeData extract(String name){
		AttributeData data = new AttributeData();
		String[] potentialAttributes = name.split(SmoothPolyObjImporter.SEPARATOR);
		for(String potentialAttribute : potentialAttributes){
			String[] parts = potentialAttribute.split(DIVIDER);
			if(parts.length != 2)
				continue;
			data.addAttribute(parts[0], parts[1]);
		}
		return data;
	}
}
