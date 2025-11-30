package thinmatrix.lowPolyEngine.resourceManagement.languageSystem;

import thinmatrix.toolbox.hashIds.Id;

import java.util.Map;

public class LangRepository {
	
	private final Map<Id, String> strings;
	
	LangRepository(Map<Id, String> strings) {
		this.strings = strings;
	}
	
	String getString(Id id) {
		String text = strings.get(id);
		if(text == null) {
			System.err.println("No text found with ID: "+id);
			return "#"+id.toString();
		}
			
		return text;
	}
	
	ComplexString getComplexString(Id id) {
		String text = strings.get(id);
		if(text == null) {
			System.err.println("No text found with ID: "+id);
			return new ComplexString("#"+id.toString());
		}
		return new ComplexString(strings.get(id));
	}

}
