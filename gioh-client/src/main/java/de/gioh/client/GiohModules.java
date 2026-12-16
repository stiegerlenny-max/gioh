package de.gioh.client;
import java.util.List;
/** Registry of implemented client-side quality-of-life features. */
public final class GiohModules {
    private GiohModules() {}
    public static final Module HUD = new Module("HUD", "Master switch for the GIOH overlay", true);
    public static final Module FPS = new Module("FPS Counter", "Displays the current frame rate", true);
    public static final Module COORDS = new Module("Coordinates", "Displays your current XYZ position", true);
    public static final Module PING = new Module("Ping", "Displays connection latency", true);
    public static final Module KEYSTROKES = new Module("Keystrokes", "Shows WASD key activity", true);
    public static final Module ARMOR = new Module("Armor Status", "Displays current armor points", true);
    public static final Module SPRINT = new Module("Sprint Status", "Shows whether sprinting is active", true);
    public static List<Module> all() { return List.of(HUD, FPS, COORDS, PING, KEYSTROKES, ARMOR, SPRINT); }
    public static final class Module {
        public final String name, description; public boolean enabled;
        private Module(String name, String description, boolean enabled) { this.name=name; this.description=description; this.enabled=enabled; }
    }
}
