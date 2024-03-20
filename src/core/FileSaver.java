package core;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class FileSaver {
    public static boolean save(File file, Data data) throws IOException {
        try(FileWriter fw = new FileWriter(file)) {
            fw.write("Account\n");
        }
        return false;
    }

}
