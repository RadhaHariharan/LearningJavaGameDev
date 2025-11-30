package thinmatrix.lowPolyEngine.features.debugSystem.dataTypes;

import thinmatrix.lowPolyEngine.features.debugSystem.DebugData;

/**
 * A debug metric that stores a floating-point value, typically used for
 * values such as frames per second, time measurements, or percentages.
 *
 * <p>This metric does not automatically reset per frame. Its value must be
 * updated externally using {@link #set(float)}.</p>
 *
 * <h2>Typical Uses</h2>
 * <ul>
 *     <li>FPS (frames per second)</li>
 *     <li>Delta time values</li>
 *     <li>Smoothed performance measurements</li>
 *     <li>Resource usage percentages</li>
 * </ul>
 *
 * <h2>Example</h2>
 * <pre>{@code
 * FloatData fps = new FloatData("FPS", "fps");
 * fps.set(61.4f);
 *
 * System.out.println(fps.getValue()); // "61.4"
 * }</pre>
 */
public class FloatData implements DebugData {

    /** Human-friendly name of the metric. */
    private final String name;

    /** Units for display (e.g., "fps", "%"). */
    private final String units;

    /** The stored floating-point value. */
    private float value;

    /**
     * Creates a new floating-point metric.
     *
     * @param name  display name
     * @param units value units (may be null)
     */
    public FloatData(String name, String units) {
        this.name = name;
        this.units = units;
    }

    /** {@inheritDoc} */
    @Override
    public String getName() {
        return name;
    }

    /**
     * Sets the displayed value.
     *
     * @param value new floating-point value
     */
    public void set(float value) {
        this.value = value;
    }

    /**
     * Returns the value formatted to a single decimal place.
     *
     * @return formatted float string
     */
    @Override
    public String getValue() {
        return String.format("%.1f", value);
    }

    /** {@inheritDoc} */
    @Override
    public String getUnits() {
        return units;
    }

    /** {@inheritDoc} */
    @Override
    public void onFrameEnd() {
        // No per-frame logic needed
    }
}
