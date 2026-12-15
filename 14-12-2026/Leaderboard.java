import java.util.Arrays;

public class Leaderboard {
    public static void rankPlayers(String[] players, int[] scores) {
        if (players.length != scores.length) {
            throw new IllegalArgumentException("Players and scores must have equal lengths");
        }
        Integer[] order = new Integer[players.length];
        Arrays.setAll(order, i -> i);
        Arrays.sort(order, (a, b) -> {
            int byScore = Integer.compare(scores[b], scores[a]);
            return byScore != 0 ? byScore : players[a].compareToIgnoreCase(players[b]);
        });
        String[] sorted = new String[players.length];
        Arrays.setAll(sorted, i -> players[order[i]]);
        System.arraycopy(sorted, 0, players, 0, players.length);
    }
}
