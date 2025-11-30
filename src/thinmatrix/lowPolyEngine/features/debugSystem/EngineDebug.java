package thinmatrix.lowPolyEngine.features.debugSystem;

import thinmatrix.lowPolyEngine.features.debugSystem.dataTypes.CountData;
import thinmatrix.lowPolyEngine.features.debugSystem.dataTypes.CountTotalData;
import thinmatrix.lowPolyEngine.features.debugSystem.dataTypes.FloatData;

import java.util.ArrayList;
import java.util.List;

/**
 * Centralized container for all engine-side debug and performance metrics.
 *
 * <p>This class holds references to various {@link DebugData} implementations
 * such as frame rate, triangle counts, and entity counts, and provides a
 * unified interface for updating these metrics once per frame.</p>
 *
 * <h2>Purpose</h2>
 * <p>EngineDebug acts as the core debug-monitoring hub inside the engine.
 * It allows different subsystems—rendering, terrain, batching, entity
 * management—to report statistics that can then be displayed in a debug HUD
 * or logged for analysis.</p>
 *
 * <h2>Typical Debug Metrics Managed</h2>
 * <ul>
 *     <li>Frames per second (FPS)</li>
 *     <li>Total triangles rendered for entities</li>
 *     <li>Total triangles rendered from terrain/static batches</li>
 *     <li>Number of dynamic entities rendered</li>
 *     <li>Number of static mesh batches rendered</li>
 * </ul>
 *
 * <h2>Update Cycle</h2>
 * <p>At the end of each frame, the engine calls {@link #endFrame()}.
 * This signals all registered {@link DebugData} entries to finalize their
 * per-frame logic—typically resetting counters or computing smoothed averages.</p>
 *
 * <h2>Example Usage</h2>
 * <pre>{@code
 * EngineDebug debug = new EngineDebug();
 *
 * // During rendering:
 * debug.entityTris.add(500);
 * debug.dynamicEntities.increment();
 *
 * // End of frame:
 * debug.endFrame();
 *
 * // Get all metrics to render the debug overlay
 * for (DebugData data : debug.getAllDebugData()) {
 *     overlay.drawText(data.getDisplayString());
 * }
 * }</pre>
 */
public class EngineDebug {

    /** Current frame rate (frames per second). */
    public final FloatData fps;

    /** Total triangles rendered for dynamic entities this frame. */
    public final CountData entityTris;

    /** Total triangles rendered from static/terrain batches this frame. */
    public final CountData terrainTris;

    /** Number of dynamic entities rendered in the current frame. */
    public final CountTotalData dynamicEntities;

    /** Number of static mesh batches rendered in the current frame. */
    public final CountTotalData staticBatches;

    /** List of all registered debug metrics. */
    private final List<DebugData> allData = new ArrayList<>();

    /**
     * Constructs the EngineDebug object and registers all default debug metrics.
     *
     * <p>Each metric is assigned a user-friendly label which may later be used
     * for displaying values in a debug overlay or console.</p>
     */
    public EngineDebug() {
        this.fps = registerData(new FloatData("Fps", null));
        this.entityTris = registerData(new CountData("Entity triangles rendered", null));
        this.terrainTris = registerData(new CountData("Static batch triangles rendered", null));
        this.dynamicEntities = registerData(new CountTotalData("Entities rendered", null));
        this.staticBatches = registerData(new CountTotalData("Static batches rendered", null));
    }

    /**
     * Signals that the current frame has ended and notifies all registered
     * {@link DebugData} objects so they can finalize their per-frame state.
     *
     * <p>This is typically called once per engine frame, after all updates and
     * rendering have occurred.</p>
     */
    public final void endFrame() {
        for (DebugData data : allData) {
            data.onFrameEnd();
        }
    }

    /**
     * Returns a list of all registered debug data objects.
     *
     * <p>This can be used by a GUI debug overlay, system profiler, or diagnostic
     * logger to iterate through all metrics and display their values.</p>
     *
     * @return a reference to the internal list of all debug metrics
     */
    public List<DebugData> getAllDebugData() {
        return allData;
    }

    /**
     * Registers a debug metric and adds it to the managed list.
     *
     * @param data the debug data object to register
     * @param <T>  a type extending {@link DebugData}
     * @return the same data instance for convenience (method chaining)
     */
    protected <T extends DebugData> T registerData(T data) {
        allData.add(data);
        return data;
    }

}
