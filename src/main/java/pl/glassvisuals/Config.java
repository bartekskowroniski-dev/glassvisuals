package pl.glassvisuals;

import net.fabricmc.loader.api.FabricLoader;
import java.io.*;
import java.nio.file.*;
import java.util.Properties;

public final class Config {
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("glassvisuals.properties");
    private static final Properties P = new Properties();
    public static void load() {
        if (Files.exists(FILE)) try (InputStream in = Files.newInputStream(FILE)) { P.load(in); }
        catch (IOException e) { System.err.println("[Glass Visuals] " + e); }
    }
    public static void save() {
        try { Files.createDirectories(FILE.getParent());
            try (OutputStream out = Files.newOutputStream(FILE)) { P.store(out, "Glass Visuals settings"); }
        } catch (IOException e) { System.err.println("[Glass Visuals] " + e); }
    }
    public static boolean bool(String key, boolean def) { return Boolean.parseBoolean(P.getProperty(key, ""+def)); }
    public static int num(String key, int def, int min, int max) {
        try { return Math.max(min, Math.min(max, Integer.parseInt(P.getProperty(key, ""+def)))); }
        catch (NumberFormatException e) { return def; }
    }
    public static void set(String key, Object val) { P.setProperty(key, String.valueOf(val)); save(); }
    /** Sets a value without writing the file; call save() afterwards. */
    public static void put(String key, Object val) { P.setProperty(key, String.valueOf(val)); }
    public static void reset() { P.clear(); save(); }
    public static int accent() {
        return switch(num("theme",0,0,4)) {
            case 1 -> 0xFFFA83B8; case 2 -> 0xFF51B8FF; case 3 -> 0xFF63E4B2;
            case 4 -> 0xFFB7BDD1; default -> 0xFFAE77FF;
        };
    }
    public static int bg() {
        return switch(num("theme",0,0,4)) {
            case 1 -> 0xFF38202E; case 2 -> 0xFF142B42; case 3 -> 0xFF17362E;
            case 4 -> 0xFF191A22; default -> 0xFF241733;
        };
    }
}
