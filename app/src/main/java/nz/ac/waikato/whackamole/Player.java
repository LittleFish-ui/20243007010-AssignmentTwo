package nz.ac.waikato.whackamole;

import android.graphics.drawable.Drawable;

/**
 * Immutable record of one finished game: who played, which avatar they chose and what they scored.
 *
 * <p>Players are created by {@code PlayerActivity} when the user submits a score and are then kept
 * by {@link Leaderboard} until they are pushed out of the top five.</p>
 */
public class Player {

    private final String playerName;
    private final Drawable playerAvatar;
    private final int playerScore;

    /**
     * @param playerName   the name typed in by the player
     * @param playerAvatar the mole avatar chosen in {@code PlayerActivity}
     * @param playerScore  the score reached in the finished game
     */
    public Player(String playerName, Drawable playerAvatar, int playerScore) {
        this.playerName = playerName;
        this.playerAvatar = playerAvatar;
        this.playerScore = playerScore;
    }

    public String getPlayerName() {
        return playerName;
    }

    public Drawable getPlayerAvatar() {
        return playerAvatar;
    }

    public int getPlayerScore() {
        return playerScore;
    }
}
