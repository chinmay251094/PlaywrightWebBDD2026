package framework.config;

import framework.exceptions.ConfigurationException;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {

    private static ConfigReader instance;
    private final Properties properties = new Properties();
    private String activeProfile = "default";

    private ConfigReader() {
        loadProperties();
    }

    public static ConfigReader getInstance() {
        if (instance == null) {
            instance = new ConfigReader();
        }
        return instance;
    }

    public String getActiveProfile() {
        return activeProfile;
    }

    private void loadProperties() {
        loadRequiredClasspath("config/config.properties");
        activeProfile = resolveProfileName();
        loadOptionalClasspath("config/config-" + activeProfile + ".properties");
    }

    private void loadRequiredClasspath(String resourcePath) {
        InputStream inputStream = getClass().getClassLoader().getResourceAsStream(resourcePath);
        if (inputStream == null) {
            throw new ConfigurationException("Required config file not found: " + resourcePath);
        }
        try {
            properties.load(inputStream);
        } catch (IOException e) {
            throw new ConfigurationException("Unable to read config file: " + resourcePath, e);
        } finally {
            try {
                inputStream.close();
            } catch (IOException ignored) {
            }
        }
    }

    private void loadOptionalClasspath(String resourcePath) {
        InputStream inputStream = getClass().getClassLoader().getResourceAsStream(resourcePath);
        if (inputStream == null) {
            return;
        }
        try {
            Properties overlay = new Properties();
            overlay.load(inputStream);
            properties.putAll(overlay);
        } catch (IOException e) {
            throw new ConfigurationException("Unable to read optional config file: " + resourcePath, e);
        } finally {
            try {
                inputStream.close();
            } catch (IOException ignored) {
            }
        }
    }

    private String resolveProfileName() {
        String fromJvm = System.getProperty("config.profile");
        if (fromJvm != null && fromJvm.trim().length() > 0) {
            return fromJvm.trim();
        }
        String fromEnv = System.getenv("CONFIG_PROFILE");
        if (fromEnv != null && fromEnv.trim().length() > 0) {
            return fromEnv.trim();
        }
        String fromFile = properties.getProperty("config.profile");
        if (fromFile != null && fromFile.trim().length() > 0) {
            return fromFile.trim();
        }
        return "default";
    }

    public String get(String key) {
        String fromJvm = System.getProperty(key);
        if (fromJvm != null && fromJvm.trim().length() > 0) {
            return fromJvm.trim();
        }
        return properties.getProperty(key);
    }

    public String getRequired(String key) {
        String value = get(key);
        if (value == null || value.trim().length() == 0) {
            throw new ConfigurationException("Missing required configuration key: " + key + " (profile=" + activeProfile + ")");
        }
        return value.trim();
    }

    public String getBaseUrl() {
        return getRequired("base.url");
    }

    public int getInt(String key) {
        return Integer.parseInt(getRequired(key));
    }

    public boolean getBoolean(String key) {
        return Boolean.parseBoolean(getRequired(key));
    }
}
