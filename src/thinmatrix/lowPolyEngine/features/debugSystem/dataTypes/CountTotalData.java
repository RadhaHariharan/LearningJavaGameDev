package thinmatrix.lowPolyEngine.features.debugSystem.dataTypes;

import thinmatrix.lowPolyEngine.features.debugSystem.DebugData;
import thinmatrix.toolbox.math3d.Maths;

/**
 * A debug metric representing a pair of integer values: a per-frame count
 * and a total count. The displayed value is formatted as:
 *
 * <pre>{@code
 * count / total
 * }</pre>
 *
 * <p>This is useful when you want to show how many items were processed,
 * rendered, or updated relative to how many items existed or were available
 * during the frame.</p>
 *
 * <h2>Common Examples</h2>
 * <ul>
 *     <li>"Entities rendered / total entities"</li>
 *     <li>"Particles updated / total particles"</li>
 *     <li>"Meshes drawn / meshes in scene"</li>
 * </ul>
 *
 * <h2>Frame Behavior</h2>
 * <ul>
 *     <li>Values accumulate during the frame via {@link #incrementCount()},
 *         {@link #incrementTotal()}, or {@link #incrementBoth()}.</li>
 *     <li>At {@link #onFrameEnd()}, the display values are finalized.</li>
 *     <li>The internal counters reset afterward for the next frame.</li>
 * </ul>
 *
 * <h2>Example</h2>
 * <pre>{@code
 * CountTotalData entityStats = new CountTotalData("Entities rendered", null);
 *
 * // During rendering:
 * entityStats.incrementCount(); // rendered one
 * entityStats.incrementTotal(); // one exists
 *
 * // End of frame:
 * entityStats.onFrameEnd();
 *
 * // Displays e.g. "85/120"
 * debugOverlay.draw(entityStats.getValue());
 * }</pre>
 */
public class CountTotalData implements DebugData {

    /** Human-readable metric name. */
    private final String name;

    /** Units of measurement (may be null). */
    private final String units;

    /** Number of items processed this frame. */
    private int count;

    /** Number of items available this frame. */
    private int total;

    /** Finalized count for display. */
    private int displayCount = 0;

    /** Finalized total for display. */
    private int displayTotal = 0;

    /**
     * Creates a new metric that tracks both a count and a total.
     *
     * @param name  the name to display
     * @param units the value units (optional)
     */
    public CountTotalData(String name, String units) {
        this.name = name;
        this.units = units;
    }

    /** Increments only the processed count. */
    public void incrementCount() {
        count++;
    }

    /** Increments only the total available items. */
    public void incrementTotal() {
        total++;
    }

    /**
     * Increments both count and total, useful when an item exists and is processed.
     */
    public void incrementBoth() {
        incrementCount();
        incrementTotal();
    }

    /**
     * Finalizes display values and resets internal counters for the next frame.
     */
    @Override
    public void onFrameEnd() {
        this.displayCount = count;
        this.displayTotal = total;
        this.count = 0;
        this.total = 0;
    }

    /** Directly sets the per-frame processed count. */
    public void setCount(int count) {
        this.count = count;
    }

    /** Resets both count and total to zero. */
    public void setEmpty() {
        this.count = 0;
        this.total = 0;
    }

    /** Directly sets the total item count. */
    public void setTotal(int total) {
        this.total = total;
    }

    @Override
    public String getName() {
        return name;
    }

    /**
     * Returns the formatted value as:
     * <pre>
     * count / total
     * </pre>
     *
     * @return the formatted display string
     */
    @Override
    public String getValue() {
        String countString = Maths.format(displayCount);
        String totalString = Maths.format(displayTotal);
        return countString + "/" + totalString;
    }

    @Override
    public String getUnits() {
        return units;
    }
}
