import java.util.Arrays;
import java.util.List;

public class ShiftRoster {
    public static List<String> resetShiftRoster(String[] roster, String defaultRole) {
        Arrays.fill(roster, defaultRole);
        return Arrays.asList(roster);
    }
}
