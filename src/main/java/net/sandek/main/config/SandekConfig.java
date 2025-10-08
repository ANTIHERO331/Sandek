package net.sandek.main.config;

import net.fabricmc.loader.api.FabricLoader;
import net.sandek.main.Sandek;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

public class SandekConfig {
    private static final Logger LOGGER = LoggerFactory.getLogger(SandekConfig.class);
    private static final String CONFIG_NAME = "server.properties";
    public static final boolean STRICT_MODE;

    public static boolean asBooleanOrDefault(String input, boolean fallback) {
        return switch (input) {
            case "true" -> true;
            case "false" -> false;
            default -> fallback;
        };
    }

    public static void load() {}

    static {
        File configDir = FabricLoader.getInstance().getConfigDir().resolve(Sandek.ID).toFile();

        if (!configDir.exists()) {
            if (!configDir.mkdir()) {
                LOGGER.warn("Could not create configuration directory: {}", configDir.getAbsolutePath());
            }
        }

        File configFile = new File(configDir, CONFIG_NAME);
        Properties config = new Properties();

        if (configFile.exists()) {
            try (FileInputStream stream = new FileInputStream(configFile)) {
                config.load(stream);
            } catch (IOException e) {
                LOGGER.warn("Could not read property file '{}'", configFile.getAbsolutePath(), e);
            }
        }

        STRICT_MODE = asBooleanOrDefault((String) config.computeIfAbsent("strict", e -> "false"), false);

        try (FileOutputStream stream = new FileOutputStream(configFile)) {
            config.store(stream, "Sandek server properties file");
            LOGGER.info("Config File saved to {}", configDir);
        } catch (IOException e) {
            LOGGER.warn("Could not store property file '{}'", configFile.getAbsolutePath(), e);
        }
    }
}
