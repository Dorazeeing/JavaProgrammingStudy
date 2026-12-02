import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

public class P857_CopyFileFromFiles {
    public static void main(String[] args) throws IOException {
        Path currentDir = Paths.get("");

        Path src = Paths.get(currentDir.toAbsolutePath().toString() + "/src.txt");
        Path dst = Paths.get(currentDir.toAbsolutePath().toString() + "/dst.txt");

        Files.copy(src, dst, StandardCopyOption.REPLACE_EXISTING);
    }
}