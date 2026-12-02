import java.io.DataOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class P859_DataFilterOutputStreamNewVer {
    public static void main(String[] args) {
        Path fp = Paths.get("data.dat");

        try(DataOutputStream out = new DataOutputStream(Files.newOutputStream(fp))) {
            out.writeInt(340);
            out.writeDouble(3.14);
        }
        catch (IOException e) {
            e.printStackTrace();
        }
    }
}