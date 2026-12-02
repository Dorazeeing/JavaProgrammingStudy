import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class P851_MakeFileAndDir {
    public static void main(String[] args) throws IOException {
        Path currentDir = Paths.get("");
        String pwd = currentDir.toAbsolutePath().toString();

        Path fp = Paths.get(pwd + "/empty.txt");
        fp = Files.createFile(fp);

        Path dp1 = Paths.get(pwd + "/empty1");
        dp1 = Files.createDirectory(dp1);

        Path dp2 = Paths.get(pwd + "/empty2/empty3");
        dp2 = Files.createDirectories(dp2);

        System.out.println("File: " + fp);
        System.out.println("Dir1: " + dp1);
        System.out.println("Dir2: " + dp2);
    }
}