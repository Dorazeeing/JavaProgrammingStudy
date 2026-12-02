import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;

public class P852_SimpleBinWriteRead {
    public static void main(String[] args) throws IOException {
        Path currentDir = Paths.get("");
        Path target = Paths.get(currentDir.toAbsolutePath().toString() + "/simple.bin");

        // 파일 생성. 파일이 존재하면 예외 발생
        target = Files.createFile(target);

        byte[] bytes = {0x13, 0x14, 0x15};

        for(byte b : bytes)
            System.out.print(b + "\t");
        System.out.println();

        // 파일에 데이터 쓰기
        Files.write(target, bytes, StandardOpenOption.APPEND);

        // 파일로부터 데이터 읽기
        byte buf2[] = Files.readAllBytes(target);

        // 읽어들인 데이터 출력
        for(byte b : buf2)
            System.out.print(b + "\t");
        System.out.println();
    }
}