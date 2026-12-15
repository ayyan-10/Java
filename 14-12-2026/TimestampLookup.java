import java.util.Arrays;

public class TimestampLookup {
    public static int findOrInsertionSlot(long[] timestamps, int fromIndex,
                                          int toIndex, long targetKey) {
        int result = Arrays.binarySearch(timestamps, fromIndex, toIndex, targetKey);
        return result >= 0 ? result : -result - 1;
    }
}
