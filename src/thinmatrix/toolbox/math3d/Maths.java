package thinmatrix.toolbox.math3d;

import org.lwjgl.util.vector.*;
import thinmatrix.toolbox.objectPools.Vec2Pool;
import thinmatrix.toolbox.objectPools.Vec3Pool;
import thinmatrix.toolbox.objectPools.Vec4Pool;
import thinmatrix.toolbox.rng.Noise;
import thinmatrix.toolbox.rng.RandomGenerator;

import java.text.NumberFormat;
import java.util.Random;

public class Maths {

	public static final RandomGenerator RAND = new RandomGenerator();
	public static final Noise NOISE = new Noise(10);

	public static final float PI_OVER_2 = (float) (Math.PI * 0.5f);
	public static final Vector3f X_AXIS = new Vector3f(1, 0, 0);
	public static final Vector3f Y_AXIS = new Vector3f(0, 1, 0);
	public static final Vector3f Z_AXIS = new Vector3f(0, 0, 1);

	public static final Vector3f UP = new Vector3f(0, 1, 0);
	public static final Vector3f FORWARD = new Vector3f(0, 0, -1);
	public static final Vector4f UP_4f = new Vector4f(0, 1, 0, 0);
	public static final Vector4f FORWARD_4f = new Vector4f(0, 0, -1, 0);
	public static final Vector4f RIGHT_4f = new Vector4f(1, 0, 0, 0);

	// *************************GENERAL UTILS***********************

	public static float clamp(float value, float min, float max) {
		return Math.max(min, Math.min(value, max));
	}

	public static float clamp0to1(float value) {
		return Math.max(0, Math.min(value, 1));
	}

	public static int clamp(int value, int min, int max) {
		return Math.max(min, Math.min(value, max));
	}

	public static float difference(float a, float b) {
		return Math.abs(a - b);
	}

	public static int difference(int a, int b) {
		return Math.abs(a - b);
	}

	public static float angleDifference(float start, float end) {
		float diff = end - start;
		diff %= 360;
		if (diff > 180) {
			diff = diff - 360;
		} else if (diff < -180) {
			diff = 360 + diff;
		}
		return diff;
	}

	/**
	 * A sine wave with period 1.
	 *
	 * @param t The x value, between 0 and 1 gives the full range of output values, but you can put any value in.
	 * @return The value of the sine wave at the given x value.
	 */
	public static float sineWave(float t) {
		return (float) Math.sin(Math.PI * 2 * t);
	}

	public static float triangleWave(float t) {
		return 1 - Math.abs((t + 0.25f) * 2 % 2 - 1);
	}

	/**
	 * A sine wave with period 1. The output is between 0 and 1.
	 *
	 * @param t The x value, between 0 and 1 gives the full range of output values, but you can put any value in.
	 * @return The value of the sine wave at the given x value, with minimum 0 and maximum 1.
	 */
	public static float sineWave0to1(float t) {
		return (float) Math.sin(Math.PI * 2 * t) * 0.5f + 0.5f;
	}

	/**
	 * @param min
	 * @param max
	 * @param time - periods have a length of 1
	 * @return
	 */
	public static float quickSin(float min, float max, float time) {
		float x = 1 - Math.abs((time + 0.25f) * 2 % 2 - 1);
		return smoothInterpolate(min, max, x);
	}

	/**
	 * Acts like sin wave, between -1 and 1.
	 *
	 * @param time - Between 0 and 1.
	 * @return The value of the sin wave at the given time.
	 */
	public static float quickSin(float time) {
		return quickSin(-1, 1, time);
	}

	// **************************FORMATTING**************************

	public static String format(int number) {
		return NumberFormat.getIntegerInstance().format(number);
	}

	public static String formatNormalizedFloatToPercent(float val0To1) {
		return Math.round(val0To1 * 100) + "%";
	}

	public static String formatIncreaseFactorToPercent(float increaseFactor) {
		return calcPercentFromIncreaseFactor(increaseFactor) + "%";
	}

	/**
	 * Converts a decimal to a percentage string, e.g. 0.5 to "50%".
	 *
	 * @param decimal The decimal to convert.
	 * @return The decimal as a percentage string.
	 */
	public static String formatDecimalToPercent(float decimal) {
		return Math.round(decimal * 100) + "%";
	}

	public static int calcPercentFromIncreaseFactor(float increaseFactor) {
		return Math.round((increaseFactor - 1) * 100);
	}

	public static String formatTo1Dp(float number) {
		return String.format("%.1f", number);
	}

	/**
	 * Formats a duration of time into seconds, minutes or hours. Up to 60 secs is shown as "34s". Up to 60 mins is
	 * shown as 35mins 40s. Above is shown as 3h 45mins
	 *
	 * @param timeSeconds The time to format in seconds.
	 * @return The formatted time.
	 */
	public static String formatSeconds(float timeSeconds) {//LANG needs localization
		if (timeSeconds < 60) {
			return ((int) timeSeconds) + "s";
		} else if (timeSeconds < 3600) {
			int mins = (int) (timeSeconds / 60);
			int seconds = (int) (timeSeconds % 60);
			return mins + "m" + " " + seconds + "s";
		} else {
			int hours = (int) (timeSeconds / 3600);
			int mins = (int) ((timeSeconds % 3600) / 60);
			return hours + "h" + " " + mins + "m";
		}
	}

	/**
	 * Abbreviates a number to a string, for stack counts.
	 *
	 * @param inputNum - number to abbreviate
	 * @return The number abbreviated, as a string.
	 */
	public static String formatAbbreviatedNumber(long inputNum) {
		// TODO localization
		String suffix;
		String number;
		if (inputNum >= 10000000000L) {
			number = String.valueOf(inputNum / 1000000000L);
			suffix = "B";
		} else if (inputNum >= 1000000000) {
			number = String.format("%.1f", Math.floor((float) inputNum / 100000000) / 10f);
			suffix = "B";
		} else if (inputNum >= 10000000) {
			number = String.valueOf(inputNum / 1000000);
			suffix = "M";
		} else if (inputNum >= 1000000) {
			number = String.format("%.1f", Math.floor((float) inputNum / 100000) / 10f);
			suffix = "M";
		} else if (inputNum >= 10000) {
			number = String.valueOf(inputNum / 1000);
			suffix = "K";
		} else if (inputNum >= 1000) {
			number = String.format("%.1f", Math.floor((float) inputNum / 100) / 10f);
			suffix = "K";
		} else {
			suffix = "";
			number = String.valueOf(inputNum);
		}
		return number + suffix;
	}

	public static String formatVec3ForCode(Vector3f point) {
		return "new Vector3f(" + point.x + "f, " + point.y + "f, " + point.z + "f),";
	}

	public static String formatLong(long number) {
		return NumberFormat.getNumberInstance().format(number);
	}

	private static final String[] romanSymbols = {"X", "IX", "V", "IV", "I"};
	private static final int[] romanValues = {10, 9, 5, 4, 1};

	/**
	 * Converts small ints into roman numerals. Only uses symbols up to X though. If you need a number more than 40 it
	 * will be incorrect.
	 *
	 * @param num Number to convert (less than 40).
	 * @return Roman numeral representation of the number.
	 */
	public static String intToRoman(int num) {
		StringBuilder result = new StringBuilder();
		for (int i = 0; i < romanValues.length; i++) {
			while (num >= romanValues[i]) {
				num -= romanValues[i];
				result.append(romanSymbols[i]);
			}
		}
		return result.toString();
	}

	// ********************MATRIX MATHS***************************

	public static Matrix4f createModelMatrix(Vector3f pos, float rotY, float scale) {
		Matrix4f modelMatrix = new Matrix4f();
		Matrix4f.translate(pos, modelMatrix, modelMatrix);
		Matrix4f.rotate((float) Math.toRadians(rotY), Y_AXIS, modelMatrix, modelMatrix);
		Matrix4f.scale(new Vector3f(scale, scale, scale), modelMatrix, modelMatrix);
		return modelMatrix;
	}

	public static Matrix4f createModelMatrix(Vector3f pos, float rotY, float scaleX, float scaleY, float scaleZ) {
		Matrix4f modelMatrix = new Matrix4f();
		Matrix4f.translate(pos, modelMatrix, modelMatrix);
		Matrix4f.rotate((float) Math.toRadians(rotY), Y_AXIS, modelMatrix, modelMatrix);
		Matrix4f.scale(new Vector3f(scaleX, scaleY, scaleZ), modelMatrix, modelMatrix);
		return modelMatrix;
	}

	public static void updateModelMatrix(Matrix4f modelMatrix, Vector3f pos, float rotY, float scale) {
		modelMatrix.setIdentity();
		Matrix4f.translate(pos, modelMatrix, modelMatrix);
		Matrix4f.scale(new Vector3f(scale, scale, scale), modelMatrix, modelMatrix);
		Matrix4f.rotate((float) Math.toRadians(rotY), Y_AXIS, modelMatrix, modelMatrix);
	}

	public static void updateModelMatrix(Matrix4f modelMatrix, Vector3f pos, float rotY, Vector3f scale) {
		modelMatrix.setIdentity();
		Matrix4f.translate(pos, modelMatrix, modelMatrix);
		Matrix4f.scale(scale, modelMatrix, modelMatrix);
		Matrix4f.rotate((float) Math.toRadians(rotY), Y_AXIS, modelMatrix, modelMatrix);
	}

	public static Matrix2f createRotationMatrix(float rotation, Matrix2f result) {
		if (result == null)
			result = new Matrix2f();
		float radians = (float) Math.toRadians(rotation);
		result.m00 = (float) Math.cos(radians);
		result.m01 = (float) -Math.sin(radians);
		result.m10 = (float) Math.sin(radians);
		result.m11 = (float) Math.cos(radians);
		return result;
	}

	public static void rotateMatrix(Matrix4f modelMatrix, float rotX, float rotY, float rotZ) {
		Matrix4f.rotate((float) Math.toRadians(rotY), Y_AXIS, modelMatrix, modelMatrix);
		Matrix4f.rotate((float) Math.toRadians(rotX), X_AXIS, modelMatrix, modelMatrix);
		Matrix4f.rotate((float) Math.toRadians(rotZ), Z_AXIS, modelMatrix, modelMatrix);
	}

	/**
	 * Rotates the model matrix by the euler rotations provided. In order, x, y, then z.
	 *
	 * @param modelMatrix    The matrix to rotate.
	 * @param eulerRotations The x, y, z euler rotations to apply.
	 */
	public static void rotateMatrix(Matrix4f modelMatrix, Vector3f eulerRotations) {
		Matrix4f.rotate((float) Math.toRadians(eulerRotations.x), X_AXIS, modelMatrix, modelMatrix);
		Matrix4f.rotate((float) Math.toRadians(eulerRotations.y), Y_AXIS, modelMatrix, modelMatrix);
		Matrix4f.rotate((float) Math.toRadians(eulerRotations.z), Z_AXIS, modelMatrix, modelMatrix);
	}

	public static void scaleMatrix(Matrix4f modelMatrix, float scale) {
		Vector3f scaleVector = Vec3Pool.get(scale, scale, scale);
		modelMatrix.scale(scaleVector);
		Vec3Pool.release(scaleVector);
	}

	public static void rotateMatrix(float rotationDegrees, Vector3f axis, Matrix4f modelMatrix) {
		Matrix4f.rotate((float) Math.toRadians(rotationDegrees), axis, modelMatrix, modelMatrix);
	}

	public static void updateModelMatrix(Matrix4f modelMatrix, Vector3f pos, float yaw, float pitch, float roll,
	                                     float scale, float pivotHeight) {
		modelMatrix.setIdentity();
		Matrix4f.translate(pos, modelMatrix, modelMatrix);
		Matrix4f.scale(new Vector3f(scale, scale, scale), modelMatrix, modelMatrix);
		Matrix4f.rotate((float) Math.toRadians(yaw), Y_AXIS, modelMatrix, modelMatrix);
		rotateMatrix(modelMatrix, pitch, X_AXIS, pivotHeight);
		rotateMatrix(modelMatrix, roll, Z_AXIS, pivotHeight);
	}

	public static void updateModelMatrix(Matrix4f modelMatrix, Vector3f pos, float yaw, float pitch, float roll,
	                                     Vector3f scale, float pivotHeight) {
		modelMatrix.setIdentity();
		Matrix4f.translate(pos, modelMatrix, modelMatrix);
		Matrix4f.scale(scale, modelMatrix, modelMatrix);
		Matrix4f.rotate((float) Math.toRadians(yaw), Y_AXIS, modelMatrix, modelMatrix);
		rotateMatrix(modelMatrix, pitch, X_AXIS, pivotHeight);
		rotateMatrix(modelMatrix, roll, Z_AXIS, pivotHeight);
	}

	public static void updateModelMatrix(Matrix4f modelMatrix, Vector3f pos, float yaw, float pitch, float roll,
	                                     float scale, Vector3f pivotPoint) {
		modelMatrix.setIdentity();
		Matrix4f.translate(pos, modelMatrix, modelMatrix);
		Matrix4f.scale(new Vector3f(scale, scale, scale), modelMatrix, modelMatrix);
		Matrix4f.translate(pivotPoint, modelMatrix, modelMatrix);
		Matrix4f.rotate((float) Math.toRadians(yaw), Y_AXIS, modelMatrix, modelMatrix);
		Matrix4f.rotate((float) Math.toRadians(pitch), X_AXIS, modelMatrix, modelMatrix);
		Matrix4f.rotate((float) Math.toRadians(roll), Z_AXIS, modelMatrix, modelMatrix);
		Matrix4f.translate(new Vector3f(-pivotPoint.x, -pivotPoint.y, -pivotPoint.z), modelMatrix, modelMatrix);
	}

	public static void updateModelMatrix(Matrix4f modelMatrix, Vector3f pos, float yaw, float pitch, float roll,
	                                     Vector3f scale, Vector3f pivotPoint) {
		modelMatrix.setIdentity();
		Matrix4f.translate(pos, modelMatrix, modelMatrix);
		Matrix4f.translate(pivotPoint, modelMatrix, modelMatrix);
		Matrix4f.scale(scale, modelMatrix, modelMatrix);
		Matrix4f.rotate((float) Math.toRadians(yaw), Y_AXIS, modelMatrix, modelMatrix);
		Matrix4f.rotate((float) Math.toRadians(pitch), X_AXIS, modelMatrix, modelMatrix);
		Matrix4f.rotate((float) Math.toRadians(roll), Z_AXIS, modelMatrix, modelMatrix);
		Matrix4f.translate(new Vector3f(-pivotPoint.x, -pivotPoint.y, -pivotPoint.z), modelMatrix, modelMatrix);
	}

	private static void rotateMatrix(Matrix4f matrix, float angle, Vector3f axis, float pivotHeight) {
		if (angle == 0)
			return;
		Vector3f pivotPoint = pivotHeight == 0 ? null : Vec3Pool.get(0, pivotHeight, 0);
		if (pivotPoint != null) {
			Matrix4f.translate(pivotPoint, matrix, matrix);
		}
		Matrix4f.rotate((float) Math.toRadians(angle), axis, matrix, matrix);
		if (pivotPoint != null) {
			pivotPoint.negate();
			Matrix4f.translate(pivotPoint, matrix, matrix);
			Vec3Pool.release(pivotPoint);
		}

	}

	public static void updateViewMatrix(Matrix4f viewMatrix, Vector3f pos, float pitch, float yaw) {
		viewMatrix.setIdentity();
		Matrix4f.rotate((float) Math.toRadians(pitch), X_AXIS, viewMatrix, viewMatrix);
		Matrix4f.rotate((float) Math.toRadians(yaw), Y_AXIS, viewMatrix, viewMatrix);
		Vector3f negativeCameraPos = new Vector3f(-pos.x, -pos.y, -pos.z);
		Matrix4f.translate(negativeCameraPos, viewMatrix, viewMatrix);
	}

	/**
	 * Calculates a projection matrix. The vertical FOV is fixed while the aspect ratio is within normal range (not
	 * wider than wideAspectRatio). After that, the horizontal FOV stays fixed and the vertical FOV can reduce under the
	 * provided value. This stops the horizontal FOV getting too crazy at wide aspect ratios.
	 *
	 * @param projectionMatrix The matrix to store the result in.
	 * @param nearPlane        The near plane distance.
	 * @param farPlane         The far plane distance.
	 * @param verticalFov      The vertical field of view in degrees - until the aspect ratio is wider than the
	 *                         wideAspectRatio, then the horizontal fov is fixed and the vertical can reduce.
	 * @param aspectRatio      The aspect ratio of the screen.
	 * @param wideAspectRatio  The aspect ratio at which the FOV for the horizontal becomes fixed and the vertical FOV
	 *                         is no longer.
	 */
	public static void calculateFittingProjectionMatrix(Matrix4f projectionMatrix, float nearPlane, float farPlane,
	                                                    float verticalFov, float aspectRatio, float wideAspectRatio) {
		float c = (float) ((1f / Math.tan(Math.toRadians(verticalFov / 2f))));
		float x_scale;
		float y_scale;
		if (aspectRatio <= wideAspectRatio) {
			y_scale = c;
			x_scale = y_scale / aspectRatio;
		} else {
			x_scale = c / wideAspectRatio;
			y_scale = x_scale * aspectRatio;
		}
		projectionMatrix.setIdentity();
		float frustum_length = farPlane - nearPlane;
		projectionMatrix.m00 = x_scale;
		projectionMatrix.m11 = y_scale;
		projectionMatrix.m22 = (-(farPlane + nearPlane) / frustum_length);
		projectionMatrix.m23 = -1;
		projectionMatrix.m32 = (-(2 * nearPlane * farPlane) / frustum_length);
		projectionMatrix.m33 = 0;
	}

	public static void calculateProjectionMatrix(Matrix4f projectionMatrix, float nearPlane, float farPlane,
	                                             float verticalFov, float aspectRatio) {
		projectionMatrix.setIdentity();
		float y_scale = (float) ((1f / Math.tan(Math.toRadians(verticalFov / 2f))));
		float x_scale = y_scale / aspectRatio;
		float frustum_length = farPlane - nearPlane;

		projectionMatrix.m00 = x_scale;
		projectionMatrix.m11 = y_scale;
		projectionMatrix.m22 = (-(farPlane + nearPlane) / frustum_length);
		projectionMatrix.m23 = -1;
		projectionMatrix.m32 = (-(2 * nearPlane * farPlane) / frustum_length);
		projectionMatrix.m33 = 0;
	}

	/**
	 * Converts the given world position (+ an extra height offset) into screen space coordinates. Good for calculating the position of a UI that should be a given height
	 * above some entity's position.
	 *
	 * @param position The anchor position in the world.
	 * @param heightOffset The height about the anchor position that should be used to calculate the screen position.
	 * @param projectionViewMatrix The projection-view matrix of the camera
	 * @return The screen space coordinates (0,0 top lef, 1,1 bottom right).
	 */
	public static Vector3f convertToScreenSpace(Vector3f position, float heightOffset, Matrix4f projectionViewMatrix) {
		Vector3f newPosition = Vec3Pool.get(position);
		newPosition.y += heightOffset;
		Vector3f screenCoords = convertToScreenSpace(newPosition, projectionViewMatrix);
		Vec3Pool.release(newPosition);
		return screenCoords;
	}

	/**
	 * Converts the given world position into screen space coordinates.
	 * @param position The world position.
	 * @param projectionViewMatrix The projection-view matrix of the camera.
	 * @return The corresponding screen space coordinates (0,0 top left, 1,1 bottom right). Z is depth.
	 */
	public static Vector3f convertToScreenSpace(Vector3f position, Matrix4f projectionViewMatrix) {
		Vector4f coords = Vec4Pool.get(position.x, position.y, position.z, 1f);
		Matrix4f.transform(projectionViewMatrix, coords, coords);
		Vector3f screenCoords = clipSpaceToScreenSpace(coords);
		Vec4Pool.release(coords);
		return screenCoords;
	}

	private static Vector3f clipSpaceToScreenSpace(Vector4f coords) {
		if (coords.w <= 0) {
			return new Vector3f(-1, -1, -1);
		}
		return new Vector3f(((coords.x / coords.w) + 1) / 2f, 1 - (((coords.y / coords.w) + 1) / 2f), coords.z);
	}


	// *******************VECTOR MATHS****************************

	public static float distance(float x0, float y0, float x1, float y1) {
		return (float) Math.sqrt(distanceSquared(x0, y0, x1, y1));
	}

	/**Gets the horizontal distance (on the x,z plane) between two 3d points. i.e. ignores the height values.
	 * @param point0 One point
	 * @param point1 The other point
	 * @return The horizontal distance between the two points.
	 */
	public static float distance2d(Vector3f point0, Vector3f point1){
		return distance(point0.x, point0.z, point1.x, point1.z);
	}

	public static float distanceSquared(float x0, float y0, float x1, float y1) {
		float deltaX = x1 - x0;
		float deltaY = y1 - y0;
		return (deltaX * deltaX) + (deltaY * deltaY);
	}

	/**
	 * If vecB was projected onto vecA, this gives how far along vecA the projection would be (relative to the length of
	 * vecA). E.g. if vecA and vecB are facing the same direction, and vecB is twice as long as vecA, this will return
	 * 2.
	 *
	 * @param vecA The base vector
	 * @param vecB The vector to be projected onto vecA
	 * @return The scalar of the projection, as  a proportion of the length of vecA.
	 */
	public static float projectionScalarProportion(Vector2f vecA, Vector2f vecB) {
		return Vector2f.dot(vecA, vecB) / vecA.lengthSquared();
	}

	public static float distanceSquared(float x0, float y0, float z0, float x1, float y1, float z1) {
		float deltaX = x1 - x0;
		float deltaY = y1 - y0;
		float deltaZ = z1 - z0;
		return (deltaX * deltaX) + (deltaY * deltaY) + (deltaZ * deltaZ);
	}

	public static float distanceSquared(Vector3f point0, Vector3f point1) {
		return distanceSquared(point0.x, point0.y, point0.z, point1.x, point1.y, point1.z);
	}

	public static float distanceSquared(Vector2f point0, Vector2f point1) {
		return distanceSquared(point0.x, point0.y, point1.x, point1.y);
	}

	public static float distance(Vector2f point0, Vector2f point1) {
		return distance(point0.x, point0.y, point1.x, point1.y);
	}

	public static float distance(Vector3f point0, Vector3f point1) {
		return distance(point0.x, point0.y, point0.z, point1.x, point1.y, point1.z);
	}

	public static float distance(float x1, float y1, float z1, float x2, float y2, float z2) {
		return (float) Math.sqrt(distanceSquared(x1, y1, z1, x2, y2, z2));
	}

	/**
	 * Gets the y rotation angle in degrees to make an entity face in the specified direction.
	 *
	 * @param direction2D The direction to face.
	 * @return The y rotation angle in degrees.
	 */
	public static float getFacingAngle(Vector2f direction2D) {
		if (direction2D.x == 0 && direction2D.y == 0)
			return 0;
		return -(float) Math.toDegrees(Math.atan2(direction2D.y, direction2D.x) - Maths.PI_OVER_2);
	}

	/**For entity rot y rotations. Converts it into the x,z direction vector.
	 * @param angle The y rotation of an entity
	 * @param result A vector to store the result in. If null, a new vector is created.
	 * @return The direction vector (x, z) corresponding to the angle.
	 */
	public static Vector2f getDirectionFromAngle(float angle, Vector2f result) {
		if (result == null)
			result = new Vector2f();
		result.x = (float) Math.sin(Math.toRadians(angle));
		result.y = (float) Math.cos(Math.toRadians(angle));
		result.normalise();
		return result;
	}

	public static Vector3f calculateEdgeNormal(Vector2f vertex0, Vector2f vertex1) {
		Vector2f direction = Vector2f.sub(vertex0, vertex1, Vec2Pool.get());
		Vector3f normalVector = new Vector3f(direction.y, 0, -direction.x);
		normalVector.normalise();
		Vec2Pool.release(direction);
		return normalVector;
	}

	public static Vector2f getDirection(Vector2f fromPoint, Vector2f toPoint, Vector2f result) {
		if (result == null)
			result = new Vector2f();
		Vector2f.sub(toPoint, fromPoint, result);
		result.normalise();
		return result;
	}

	public static Vector2f translate(Vector2f point, Vector2f direction, float distance, Vector2f result) {
		if (result == null)
			result = new Vector2f();
		Vector2f offset = Vec2Pool.get(direction);
		offset.scale(distance);
		Vector2f.add(point, offset, result);
		Vec2Pool.release(offset);
		return result;
	}

	public static Vector3f transform3dVector(Matrix4f transform, Vector3f vector) {
		Vector4f temp = Vec4Pool.get(vector, 1f);
		Matrix4f.transform(transform, temp, temp);
		vector.set(temp);
		Vec4Pool.release(temp);
		return vector;
	}

	public static void capVectorLength(Vector2f vec, float maxLength) {
		if (vec.length() > maxLength) {
			setSize(vec, maxLength);
		}
	}

	public static boolean isSizeZero(Vector2f vec) {
		return vec.x == 0 && vec.y == 0;
	}

	public static void setSize(Vector2f vector, float size) {
		vector.normalise();
		vector.scale(size);
	}

	public static Vector3f translateVec3(Vector3f vector, Vector3f additional) {
		return Vector3f.add(vector, additional, vector);
	}

	/**
	 * @param x
	 * @param y
	 * @return The length-squared of the vector (x, y).
	 */
	public static float lengthSquaredVec2(float x, float y) {
		return x * x + y * y;
	}

	public static Vector3f translateVec3(Vector3f vector, float x, float y, float z) {
		vector.x += x;
		vector.y += y;
		vector.z += z;
		return vector;
	}

	// *****************************************GEOMETRY***********************

	/**
	 * Gets the normal of a triangle. Points must be provided in anti-clockwise order (when looking at front face). If
	 * the triangle has an area of 0 then an up vector is returned.
	 *
	 * @param p0
	 * @param p1
	 * @param p2
	 * @return normalised normal of the triangle.
	 */
	public static Vector3f calcNormalOfTriangle(Vector3f p0, Vector3f p1, Vector3f p2) {
		Vector3f vectorA = Vector3f.sub(p1, p0, Vec3Pool.get());
		Vector3f vectorB = Vector3f.sub(p2, p0, Vec3Pool.get());
		Vector3f result = Vector3f.cross(vectorA, vectorB, null);
		Vec3Pool.release(vectorA, vectorB);
		if (result.x == 0 && result.y == 0 && result.z == 0) {// if triangle has area of 0
			result.y = 1;
			return result;
		}
		result.normalise();
		return result;
	}

	/**
	 * Takes an angle (in degrees) of any value, positive or negative and not necessarily within the range 0-360, and
	 * converts it to the range -180 to 180 degrees.
	 *
	 * @param angle The input angle in degrees.
	 * @return The same angle represented in the range -180 to 180 degrees.
	 */
	public static float normalizeAngle(float angle) {
		angle = angle % 360;
		if (angle > 180) {
			angle -= 360;
		}
		if (angle < -180) {
			angle += 360;
		}
		return angle;
	}

	public static float verticalFovToHorizontalFov(float verticalFov, float aspectRatio) {
		return (float) Math.toDegrees(2 * Math.atan(Math.tan(Math.toRadians(verticalFov) / 2) * aspectRatio));
	}

	public static float horizontalFovToVerticalFov(float horizontalFov, float aspectRatio) {
		return (float) Math.toDegrees(2 * Math.atan(Math.tan(Math.toRadians(horizontalFov) / 2) / aspectRatio));
	}

	public static Vector3f randomPointOnCircle(Vector3f normal, float radius) {
		// TODO pools for vectors
		Random random = new Random();
		Vector3f randomPerpendicular = new Vector3f();
		do {
			Vector3f randomVector = Maths.generateRandomUnitVector();
			Vector3f.cross(randomVector, normal, randomPerpendicular);
		} while (randomPerpendicular.length() == 0);
		randomPerpendicular.normalise();
		randomPerpendicular.scale(radius);
		float a = random.nextFloat();
		float b = random.nextFloat();
		if (a > b) {
			float temp = a;
			a = b;
			b = temp;
		}
		float randX = (float) (b * Math.cos(2 * Math.PI * (a / b)));
		float randY = (float) (b * Math.sin(2 * Math.PI * (a / b)));
		float distance = new Vector2f(randX, randY).length();
		randomPerpendicular.scale(distance);
		return randomPerpendicular;
	}

	public static Vector3f generateRandomUnitVector() {
		return generateRandomUnitVector(null);
	}

	public static Vector3f generateRandomUnitVector(Vector3f dest) {
		Vector3f result = dest == null ? new Vector3f() : dest;
		float theta = (float) (RAND.randFloat() * 2f * Math.PI);
		result.z = (RAND.randFloat() * 2) - 1;
		float rootOneMinusZSquared = (float) Math.sqrt(1 - result.z * result.z);
		result.x = (float) (rootOneMinusZSquared * Math.cos(theta));
		result.y = (float) (rootOneMinusZSquared * Math.sin(theta));
		return result;
	}

	/**
	 * Rotate a 3D direction using a transformation matrix. The result is stored in the same vector instance.
	 *
	 * @param vector         The 3d direction to rotate.
	 * @param transformation - The transformation matrix containing the desired rotation.
	 */
	public static void rotateVec3(Vector3f vector, Matrix4f transformation) {
		Vector4f vec = Vec4Pool.get(vector, 0f);
		Matrix4f.transform(transformation, vec, vec);
		vector.set(vec);
		Vec4Pool.release(vec);
	}

	public static Vector3f generateRandomUnitVectorWithinCone(Vector3f coneDirection, float angle, Vector3f result) {
		angle = (float) Math.toRadians(angle);
		float cosAngle = (float) Math.cos(angle);
		Random random = new Random();
		float theta = (float) (random.nextFloat() * 2f * Math.PI);
		float z = cosAngle + (random.nextFloat() * (1 - cosAngle));
		float rootOneMinusZSquared = (float) Math.sqrt(1 - z * z);
		float x = (float) (rootOneMinusZSquared * Math.cos(theta));
		float y = (float) (rootOneMinusZSquared * Math.sin(theta));

		Vector4f direction = Vec4Pool.get(x, y, z, 1);
		if (coneDirection.x != 0 || coneDirection.y != 0 || (coneDirection.z != 1 && coneDirection.z != -1)) {
			Vector3f rotateAxis = Vector3f.cross(coneDirection, new Vector3f(0, 0, 1), null);// TODO use pools
			rotateAxis.normalise();
			float rotateAngle = (float) Math.acos(Vector3f.dot(coneDirection, new Vector3f(0, 0, 1)));
			Matrix4f rotationMatrix = new Matrix4f();// TODO reuse matrix to save memory?
			rotationMatrix.rotate(-rotateAngle, rotateAxis);
			Matrix4f.transform(rotationMatrix, direction, direction);
		} else if (coneDirection.z == -1) {
			direction.z *= -1;
		}
		if (result == null) {
			result = new Vector3f();
		}
		result.set(direction);
		Vec4Pool.release(direction);
		return result;
	}

	// ********************INTERPOLATION****************************

	public static float mix(float a, float b, float blendFactor) {
		return a + blendFactor * (b - a);
	}

	public static Vector3f mix(Vector3f vecA, Vector3f vecB, Vector3f out, float blendFactor) {
		out.x = mix(vecA.x, vecB.x, blendFactor);
		out.y = mix(vecA.y, vecB.y, blendFactor);
		out.z = mix(vecA.z, vecB.z, blendFactor);
		return out;
	}

	public static float map0to1Range(float lowerBound, float upperBound, float value) {
		return (value - lowerBound) / (upperBound - lowerBound);
	}

	public static float map0to1RangeClamped(float lowerBound, float upperBound, float value) {
		return Maths.clamp(map0to1Range(lowerBound, upperBound, value), 0, 1);
	}

	public static float mapRanges(float value, float inputLowerBound, float inputUpperBound, float outputLowerBound, float outputUpperBound) {
		return outputLowerBound + (outputUpperBound - outputLowerBound) * ((value - inputLowerBound) / (inputUpperBound - inputLowerBound));
	}

	public static float mapRangesClamped(float value, float inputLowerBound, float inputUpperBound, float outputLowerBound, float outputUpperBound) {
		float blend = (value - inputLowerBound) / (inputUpperBound - inputLowerBound);
		blend = Maths.clamp0to1(blend);
		return outputLowerBound + (outputUpperBound - outputLowerBound) * blend;
	}

	public static Vector2f mix(Vector2f vecA, Vector2f vecB, Vector2f out, float blendFactor) {
		out.x = mix(vecA.x, vecB.x, blendFactor);
		out.y = mix(vecA.y, vecB.y, blendFactor);
		return out;
	}

	public static Vector3f mixXZ(Vector3f vecA, Vector3f vecB, Vector3f out, float blendFactor) {
		out.x = mix(vecA.x, vecB.x, blendFactor);
		out.z = mix(vecA.z, vecB.z, blendFactor);
		return out;
	}

	public static float smoothInterpolate(float a, float b, float blend) {
		blend = Easing.smoothstep2(blend);
		return mix(a, b, blend);
	}

	public static float smoothStep(float edge0, float edge1, float x) {
		x = map0to1RangeClamped(edge0, edge1, x);
		return Easing.smoothstep2(x);
	}

	public static float smootherStep(float edge0, float edge1, float x) {
		x = map0to1RangeClamped(edge0, edge1, x);
		return Easing.smoothstep3(x);
	}

	/**
	 * Used to move a float value towards a target value at a constant speed. Won't overshoot - will end up at exactly
	 * the target value.
	 *
	 * @param current The current value.
	 * @param target  The target value to move towards.
	 * @param speed   The speed at which the value moves towards the target, units per second.
	 * @param delta   Delta value in seconds
	 * @return The new value after moving towards the target this frame.
	 */
	public static float lerpTowards(float current, float target, float speed, float delta) {
		float changeAmount = speed * delta;
		if (current == target) {
			return target;
		}
		if (current < target) {
			current += changeAmount;
			if (current > target) {
				return target;
			}
		} else {
			current -= changeAmount;
			if (current < target) {
				return target;
			}
		}
		return current;
	}

}
