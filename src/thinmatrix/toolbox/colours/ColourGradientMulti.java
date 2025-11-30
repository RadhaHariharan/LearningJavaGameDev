package thinmatrix.toolbox.colours;

import java.util.Arrays;

public class ColourGradientMulti implements ColourGradient{

	private final GradientPoint[] points;

	public ColourGradientMulti(GradientPoint... gradientPoints){
		if(gradientPoints.length < 1)
			throw new IllegalArgumentException("Must provide at least one gradient point");
		this.points = gradientPoints;
		Arrays.sort(points, (a, b) -> Float.compare(a.position, b.position));
	}


	@Override
	public Colour get(float value) {
		if(value <= points[0].position)
			return points[0].colour;
		for(int i = 1; i < points.length; i++){
			if(value <= points[i].position){
				float blendValue = (value - points[i-1].position) / (points[i].position - points[i-1].position);
				return Colour.mix(points[i-1].colour, points[i].colour, blendValue, null);
			}
		}
		return points[points.length - 1].colour;
	}
}
