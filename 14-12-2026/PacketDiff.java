import java.util.Arrays;

public class PacketDiff {
    // If one frame is a prefix of the other, returns the shorter frame's length.
    public static int firstDiffIndex(byte[] primary, byte[] replica) {
        return Arrays.mismatch(primary, replica);
    }
}
