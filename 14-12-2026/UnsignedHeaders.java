import java.util.Arrays;

public class UnsignedHeaders {
    public static int compareUnsignedHeaders(byte[] left, byte[] right) {
        return Arrays.compareUnsigned(left, right);
    }
}
