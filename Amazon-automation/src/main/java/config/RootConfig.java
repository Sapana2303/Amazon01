package config;

import java.util.Map;

public class RootConfig {

	    // Stores default environment name (qa, dev, prod)
	    private String defaultEnv;

	    // Stores all environment configurations
	    private Map<String, EnvironmentConfig> environment;

	    // Returns default environment
	    public String getDefaultEnv() {
	        return defaultEnv;
	    }

	    // Returns environment configuration map
	    public Map<String, EnvironmentConfig> getEnvironment() {
	        return environment;
	    }
	}




