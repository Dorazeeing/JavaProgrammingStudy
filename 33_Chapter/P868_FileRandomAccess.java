import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;

public class P868_FileRandomAccess {
    public static void main(String[] args) {
        Path fp = Paths.get("data.dat");

        // 버퍼 생성
        ByteBuffer buf = ByteBuffer.allocate(1024);

        // 버퍼에 데이터 저장
        buf.putInt(102);
        buf.putInt(204);
        buf.putDouble(0.94);
        buf.putDouble(0.75);

        try(FileChannel fc = FileChannel.open(fp,
            StandardOpenOption.CREATE,
            StandardOpenOption.READ,
            StandardOpenOption.WRITE)) {
            // 파일에 쓰기
            buf.flip();
            fc.write(buf);

            // 파일로부터 읽기
            ByteBuffer rb = ByteBuffer.allocate(1024); // 버퍼 생성
            fc.position(0); /// 채널의 포지션을 맨 앞으로
            fc.read(rb);

            // 이하 버퍼로부터 데이터 읽기
            rb.flip();
            System.out.println(rb.getInt());
            rb.position(Integer.BYTES * 2); // 버퍼의 포지션 이동

            System.out.println(rb.getDouble());
            System.out.println(rb.getDouble());

            rb.position(Integer.BYTES); // 버퍼의 포지션 이동
            System.out.println(rb.getInt());
        }
        catch(IOException e) {
            e.printStackTrace();
        }
    }
}