package utils;

import com.fasterxml.jackson.databind.ObjectMapper;
import models.TestResult;

import java.io.File;

public class JsonResultWriter {

    private static final ObjectMapper mapper = new ObjectMapper();

    public static void write(TestResult result) {

        try {
            String fileName =
                    ResultFolderManager.getRunFolder()
                            + "/" + result.testName + ".json";

            mapper.writerWithDefaultPrettyPrinter()
                    .writeValue(new File(fileName), result);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
