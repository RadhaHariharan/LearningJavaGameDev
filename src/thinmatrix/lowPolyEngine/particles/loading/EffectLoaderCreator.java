package thinmatrix.lowPolyEngine.particles.loading;

import thinmatrix.lowPolyEngine.particles.particleEffects.components.*;
import thinmatrix.toolbox.hashIds.HashRegistry;

public class EffectLoaderCreator {//TODO wrong package I think? Maybe in main package. Loading package doesn't know about components
	
	public static ParticleEffectLoader initDefaultLoader(boolean hotLoading) {
		HashRegistry<ParticleComponentLoader> componentLoaders = new HashRegistry<>();
		componentLoaders.register(new GravityParticleCompLoader());
		componentLoaders.register(new BounceParticleCompLoader());
		componentLoaders.register(new FadeParticleCompLoader());
		componentLoaders.register(new LifeLengthParticleCompLoader());
		componentLoaders.register(new SizeParticleCompLoader());
		componentLoaders.register(new SpeedParticleCompLoader());
		componentLoaders.register(new SquareSpawnParticleCompLoader());
		componentLoaders.register(new CircleSpawnParticleCompLoader());
		componentLoaders.register(new ColourParticleCompLoader());
		componentLoaders.register(new Rotate3dParticleCompLoader());
		componentLoaders.register(new DragParticleCompLoader());
		componentLoaders.register(new ScaleUpParticleCompLoader());
		componentLoaders.register(new LineSpawnParticleCompLoader());
		componentLoaders.register(new OffsetParticleCompLoader());
		componentLoaders.register(new TextureAnimateParticleCompLoader());
		componentLoaders.register(new ChimneyParticleSpawnLoader());
		componentLoaders.register(new HeightFadeLoader());
		componentLoaders.register(new SphereParticleSpawnLoader());
		componentLoaders.register(new MovementParticleCompLoader());
		componentLoaders.register(new FanOutParticleCompLoader());
		componentLoaders.register(new CuboidChimneySpawnLoader());
		//register component loaders
		return new ParticleEffectLoader(componentLoaders, hotLoading);
	}

}
