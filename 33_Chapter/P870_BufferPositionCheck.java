import java.nio.ByteBuffer;

public class P870_BufferPositionCheck {
    public static void main(String[] args) {
        ByteBuffer bb = ByteBuffer.allocate(1024);
        System.out.println("Positoin: " + bb.position());
        bb.putInt(20);
        System.out.println("Positoin: " + bb.position());
        bb.putDouble(0.94);
        System.out.println("Positoin: " + bb.position());
        bb.flip();
        System.out.println("Positoin: " + bb.position());
        int n = bb.getInt();
        System.out.println("Positoin: " + bb.position());
        double d = bb.getDouble();
        System.out.println("Positoin: " + bb.position());
    }
}