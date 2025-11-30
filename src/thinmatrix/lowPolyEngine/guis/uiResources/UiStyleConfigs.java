package thinmatrix.lowPolyEngine.guis.uiResources;

import thinmatrix.lowPolyEngine.guis.transitions.AnimationBlueprint;
import thinmatrix.lowPolyEngine.guis.utils.Transitions;
import thinmatrix.toolbox.colours.Colour;

public class UiStyleConfigs {

	public Colour mainCol = Colour.hex("#fffdf0");
	public Colour mainCol2 = Colour.hex("#f2f2d2");
	public Colour mainShadedCol = Colour.hex("#c6b695");
	public Colour mainOutlineCol = Colour.hex("#71644b");
	public Colour iconCol = Colour.hex("#735c41");
	public Colour textCol = Colour.hex("#735c41");

	public Colour accentCol = Colour.hex("#f5a414");
	public Colour accentShadedCol = Colour.hex("#d88b00");
	public Colour accentIconCol = Colour.hex("#fff5e2");
	public Colour accentTextCol = Colour.hex("#ffffff");;
	public Colour accentOutlineCol = mainOutlineCol;
	
	public Colour negativeCol =  Colour.hex("#ce8e82");;
	public Colour negativeShadedCol = Colour.hex("#b8816f");
	public Colour negativeOutlineCol = mainOutlineCol;
	public Colour negativeTextCol = accentTextCol;
	public Colour negativeIconCol = accentIconCol;

	public Colour accentPanelCol = Colour.hex("#fbe9c3");
	public Colour accentPanelShadedCol = Colour.hex("#d8b580");
	public Colour accentPanelIconCol = iconCol;

	public Colour accentLite = Colour.hex("#fbe9c3");
	public Colour accentLiteShaded = Colour.hex("#d8b580");
	
	public Colour neutralDarkCol = mainShadedCol;
	public Colour neutralLightColour = Colour.hex("#ede6ce");
	
	public Colour secondaryCol = Colour.hex("#ededcf");
	public Colour secondaryTextCol = Colour.hex("#4b7183");

	public Colour grey = Colour.hex("#c1c1c1");

	public Colour contentBackground = Colour.hex("#baa384");
	public Colour contentBackgroundColLight = Colour.hex("#cfbf9e");
	public Colour secondaryAccentCol = Colour.hex("#389aab");

	public Colour positiveFontCol = Colour.hex("#53a152");//green text
	public Colour badFontCol = Colour.hex("#a14b4b");//red text

	public int outlineSizePx = 3;
	public float fontSize = 0.9f;
	public float smallFontSize = 0.7f;
	public float cornerRadius = 11;
	public float medCorners = 15;
	public float bigCornerRadius = 25;
	public float smallCornerRadius = 7;

	public String basicFontId = "dosisBig";

	public AnimationBlueprint panelDisplayAnim = Transitions.expandFade(0.7f, 0.15f);

}
