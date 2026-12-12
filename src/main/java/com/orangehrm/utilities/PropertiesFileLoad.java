package com.orangehrm.utilities;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class PropertiesFileLoad {

	public static String getProperty(String property) throws IOException {
		Properties properties = loadProperties();
		String value = System.getProperty(property);
		if (value == null || value.isBlank()) {
			value = properties.getProperty(property);
		}
		if (value == null || value.isBlank()) {
			throw new IOException("Missing configuration value: " + property);
		}
		return value.trim();
	}

	public static String getEnvironmentUrl() throws IOException {
		String urlOverride = System.getProperty("url");
		if (urlOverride != null && !urlOverride.isBlank()) {
			return urlOverride.trim();
		}

		Properties properties = loadProperties();
		String environment = getEnvironment();
		String urlKey = environment + ".url";
		for (String configuredKey : properties.stringPropertyNames()) {
			if (configuredKey.equalsIgnoreCase(urlKey)) {
				String url = properties.getProperty(configuredKey);
				if (url != null && !url.isBlank()) {
					return url.trim();
				}
				break;
			}
		}
		throw new IOException("Missing URL configuration for environment: " + environment);
	}

	public static String getEnvironment() {
		String environment = System.getProperty("environment");
		return environment == null || environment.isBlank() ? "QA" : environment.trim();
	}

	private static Properties loadProperties() throws IOException {
		Properties properties = new Properties();
		try (InputStream input = PropertiesFileLoad.class.getClassLoader().getResourceAsStream("config.properties")) {
			if (input == null) {
				throw new IOException("Could not find config.properties on the test classpath");
			}
			properties.load(input);
		}
		return properties;
	}
}
