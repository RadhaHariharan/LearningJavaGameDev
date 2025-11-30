package thinmatrix.lowPolyEngine.features.debugSystem.dataTypes;

import thinmatrix.lowPolyEngine.features.debugSystem.DebugData;
import thinmatrix.toolbox.math3d.Maths;

/**
 * A debug metric that displays a manually assigned integer value.
 *
 * <p>Unlike {@link CountData}, this class does not automatically reset or
 * update its value each frame. It simply stores a display count that can
 * be updated externally through {@link #set(int)}. This makes it suitable
 * for showing stable or externally computed values, such as memory usage,
 * static resource counts, or configuration-dependent metrics.</p>
 *
 * <h2>Typical Uses</h2>
 * <ul>
 *     <li>Displaying constant or rarely-changing debug information</li>
 *     <li>Showing values maintained by other systems</li>
 *     <li>Displaying snapshot values that should not auto-reset</li>
 * </ul>
 *
 * <h2>Example</h2>
 * <pre>{@code
 * CountDisplayData gpuBuffers = new CountDisplayData("GPU Buffers", null);
 * gpuBuffers.set(renderer.getTotalAllocatedBuffers());
 *
 * debugOverlay.draw(gpuBuffers.getName() + ": " + gpuBuffers.getValue());
 * }</pre>
 */
public class CountDisplayData implements DebugData {

    /** Human-readable name of this metric. */
    private final String name;

    /** Units of the value (e.g., "MB", "#", or null). */
    private final String units;

    /** The value displayed to the user. */
    private int displayCount = 0;

    /**
     * Creates a new display-only debug counter.
     *
     * @param name  the display name of the metric
     * @param units the units of the displayed value (may be null)
     */
    public CountDisplayData(String name, String units) {
        this.name = name;
        this.units = units;
    }

    /**
     * Sets the value to be displayed in the debug UI.
     *
     * @param value the integer value to show
     */
    public void set(int value) {
        this.displayCount = value;
    }

    /**
     * Does nothing, as this type does not automatically update per frame.
     */
    @Override
    public void onFrameEnd() {
        // No per-frame logic for static display values
    }

    @Override
    public String getName() {
        return name;
    }

    /**
     * Returns the formatted display value.
     *
     * <p>Formatting is delegated to {@link Maths#format(int)}.</p>
     *
     * @return the formatted count as a string
     */
    @Override
    public String getValue() {
        return Maths.format(displayCount);
    }

    @Override
    public String getUnits() {
        return units;
    }
}
