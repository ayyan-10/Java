import java.util.Arrays;

public class LogWindow {
    public static double[] extractWindow(double[] samples, int start, int end) {
        if (start < 0 || start > end) {
            throw new IllegalArgumentException("Require 0 <= start <= end");
        }
        return Arrays.copyOfRange(samples, start, end);
    }
}
