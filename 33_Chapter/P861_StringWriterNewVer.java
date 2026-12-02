import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class P861_StringWriterNewVer {
    public static void main(String[] args) {
        String str1 = "공부에 있어서 돈이 꼭 필요한 것은 아니다.";
        String str2 = "Life is long if you know how to use it.";
        Path fp = Paths.get("string.txt");

        try(BufferedWriter out = Files.newBufferedWriter(fp)) {
            out.write(str1);
            out.newLine();
            out.write(str2);
        }
        catch(IOException e) {
            e.printStackTrace();
        }
    }
}