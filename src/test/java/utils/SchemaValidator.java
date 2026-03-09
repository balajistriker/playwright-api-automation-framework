package utils;

import com.networknt.schema.*;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.InputStream;
//Purpose: Contract validation
public class SchemaValidator {

    public static void validate(byte[] responseBody, String schemaPath) {
        try {
            ObjectMapper mapper = new ObjectMapper();

            InputStream schemaStream =
                    SchemaValidator.class.getClassLoader().getResourceAsStream(schemaPath);

            JsonSchema schema =
                    JsonSchemaFactory.getInstance(SpecVersion.VersionFlag.V7)
                            .getSchema(schemaStream);

            schema.validate(mapper.readTree(responseBody));
        } catch (Exception e) {
            throw new AssertionError("Schema validation failed", e);
        }
    }
}
