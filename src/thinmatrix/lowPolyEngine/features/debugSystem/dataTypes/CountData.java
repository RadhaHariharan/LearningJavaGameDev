package thinmatrix.lowPolyEngine.features.debugSystem.dataTypes;

import thinmatrix.lowPolyEngine.features.debugSystem.DebugData;
import thinmatrix.toolbox.math3d.Maths;

/**
 * A debug metric representing a per-frame integer count.
 *
 * <p>This is typically used to track how many times an event occurred within
 * a single frame—for example, triangles rendered, entities processed, or
 * draw calls issued. The count is accumulated during the frame and then
 * finalized when {@link #onFrameEnd()} is called.</p>
 *
 * <h2>Core Behavior</h2>
 * <ul>
 *     <li>The internal {@code count} is incremented throughout the frame.</li>
 *     <li>At the end of the frame, {@code displayCount} becomes the finalized value.</li>
 *     <li>After finalization, {@code count} resets to zero for the next frame.</li>
 *     <li>If freeze mode is enabled, {@code displayCount} does not change.</li>
 * </ul>
 *
 * <h2>Example Usage</h2>
 * <pre>{@code
 * CountData triCounter = new CountData("Triangles rendered", "tris");
 *
 * // During rendering:
 * triCounter.increase(meshTriangleCount);
 *
 * // At the end of the frame:
 * triCounter.onFrameEnd();
 *
 * System.out.println(triCounter.getName() + ": " + triCounter.getValue());
 * }</pre>
 *
 * <h2>Freeze Mode</h2>
 * <p>Calling {@link #freezeDisplayValue(int)} allows the metric to stop updating
 * and show a fixed value. This is useful for capturing peaks or pausing debug UI
 * during inspections.</p>
 *
 * @see DebugData
 */
public class CountData implements DebugData {

    /** Display name of this metric (e.g., "Triangles rendered"). */
    private final String name;

    /** Units to display (e.g., "tris", "entities"), may be null. */
    private final String units;

    /** Counter used internally during the frame. */
    private int count;

    /** Finalized value shown to the debug UI. */
    private int displayCount = 0;

    /** Whether the display value should stop updating. */
    private boolean freeze = false;

    /**
     * Creates a new count-based debug metric.
     *
     * @param name  descriptive name of the metric
     * @param units units to display (may be null)
     */
    public CountData(String name, String units) {
        this.name = name;
        this.units = units;
    }

    /**
     * Increments the internal counter by one.
     */
    public void increment() {
        count++;
    }

    /**
     * Increases the counter by the specified amount.
     *
     * @param amount value to add to the count
     */
    public void increase(int amount) {
        count += amount;
    }

    /**
     * Freezes the display value to a fixed number. The internal counter
     * will continue to update, but the debug UI will display the frozen value.
     *
     * @param value the value to lock the display to
     */
    public void freezeDisplayValue(int value) {
        this.displayCount = value;
        this.freeze = true;
    }

    /**
     * Called at the end of the frame to finalize and reset the counter.
     *
     * <p>If freeze mode is enabled, this method does nothing.</p>
     */
    @Override
    public void onFrameEnd() {
        if (freeze)
            return;

        this.displayCount = count;
        this.count = 0;
    }

    /**
     * Directly sets the current frame's counter.
     *
     * @param count the new value
     */
    public void set(int count) {
        this.count = count;
    }

    @Override
    public String getName() {
        return name;
    }

    /**
     * Returns the formatted display value.
     *
     * @return formatted count using {@link Maths#format(int)}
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
