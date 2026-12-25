package nz.ac.waikato.whackamole;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

/**
 * Shows the five best scores of the session, each with the player's avatar, name and score.
 */
public class LeaderboardActivity extends AppCompatActivity {

    /** Number of rows declared in {@code activity_leaderboard.xml}. */
    private static final int ROW_COUNT = 5;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_leaderboard);

        ArrayList<View> rows = new ArrayList<>();
        rows.add(findViewById(R.id.ll_leaderboard_row1));
        rows.add(findViewById(R.id.ll_leaderboard_row2));
        rows.add(findViewById(R.id.ll_leaderboard_row3));
        rows.add(findViewById(R.id.ll_leaderboard_row4));
        rows.add(findViewById(R.id.ll_leaderboard_row5));

        ArrayList<ImageView> avatars = new ArrayList<>();
        avatars.add(findViewById(R.id.iv_leaderboard_avatar1));
        avatars.add(findViewById(R.id.iv_leaderboard_avatar2));
        avatars.add(findViewById(R.id.iv_leaderboard_avatar3));
        avatars.add(findViewById(R.id.iv_leaderboard_avatar4));
        avatars.add(findViewById(R.id.iv_leaderboard_avatar5));

        ArrayList<TextView> names = new ArrayList<>();
        names.add(findViewById(R.id.tv_leaderboard_name1));
        names.add(findViewById(R.id.tv_leaderboard_name2));
        names.add(findViewById(R.id.tv_leaderboard_name3));
        names.add(findViewById(R.id.tv_leaderboard_name4));
        names.add(findViewById(R.id.tv_leaderboard_name5));

        ArrayList<TextView> scores = new ArrayList<>();
        scores.add(findViewById(R.id.tv_leaderboard_score1));
        scores.add(findViewById(R.id.tv_leaderboard_score2));
        scores.add(findViewById(R.id.tv_leaderboard_score3));
        scores.add(findViewById(R.id.tv_leaderboard_score4));
        scores.add(findViewById(R.id.tv_leaderboard_score5));

        ArrayList<Player> topPlayers = Leaderboard.getInstance().getLeaderboard();

        for (int row = 0; row < ROW_COUNT; row++) {
            if (row < topPlayers.size()) {
                Player player = topPlayers.get(row);
                rows.get(row).setVisibility(View.VISIBLE);
                avatars.get(row).setImageDrawable(player.getPlayerAvatar());
                names.get(row).setText(getString(R.string.leaderboard_score_format, player.getPlayerName()));
                scores.get(row).setText(String.valueOf(player.getPlayerScore()));
            } else {
                // Hide the unused rows rather than leaving empty placeholders on screen.
                rows.get(row).setVisibility(View.GONE);
            }
        }
    }
}
