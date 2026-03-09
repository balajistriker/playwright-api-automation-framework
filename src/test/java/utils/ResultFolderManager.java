package utils;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ResultFolderManager {

    private static final String RUN_FOLDER;

    static {
        String timestamp =
                new SimpleDateFormat("yyyy-MM-dd-HH-mm-ss")
                        .format(new Date());

        RUN_FOLDER = "ai-results/run-" + timestamp;
        new File(RUN_FOLDER).mkdirs();
    }

    public static String getRunFolder() {
        return RUN_FOLDER;
    }
}
