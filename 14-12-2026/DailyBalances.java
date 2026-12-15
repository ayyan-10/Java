import java.util.Arrays;

public class DailyBalances {
    public static double[] computeDailyBalances(double initialCapital, double[] factors) {
        if (!Double.isFinite(initialCapital)
                || !Arrays.stream(factors).allMatch(Double::isFinite)) {
            throw new IllegalArgumentException("Capital and factors must be finite");
        }
        double[] balances = Arrays.copyOf(factors, factors.length);
        Arrays.parallelPrefix(balances, (a, b) -> a * b);
        Arrays.setAll(balances, i -> initialCapital * balances[i]);
        if (!Arrays.stream(balances).allMatch(Double::isFinite)) {
            throw new IllegalArgumentException("Computed balance is not finite");
        }
        return balances;
    }
}
