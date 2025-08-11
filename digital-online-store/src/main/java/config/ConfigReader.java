package config;

import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {
    private static Properties properties = new Properties();
    static
    {
        try{
            String env = System.getProperty("env", "qa");
            String filename = "config." +env + ".properties";
            InputStream input = ConfigReader.class.getClassLoader().getResourceAsStream(filename);
            if(input == null)
            {
                input = ConfigReader.class.getClassLoader().getResourceAsStream("config.properties");
            }
            properties.load(input);
        }
        catch(Exception e)
        {
            throw new RuntimeException("Failed to load config properties",e);
        }

    }

    public  static String get(String key)
    {
        return properties.getProperty(key);
    }
}
