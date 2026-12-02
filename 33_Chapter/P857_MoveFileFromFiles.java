import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

public class P857_MoveFileFromFiles {
    public static void main(String[] args) throws IOException {
        Path cur = Paths.get("");

        Path src = Paths.get(cur.toAbsolutePath().toString() + "/dir1");
        Path dst = Paths.get(cur.toAbsolutePath().toString() + "/dir2");

        Files.move(src, dst, StandardCopyOption.REPLACE_EXISTING);
    }
}