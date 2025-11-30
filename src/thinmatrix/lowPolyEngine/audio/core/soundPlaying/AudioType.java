package thinmatrix.lowPolyEngine.audio.core.soundPlaying;

import thinmatrix.lowPolyEngine.audio.core.AudioConfigs;

public enum AudioType  {
	//TODO this is a bit specific, surely the user should have some control over how many pools and how many sources each

	MUSIC(AudioConfigs.MUSIC_SOURCES),
	UI(AudioConfigs.UI_SOURCES),
	GAMEPLAY(AudioConfigs.GAMEPLAY_SOURCES),//important gameplay sounds, such as the player interacting with something
	AMBIENT(AudioConfigs.AMBIENT_SOURCES),//background sounds such as birds chirping
	ENTITY(AudioConfigs.ENTITY_SOURCES);//less important noises made by objects

	private final int sourceCount;

	AudioType(int sourceCount) {
		this.sourceCount = sourceCount;
	}

	public int getMaxSources() {
		return sourceCount;
	}
}
