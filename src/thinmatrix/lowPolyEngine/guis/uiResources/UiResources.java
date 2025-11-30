package thinmatrix.lowPolyEngine.guis.uiResources;

import thinmatrix.lowPolyEngine.guis.layout.ValueSheet;
import thinmatrix.lowPolyEngine.guis.text.basics.Font;
import thinmatrix.lowPolyEngine.openglWrapper.textures.Texture;
import thinmatrix.toolbox.errors.ProgramError;
import thinmatrix.toolbox.hashIds.HashRegistry;
import thinmatrix.toolbox.hashIds.SimpleHashRegistry;

public class UiResources {

	private final SimpleHashRegistry<Texture> textures = new SimpleHashRegistry<>("UI TEXTURES");
	private final HashRegistry<Font> fonts = new HashRegistry<>("FONTS");
	private final HashRegistry<ValueSheet> valueSheets = new HashRegistry<>("VALUE SHEETS");
	
	private UiStyle style;


	public ValueSheet getValueSheet(String id){
		ValueSheet sheet = valueSheets.get(id);
		if(sheet == null)
			throw new ProgramError("No UI value sheet found with the ID: "+id);
		return sheet;
	}

	public void setStyle(UiStyle style) {
		this.style = style;
	}

	public UiStyle getStyle() {
		if(style == null)
			throw new ProgramError("Can't access UI style before UI resources have been loaded");
		return style;
	}
	
	/**
	 * @param id - name of the texture, without extension!
	 * @return texture with given id
	 */
	public Texture texture(String id) {
		Texture texture = textures.get(id);
		if(texture == null){
			System.err.println("No UI texture found with the ID: "+id);
		}
		return texture;
	}

	/**Gets the font with the given ID.
	 * @param id name of the font file, without extension!
	 * @throws ProgramError if no font with the given id exists.
	 * @return The font with the given id.
	 */
	public Font getFont(String id) {
		return fonts.getNotNull(id);
	}
	
	HashRegistry<Font> getFontRepository(){
		return fonts;
	}

	SimpleHashRegistry<Texture> getTextureRepository(){
		return textures;
	}

	HashRegistry<ValueSheet> getValueSheetRepository(){
		return valueSheets;
	}
	
}
