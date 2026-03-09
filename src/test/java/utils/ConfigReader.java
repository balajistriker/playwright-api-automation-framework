package utils;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Properties;
//Purpose: Read environment configs
public class ConfigReader {

    private static Properties properties = new Properties();

   static{
       try{
            String source= System.getProperty("configSource","file");
            if(source.equalsIgnoreCase("db")){
                properties.putAll(DBConfigReader.loadConfig());
            }else{
           String env = System.getProperty("env","qa");
           String fileName="config/"+ env +".properties";
           InputStream input=ConfigReader.class.getClassLoader().getResourceAsStream(fileName);
          if(input==null){
              throw new RuntimeException("Config file not found: " + fileName);
          }
          properties.load(input);
            }
       } catch (IOException e) {
           throw new RuntimeException("Failed to load config", e);
       }
   }
    public static String get(String key) {
        return properties.getProperty(key);
    }
}
