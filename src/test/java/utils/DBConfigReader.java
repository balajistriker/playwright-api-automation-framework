package utils;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.HashMap;
import java.util.Map;

public class DBConfigReader {
    public static Map<String,String>  loadConfig(){
        Map<String,String> config = new HashMap<>();
        String query="select key,value from tes_config";
        try{
            Connection con =DBConnectionManager.getConnection();
                         PreparedStatement ps= con.prepareStatement(query);
            ResultSet rs = ps.executeQuery(query);
            while(rs.next()){
                config.put(rs.getString("key"),rs.getString("value"));
            }
        } catch (Exception e) {
        throw new RuntimeException("Failed to load config from DB", e);
         }
      return config;
    }
}
