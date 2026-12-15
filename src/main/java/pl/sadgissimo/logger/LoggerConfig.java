package pl.sadgissimo.logger;

import net.neoforged.fml.loading.FMLPaths;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

final class LoggerConfig {
    private static final Path FILE = FMLPaths.CONFIGDIR.get().resolve("sadgissimo_logger.properties");
    private static final Properties VALUES = new Properties();

    private LoggerConfig() {}

    static synchronized void load() {
        try {
            Files.createDirectories(FILE.getParent());
            if (!Files.exists(FILE)) {
                VALUES.setProperty("endpoint", "http://83.168.105.56:8765/minecraft/events");
                VALUES.setProperty("api_key", "CHANGE_ME_TO_A_LONG_RANDOM_SECRET");
                try (OutputStream out = Files.newOutputStream(FILE)) {
                    VALUES.store(out, "Sadgissimo Logger - keep api_key private");
                }
            }
            try (InputStream in = Files.newInputStream(FILE)) {
                VALUES.load(in);
            }
        } catch (IOException exception) {
            System.err.println("[Sadgissimo Logger] Could not load config: " + exception.getMessage());
        }
    }

    static String endpoint() { return VALUES.getProperty("endpoint", "").trim(); }
    static String apiKey() { return VALUES.getProperty("api_key", "").trim(); }
}
