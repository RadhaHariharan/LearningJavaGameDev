package thinmatrix.lowPolyEngine.guis.uiComponent;

import thinmatrix.lowPolyEngine.guis.text.basics.Font;
import thinmatrix.lowPolyEngine.guis.text.basics.Text;

import java.util.*;

public class RenderLevelData {
	
	public final int level;
	private Collection<UiBlock> uiElements = new ArrayList<UiBlock>();
	private Map<Font, List<Text>> texts = new HashMap<Font, List<Text>>();
	//maybe order texts by size, when using multiple maps
	
	protected RenderLevelData(int level) {
		this.level = level;
	}
	
	protected int getLevel() {
		return level;
	}
	
	public void addUiRenderData(UiBlock data) {
		uiElements.add(data);
	}
	
	public void addText(Text text) {
		List<Text> textList = texts.get(text.font);
		if(textList == null) {
			textList = new ArrayList<Text>();
			texts.put(text.font, textList);
		}
		textList.add(text);
	}
	
	public Collection<UiBlock> getUiElements(){
		return uiElements;
	}
	
	public Map<Font, List<Text>> getTexts(){
		return texts;
	}

}
