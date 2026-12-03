import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.Scanner;

public class P864_FileCopierVerNIO {
    public static void main(String[] args) {
        String src, dst;
        if(args.length != 0) {
            src = args[0];
            dst = args[1];
        }
        else {
            Scanner sc = new Scanner(System.in);
            System.out.print("src: ");
            src = sc.nextLine();
            System.out.print("dst: ");
            dst = sc.nextLine();
        }

        Path srcPath = Paths.get(src);
        Path dstPath = Paths.get(dst);
        // 버퍼 생성
        ByteBuffer buf = ByteBuffer.allocate(1024);

        // try에서 두 개의 채널을 생성
        try(FileChannel ifc = FileChannel.open(srcPath, StandardOpenOption.READ);
        FileChannel ofc = FileChannel.open(dstPath, StandardOpenOption.WRITE, StandardOpenOption.CREATE)) {
            int num;
            while(true) {
                num = ifc.read(buf);
                if(num == -1)
                    break;

                buf.flip(); // 모드 변환!
                ofc.write(buf);
                buf.clear();
            }
        }
        catch (IOException e) {
            e.printStackTrace();
        }

    }
}