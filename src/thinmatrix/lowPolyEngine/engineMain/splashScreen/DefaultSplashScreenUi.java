package thinmatrix.lowPolyEngine.engineMain.splashScreen;

import thinmatrix.lowPolyEngine.engineMain.master.EngineFiles;
import thinmatrix.lowPolyEngine.guis.constraints.*;
import thinmatrix.lowPolyEngine.guis.transitions.AnimationBlueprint;
import thinmatrix.lowPolyEngine.guis.uiComponent.UiBlock;
import thinmatrix.lowPolyEngine.guis.uiComponent.UiConstraint;
import thinmatrix.lowPolyEngine.guis.uiComponent.UiConstraints;
import thinmatrix.lowPolyEngine.guis.uiMain.Ui;
import thinmatrix.lowPolyEngine.guis.utils.Transitions;
import thinmatrix.lowPolyEngine.openglWrapper.textures.Texture;
import thinmatrix.toolbox.colours.Colour;
import thinmatrix.toolbox.math3d.Maths;
import thinmatrix.toolbox.timing.SingleTimer;
import thinmatrix.toolbox.timing.Timer;

import java.io.File;

public class DefaultSplashScreenUi extends SplashScreen{

	private static final Texture BACK_TEXTURE = Texture.loadFromFile(new File(EngineFiles.SPLASH_SCREEN_FOLDER, "splash_screen_background.png")).noAnisotropicFiltering().clampEdges().create();
	private static final Texture LOGO_TEXTURE = Texture.loadFromFile(new File(EngineFiles.SPLASH_SCREEN_FOLDER, "splash_screen_logo.png")).lodBias(-0.5f).noAnisotropicFiltering().clampEdges().create();
	private static final float BAR_SPEED = 0.1f;
	private static final AnimationBlueprint CONTENT_ANIM = Transitions.fade(0.5f);
	private static final AnimationBlueprint BACK_ANIM = Transitions.fade(1f);

	private static final float BAR_Y = 0.66f;
	private static final float LOGO_Y = 0.3f;
	private static final float BACKGROUND_ANIM_DELAY = 0.6f;
	private static final int BAR_THICKNESS = 7;

	private static final float LOGO_WIDTH = 0.1f;

	private final Timer timer = new SingleTimer(0.5f);

	private boolean ready = false;

	private UiBlock bar;
	private UiBlock logo;

	public DefaultSplashScreenUi() {
		super();
		//super.displayer.setTransition(Transitions.fade(0.5f));
	}

	@Override
	public boolean isReadyForLoading() {
		return ready;
	}

	@Override
	protected void init() {
		initBackground();
		initLogo();
		initBar();

	}

	private void initBackground(){
		UiBlock block = new UiBlock(BACK_TEXTURE);
		super.add(block, ConstraintUtils.fill());
		block.displayer.setTransition(BACK_ANIM, 0, BACKGROUND_ANIM_DELAY);
	}

	private void initLogo(){
		UiConstraints cons = new UiConstraints();
		cons.setX(new CenterConstraint());
		cons.setY(new RelativeConstraint(LOGO_Y));
		cons.setWidth(new RelativeConstraint(LOGO_WIDTH));
		cons.setHeight(new RatioConstraint(1));
		this.logo = new UiBlock(LOGO_TEXTURE);
		super.add(logo, cons);
		logo.displayer.setTransition(CONTENT_ANIM);
	}

	private void initBar(){
		this.bar = new UiBlock(Colour.WHITE);
		bar.setMaxRoundCorners();
		UiConstraints cons = new UiConstraints();
		cons.setX(new CenterConstraint());
		cons.setY(new RelativeConstraint(BAR_Y));
		cons.setWidth(new RelativeConstraint(0));
		cons.setHeight(new PixelConstraint(BAR_THICKNESS));
		bar.displayer.setTransition(CONTENT_ANIM);
		super.add(bar, cons);
	}

	@Override
	protected void updateSelf() {
		if(timer.check(Ui.getDelta())){
			ready = true;
		}
		if(!logo.displayer.isTransitionFinished())
			return;
		UiConstraint width = bar.positioning.getConstraints().getWidth();
		float speed = width.getRelativeValue() < 0.5f ? BAR_SPEED : (1f - Maths.map0to1RangeClamped(0.5f, 0.9f, width.getRelativeValue())) * BAR_SPEED;
		width.setRelativeValue(width.getRelativeValue() + Ui.getDelta() * speed);
	}
}
