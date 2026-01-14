package config;

	import java.io.InputStream;
	import java.util.Map;

   import io.cucumber.core.internal.com.fasterxml.jackson.databind.ObjectMapper;

	public class ConfigReader {

	    public static RootConfig config;

	    static {
	        try {
	            ObjectMapper mapper = new ObjectMapper();
	            InputStream stream = ConfigReader.class.getClassLoader().getResourceAsStream("environmentConfig.json");

	            config = mapper.readValue(stream, RootConfig.class);

	        } catch (Exception e) {
	            System.out.println("Failed to read the json");
	            e.printStackTrace();
	        }
	    }

	    public static EnvironmentConfig getActiveEnvironment() {

	        // Read environment from command line (-Denv=qa)
	        String runtime = System.getProperty("env");

	        // Ternary operator:
	        // variable = condition ? trueValue : falseValue
	        String selectEnv = (runtime != null) ? runtime : config.getDefaultEnv();

	        System.out.println("Selected environment is : " + selectEnv);

	        Map<String, EnvironmentConfig> envs = config.getEnvironment();
	        return envs.get(selectEnv);
	    }
	}

