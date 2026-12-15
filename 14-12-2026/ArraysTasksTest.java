import java.util.Arrays;
import java.util.List;

public class ArraysTasksTest {
    public static void main(String[] args) {
        check(Arrays.equals(LogWindow.extractWindow(new double[] {2, 3}, 1, 4),
                new double[] {3, 0, 0}));
        expect(IllegalArgumentException.class,
                () -> LogWindow.extractWindow(new double[] {1}, -1, 1));

        String[] players = {"zoe", "Bob", "alice"};
        int[] scores = {4, 8, 8};
        Leaderboard.rankPlayers(players, scores);
        check(Arrays.equals(players, new String[] {"alice", "Bob", "zoe"}));
        check(Arrays.equals(scores, new int[] {4, 8, 8}));

        check(PacketDiff.firstDiffIndex(new byte[] {1, 2}, new byte[] {1, 3}) == 1);
        check(PacketDiff.firstDiffIndex(new byte[] {1}, new byte[] {1, 2}) == 1);
        check(PacketDiff.firstDiffIndex(new byte[] {1}, new byte[] {1}) == -1);

        double[] balances = DailyBalances.computeDailyBalances(100, new double[] {1.1, 0.5});
        check(Math.abs(balances[0] - 110) < 1e-9
                && Math.abs(balances[1] - 55) < 1e-9);

        String[] ids = new String[10_000];
        WorkerIds.initWorkerIds(ids, "worker-");
        check(ids[0].equals("worker-000") && ids[9999].equals("worker-9999"));

        Object[][] sheetA = {{"A", new Object[] {1, 2.5}}};
        Object[][] sheetB = {{"A", new Object[] {1, 2.5}}};
        check(sheetA != sheetB && SheetIntegrity.areSheetsEqual(sheetA, sheetB));
        check(SheetIntegrity.sheetDigest(sheetA) == SheetIntegrity.sheetDigest(sheetB));

        check(UnsignedHeaders.compareUnsignedHeaders(new byte[] {(byte) 200},
                new byte[] {(byte) 50}) > 0);
        check(UnsignedHeaders.compareUnsignedHeaders(new byte[] {(byte) 200},
                new byte[] {(byte) 127}) > 0);

        EventQueue.Event first = new EventQueue.Event("first");
        EventQueue.Event[] expanded = EventQueue.growQueue(new EventQueue.Event[] {first}, 2);
        check(expanded[0] == first && expanded[1] == null);
        expect(IllegalArgumentException.class,
                () -> EventQueue.growQueue(expanded, 1));

        check(TimestampLookup.findOrInsertionSlot(new long[] {1, 3, 5, 7}, 1, 3, 4) == 2);

        String[] roster = {"A", "B"};
        List<String> view = ShiftRoster.resetShiftRoster(roster, "OPEN");
        view.set(0, "LEAD");
        check(roster[0].equals("LEAD") && roster[1].equals("OPEN"));
        expect(UnsupportedOperationException.class, () -> view.add("EXTRA"));

        System.out.println("All array task assertions passed.");
    }

    private static void check(boolean condition) {
        if (!condition) throw new AssertionError("Assertion failed");
    }

    private static void expect(Class<? extends Throwable> type, Runnable action) {
        try {
            action.run();
        } catch (Throwable error) {
            if (type.isInstance(error)) return;
            throw error;
        }
        throw new AssertionError("Expected " + type.getSimpleName());
    }
}
