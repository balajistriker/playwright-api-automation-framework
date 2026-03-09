package utils;

import org.everit.json.schema.Schema;
import org.everit.json.schema.loader.SchemaLoader;
import org.json.JSONObject;
import org.json.JSONTokener;

import java.io.InputStream;

public class SchemaValidatorUtil {

    public static void validateSchema(String responseBody, String schemaPath) {

        try {

            InputStream schemaStream =
                    SchemaValidatorUtil.class
                            .getClassLoader()
                            .getResourceAsStream(schemaPath);

            JSONObject rawSchema = new JSONObject(
                    new JSONTokener(schemaStream)
            );

            Schema schema = SchemaLoader.load(rawSchema);

            JSONObject responseJson = new JSONObject(responseBody);

            schema.validate(responseJson);

        } catch (Exception e) {
            throw new RuntimeException("Schema validation failed: " + e.getMessage());
        }
    }
}
