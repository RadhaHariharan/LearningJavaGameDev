package thinmatrix.lowPolyEngine.guis.uiResources;

import thinmatrix.lowPolyEngine.guis.text.basics.Font;
import thinmatrix.lowPolyEngine.guis.transitions.AnimationBlueprint;
import thinmatrix.lowPolyEngine.guis.uiMain.Ui;
import thinmatrix.toolbox.colours.Colour;
import thinmatrix.toolbox.hashIds.HashId;
import thinmatrix.toolbox.hashIds.HashRegistry;
import thinmatrix.toolbox.readWrite.tagFormat.DataObject;
import thinmatrix.toolbox.readWrite.tagFormat.primitives.ColourData;
import thinmatrix.toolbox.readWrite.tagFormat.primitives.FloatData;

public class UiStyle {//TODO could implement "ColourSets" for each of these groups

	public final Colour mainCol;
	public final Colour mainCol2;//for sub panels in a UI, to contrast slightly with mainCol
	public final Colour mainShadedCol;
	public final Colour mainOutlineCol;
	public final Colour iconCol;
	public final Colour textCol;

	public final Colour accentCol;
	public final Colour accentShadedCol;
	public final Colour accentIconCol;
	public final Colour accentTextCol;
	public final Colour accentOutlineCol;
	
	public final Colour negativeCol;
	public final Colour negativeShadedCol;
	public final Colour negativeOutlineCol;
	public final Colour negativeButtonTextCol;
	public final Colour negativeIconCol;

	public final Colour accentPanelCol;
	public final Colour accentPanelShadedCol;
	public final Colour accentPanelIconCol;

	public final Colour accentLite;
	public final Colour accentLiteShaded;

	public final Colour neutralDarkCol;
	public final Colour neutralLightCol;
	
	public final Colour secondaryCol;
	public final Colour secondaryTextCol;

	public final Colour contentBackgroundCol;//the new dark brown colour, for inner content backgrounds.
	public final Colour contentBackgroundColLight;//the new dark brown colour, for inner content backgrounds.
	public final Colour secondaryAccentCol;//The other accent colour (the blue one currently)

	public final Colour grey;
	
	public final int outlineSizePx;
	public final float fontSize;
	public final float smallFontSize;//for item counts, stat bar numbers, etc.
	public final float cornerRadius;//for Most UI elements
	public final float medCorners;//Most UI elements in the next style
	public final float bigCornerRadius;//for main panels
	public final float smallCornerRadius;//for smallest pop-up panels

	public final Colour positiveFontCol;
	public final Colour negativeFontCol;

	public final Font basicFont;

	public final AnimationBlueprint panelDisplayAnim;

	private final DataObject styleData = new DataObject();

	protected UiStyle(UiStyleConfigs configs){
		this(configs, Ui.res.getFontRepository());
	}

	public DataObject getData(){
		return styleData;
	}

	/**For use during UI repository loading - has to take in the font repository directly as can't be accessed from Ui.res yet.
	 * @param configs The style settings.
	 * @param fonts The font repository.
	 */
	UiStyle(UiStyleConfigs configs, HashRegistry<Font> fonts){
		this.mainCol = addColour("mainCol", configs.mainCol);
		this.mainCol2 = addColour("mainCol2", configs.mainCol2);
		this.secondaryAccentCol = addColour("secondaryAccentCol", configs.secondaryAccentCol);
		this.mainShadedCol = addColour("mainShadedCol", configs.mainShadedCol);
		this.iconCol = addColour("iconCol", configs.iconCol);
		this.accentOutlineCol = addColour("accentOutlineCol", configs.accentOutlineCol);
		this.mainOutlineCol = addColour("mainOutlineCol", configs.mainOutlineCol);
		this.textCol = addColour("textCol", configs.textCol);
		this.outlineSizePx = configs.outlineSizePx;
		this.medCorners = addFloat("medCorners", configs.medCorners);
		this.fontSize = addFloat("fontSize", configs.fontSize);
		this.contentBackgroundCol = addColour("contentBackgroundCol", configs.contentBackground);
		this.contentBackgroundColLight = addColour("contentBackgroundColLight", configs.contentBackgroundColLight);
		this.cornerRadius = addFloat("cornerRadius", configs.cornerRadius);
		this.smallCornerRadius = addFloat("smallCornerRadius", configs.smallCornerRadius);
		this.accentCol = addColour("accentColour", configs.accentCol);
		this.accentShadedCol = addColour("accentShadedCol", configs.accentShadedCol);
		this.accentIconCol = addColour("accentIconCol", configs.accentIconCol);
		this.accentTextCol = addColour("accentTextCol", configs.accentTextCol);
		this.negativeCol = addColour("negativeCol", configs.negativeCol);
		this.negativeShadedCol = addColour("negativeShadedCol", configs.negativeShadedCol);
		this.negativeOutlineCol = addColour("negativeOutlineCol", configs.negativeOutlineCol);
		this.negativeIconCol = addColour("negativeIconCol", configs.negativeIconCol);
		this.negativeButtonTextCol = addColour("negativeButtonTextCol", configs.negativeTextCol);
		this.accentLite = addColour("accentLite", configs.accentLite);
		this.accentLiteShaded = addColour("accentLiteShaded", configs.accentLiteShaded);
		this.positiveFontCol = addColour("positiveFontCol", configs.positiveFontCol);

		this.bigCornerRadius = addFloat("bigCornerRadius", configs.bigCornerRadius);
		this.neutralDarkCol = addColour("neutralDarkCol", configs.neutralDarkCol);
		this.neutralLightCol = addColour("neutralLightCol", configs.neutralLightColour);
		
		this.secondaryCol = addColour("secondaryCol", configs.secondaryCol);
		this.negativeFontCol = addColour("negativeFontCol", configs.badFontCol);
		this.secondaryTextCol = addColour("secondaryTextCol", configs.secondaryTextCol);
		
		this.basicFont = fonts.get(configs.basicFontId);
		this.smallFontSize = addFloat("smallFontSize", configs.smallFontSize);
		this.accentPanelCol = addColour("accentPanelCol", configs.accentPanelCol);
		this.accentPanelShadedCol = addColour("accentPanelShadedCol", configs.accentPanelShadedCol);
		this.accentPanelIconCol = addColour("accentPanelIconCol", configs.accentPanelIconCol);
		this.grey = addColour("grey", configs.grey);
		this.panelDisplayAnim = configs.panelDisplayAnim;
	}

	protected Colour addColour(String id, Colour colour){
		styleData.addPrimitive(HashId.gen(id), new ColourData(colour));
		return colour;
	}

	protected float addFloat(String id, float value){
		styleData.addPrimitive(HashId.gen(id), new FloatData(value));
		return value;
	}



}
