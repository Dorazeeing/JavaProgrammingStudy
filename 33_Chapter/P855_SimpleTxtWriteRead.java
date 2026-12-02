import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.List;

public class P855_SimpleTxtWriteRead {
    public static void main(String[] args) throws IOException {
        Path currentDir = Paths.get("");
        Path target = Paths.get(currentDir.toAbsolutePath().toString() + "/simple.txt");

        String str1 = "Hello, world!!";
        String str2 = "This is a simple text.";
        List<String> stringList = Arrays.asList(str1, str2);

        target = Files.write(target, stringList);
        List<String> stringList2 = Files.readAllLines(target);

        for(String str : stringList2)
            System.out.println(str);
    }
}