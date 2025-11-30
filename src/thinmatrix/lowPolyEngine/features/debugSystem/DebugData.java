package thinmatrix.lowPolyEngine.features.debugSystem;

/**
 * Base interface for all debug metrics used by the engine's debug system.
 *
 * <p>Implementations of this interface represent a single measurable value
 * such as FPS, triangle count, entity count, or any other per-frame statistic.
 * Engine subsystems update the values during a frame, and once the frame completes,
 * the {@link #onFrameEnd()} method is invoked to finalize or reset the metric.</p>
 *
 * <h2>Usage</h2>
 * <p>Concrete classes such as {@code FloatData}, {@code CountData},
 * and {@code CountTotalData} implement this interface to provide:</p>
 * <ul>
 *     <li>a name (label shown in UI)</li>
 *     <li>a numeric or string value</li>
 *     <li>units (e.g., "fps", "tris", "entities")</li>
 *     <li>frame finalization logic</li>
 * </ul>
 *
 * <h2>Example</h2>
 * <pre>{@code
 * public class FpsData implements DebugData {
 *     private float fps;
 *
 *     @Override
 *     public String getName() { return "FPS"; }
 *
 *     @Override
 *     public String getValue() { return String.format("%.1f", fps); }
 *
 *     @Override
 *     public String getUnits() { return "fps"; }
 *
 *     @Override
 *     public void onFrameEnd() {
 *         fps = calculateCurrentFps();
 *     }
 * }
 * }</pre>
 *
 * <h2>Integration</h2>
 * <p>All debug data objects are typically collected by {@link EngineDebug},
 * which invokes {@link #onFrameEnd()} once per frame and exposes the values
 * to debug overlays or diagnostic tools.</p>
 */
public interface DebugData {

    /**
     * Returns the human-readable name of this debug metric,
     * such as "FPS" or "Triangles rendered".
     *
     * @return the metric name
     */
    String getName();

    /**
     * Returns the current metric value formatted as a string.
     *
     * <p>The value is returned as a string so that implementations may apply
     * formatting (e.g., decimal places, commas, or text).</p>
     *
     * @return the current value as a string
     */
    String getValue();

    /**
     * Returns the units associated with the value.
     *
     * <p>Examples: "fps", "tris", "entities", "%", "MB".</p>
     *
     * @return the metric units, or {@code null} if unitless
     */
    String getUnits();

    /**
     * Called once at the end of every engine frame to allow the metric
     * to finalize its value, perform smoothing, reset counters, or any
     * other frame-dependent behavior.
     */
    void onFrameEnd();
}
