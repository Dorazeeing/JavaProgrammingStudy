import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class P862_StringReaderNewVer {
    public static void main(String[] args) {
        Path fp  = Paths.get("string.txt");

        try(BufferedReader in = Files.newBufferedReader(fp)) {
            String str;
            while(true) {
                str = in.readLine();
                if(str == null)
                    break;
                System.out.println(str);
            }
        }
        catch(IOException e) {
            e.printStackTrace();
        }
    }
}