package nz.ac.waikato.whackamole;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

/**
 * Screen shown when the countdown reaches zero: it reports the score that was just reached and lets
 * the player pick a name and an avatar before saving that game to the leaderboard.
 */
public class PlayerActivity extends AppCompatActivity {

    /** Intent extra carrying the score of the game that has just finished. */
    public static final String EXTRA_SCORE = "nz.ac.waikato.whackamole.extra.SCORE";

    private TextView tvPlayerScore;
    private EditText etPlayerName;
    private RadioGroup rgAvatar;

    private int finalScore;
    private int selectedAvatar = R.drawable.img_grey_mole;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_player);

        tvPlayerScore = findViewById(R.id.tv_playerscore);
        etPlayerName = findViewById(R.id.et_playername);
        rgAvatar = findViewById(R.id.rg_avatar);

        finalScore = getIntent().getIntExtra(EXTRA_SCORE, 0);
        tvPlayerScore.setText(getString(R.string.player_score_format, finalScore));

        rgAvatar.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(RadioGroup group, int checkedId) {
                selectedAvatar = avatarForButton(checkedId);
            }
        });
    }

    /**
     * Saves the finished game and opens the leaderboard.
     *
     * @param view the "Submit" button declared in {@code activity_player.xml}
     */
    public void onClickSubmit(View view) {
        String playerName = etPlayerName.getText().toString().trim();
        if (playerName.isEmpty()) {
            playerName = getString(R.string.default_player_name);
        }

        Player player = new Player(playerName, ContextCompat.getDrawable(this, selectedAvatar), finalScore);
        Leaderboard.getInstance().updateLeaderboard(player);

        startActivity(new Intent(this, LeaderboardActivity.class));
        finish();
    }

    /**
     * Maps the selected radio button to the matching mole avatar.
     *
     * @param checkedId id of the selected radio button
     * @return drawable resource of the avatar
     */
    private int avatarForButton(int checkedId) {
        if (checkedId == R.id.rb_blue) {
            return R.drawable.img_blue_mole;
        } else if (checkedId == R.id.rb_orange) {
            return R.drawable.img_orange_mole;
        } else if (checkedId == R.id.rb_green) {
            return R.drawable.img_green_mole;
        } else if (checkedId == R.id.rb_purple) {
            return R.drawable.img_purple_mole;
        } else if (checkedId == R.id.rb_pink) {
            return R.drawable.img_pink_mole;
        }
        // Grey is both the first option and the default when nothing has been picked.
        return R.drawable.img_grey_mole;
    }
}
