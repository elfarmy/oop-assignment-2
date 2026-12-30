/**
 * The engine of a vehicle. Every vehicle creates its own engine,
 * so the engine is part of the vehicle (composition).
 */
public class Engine {
    private boolean running;

    /** Starts the engine. Returns false if it was already running. */
    boolean start() {
        if (running) {
            return false;
        }
        running = true;
        return true;
    }

    /** Stops the engine. Returns false if it was already stopped. */
    boolean stop() {
        if (!running) {
            return false;
        }
        running = false;
        return true;
    }

    public boolean isRunning() {
        return running;
    }
}
