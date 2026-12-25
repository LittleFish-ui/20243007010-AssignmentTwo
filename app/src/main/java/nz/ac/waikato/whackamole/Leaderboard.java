package nz.ac.waikato.whackamole;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/**
 * In-memory leaderboard holding the five best scores of the current app session.
 *
 * <p>Only one leaderboard exists, so the class is a singleton: {@code PlayerActivity} writes to it
 * and {@code LeaderboardActivity} reads from it. Scores are always kept in descending order, which
 * means the first entry is the best score and the last entry is the score a new player has to beat
 * to make the board.</p>
 */
public class Leaderboard {

    /** Maximum number of scores kept on the leaderboard. */
    private static final int MAX_LEADERBOARD_SIZE = 5;

    /** The single shared instance of this class. */
    private static Leaderboard leaderboardInstance;

    private final ArrayList<Player> playerList;

    private Leaderboard() {
        playerList = new ArrayList<>();
    }

    /**
     * @return the one and only leaderboard instance, creating it on first use
     */
    public static Leaderboard getInstance() {
        if (leaderboardInstance == null) {
            leaderboardInstance = new Leaderboard();
        }
        return leaderboardInstance;
    }

    /**
     * Adds a finished game to the leaderboard and trims the list back to the top five.
     *
     * <p>A score that cannot beat the current fifth place is ignored, so the board always shows the
     * best five scores rather than the five most recent ones.</p>
     *
     * @param newPlayer the player to consider
     */
    public void updateLeaderboard(Player newPlayer) {
        if (isFull() && newPlayer.getPlayerScore() <= playerList.get(playerList.size() - 1).getPlayerScore()) {
            return;
        }

        playerList.add(newPlayer);
        Collections.sort(playerList, new Comparator<Player>() {
            @Override
            public int compare(Player first, Player second) {
                // Highest score first.
                return Integer.compare(second.getPlayerScore(), first.getPlayerScore());
            }
        });

        while (playerList.size() > MAX_LEADERBOARD_SIZE) {
            playerList.remove(playerList.size() - 1);
        }
    }

    /**
     * @return the current top scores, best first (the returned list is the live leaderboard)
     */
    public ArrayList<Player> getLeaderboard() {
        return playerList;
    }

    private boolean isFull() {
        return playerList.size() >= MAX_LEADERBOARD_SIZE;
    }
}
