import java.util.Arrays;

public class WorkerIds {
    public static void initWorkerIds(String[] workerIds, String prefix) {
        if (workerIds.length >= 10_000) {
            Arrays.parallelSetAll(workerIds, i -> prefix + String.format("%03d", i));
        } else {
            Arrays.setAll(workerIds, i -> prefix + String.format("%03d", i));
        }
    }
}
