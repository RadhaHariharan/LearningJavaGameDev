package thinmatrix.lowPolyEngine.features.movement;

import org.lwjgl.util.vector.Vector3f;

import java.util.Collection;
import java.util.Collections;
import java.util.LinkedList;

public class PathFollower3d {

	private final Steerer3d steerer;

	private final LinkedList<Vector3f> pathNodes = new LinkedList<>();

	private boolean useEndFacingRotation;
	private float endFacingRotation;

	public PathFollower3d(Steerer3d steerer) {
		this.steerer = steerer;
		steerer.restart();
	}

	public void addNode(Vector3f node){
		pathNodes.add(node);
		useEndFacingRotation = false;
	}

	public void addNodes(Vector3f[] nodes){
		Collections.addAll(pathNodes, nodes);
		useEndFacingRotation = false;
	}

	public void addNodes(Vector3f[] nodes, float endFacingRotation){
		Collections.addAll(pathNodes, nodes);
		useEndFacingRotation = true;
		this.endFacingRotation = endFacingRotation;
	}

	public void addNodes(Collection<Vector3f> nodes){
		pathNodes.addAll(nodes);
		useEndFacingRotation = false;
	}

	public void addNodes(Collection<Vector3f> nodes, float endRotation){
		pathNodes.addAll(nodes);
		useEndFacingRotation = true;
		endFacingRotation = endRotation;
	}

	public void setEndRotation(float rotation){
		useEndFacingRotation = true;
		endFacingRotation = rotation;
	}

	public void clearPath(){
		pathNodes.clear();
		useEndFacingRotation = false;
	}

	public boolean hasCompletedPath(){
		return pathNodes.isEmpty();
	}

	public void update(float delta){
		if(pathNodes.isEmpty())
			return;
		Vector3f target = pathNodes.getFirst();
		boolean reached;
		if(pathNodes.size() > 1){
			reached = steerer.goTo(target, delta);
		}else if(useEndFacingRotation){
			reached = steerer.stopAtAndFace(target, endFacingRotation, delta);

		}else{
			reached = steerer.stopAt(target, delta);
		}
		if(reached){
			pathNodes.removeFirst();
		}
	}


}
