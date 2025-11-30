package thinmatrix.lowPolyEngine.features.debugger;

import thinmatrix.toolbox.math3d.RollingAverageCounter;

import java.util.HashMap;
import java.util.Map;

public class Debugger {
	
	private static boolean debugOn;

	private static DebugFormat debugFormat;
	
	private static final Map<String, RollingAverageCounter> frameCounters = new HashMap<>();
	private static final Map<String, RollingAverageCounter> secondCounters = new HashMap<>();
	
	private static final Map<String, RollingAverageCounter> allCounters = new HashMap<>();
	
	private static final Map<Object, Map<String, DebugToggle>> debugToggles = new HashMap<Object, Map<String, DebugToggle>>();
	
	private static float secondCounter = 0;
	
	public static void init(DebugFormat format) {
		if(format == null)
			return;
		debugOn = true;
		debugFormat = format;
		format.initializeDebugger();
	}
	
	public static void report(String key) {
		if(!debugOn)
			return;
		RollingAverageCounter counter = allCounters.get(key);
		if(counter == null) {
			System.err.println("No counter with the id: "+key);
			return;
		}
		counter.increment();
	}

	public static void update(float delta) {
		if(!debugOn)
			return;
		updateCounters(frameCounters);
		secondCounter += delta;
		if(secondCounter >= 1) {
			secondCounter %= 1;
			updateCounters(secondCounters);
		}
	}

	public static Map<String, String> getInfo(){
		if(!debugOn)
			return new HashMap<>();
		return debugFormat.getInfo();
	}
	
	public static void sessionEnded(Object scene) {
		if(!debugOn)
			return;
		debugToggles.remove(scene);
		//reset counters?
	}
	
	public static RollingAverageCounter getCounter(String id) {
		RollingAverageCounter counter = allCounters.get(id);
		if(counter == null)
			System.err.println("No debug counter registered with id: "+id);
		return counter;
	}
	
	public static void toggleState(Object scene, String stateId) {
		if(!debugOn)
			return;
		Map<String, DebugToggle> sessionInfo = debugToggles.get(scene);
		if(sessionInfo == null) {
			sessionInfo = new HashMap<>();
			debugToggles.put(scene, sessionInfo);
		}
		DebugToggle state = sessionInfo.get(stateId);
		if(state == null) {
			state = new DebugToggle();
			sessionInfo.put(stateId, state);
		}
		state.toggle();
	}
	
	public static boolean checkState(Object scene, String stateId) {
		if(!debugOn)
			return false;
		Map<String, DebugToggle> sessionInfo = debugToggles.get(scene);
		if(sessionInfo == null) {
			return false;
		}
		DebugToggle state = sessionInfo.get(stateId);
		return state != null && state.isActive();
	}
	
	public static void addListener(Object scene, String stateId, DebugListener listener) {
		if(!debugOn)
			return;
		Map<String, DebugToggle> sessionInfo = debugToggles.get(scene);
		if(sessionInfo == null) {
			sessionInfo = new HashMap<>();
			debugToggles.put(scene, sessionInfo);
		}
		DebugToggle state = sessionInfo.get(stateId);
		if(state == null) {
			state = new DebugToggle();
			sessionInfo.put(stateId, state);
		}
		state.addListener(listener);
	}
	
	public static void removeListener(Object scene, String stateId, DebugListener listener) {
		if(!debugOn)
			return;
		Map<String, DebugToggle> sessionInfo = debugToggles.get(scene);
		if(sessionInfo == null)
			return;
		DebugToggle state = sessionInfo.get(stateId);
		if(state == null)
			return;
		state.removeListener(listener);
	}
	
	public static void registerFrameCount(String id, RollingAverageCounter counter) {
		if(!debugOn)
			return;
		frameCounters.put(id, counter);
		allCounters.put(id, counter);
	}
	
	public static void registerSecondCount(String id, RollingAverageCounter counter) {
		if(!debugOn)
			return;
		secondCounters.put(id, counter);
		allCounters.put(id, counter);
	}
	
	private static void updateCounters(Map<String, RollingAverageCounter> counters) {
		for(RollingAverageCounter counter : counters.values()) {
			counter.update();
		}
	}
	
}
