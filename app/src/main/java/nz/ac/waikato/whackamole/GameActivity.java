package nz.ac.waikato.whackamole;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

/**
 * The game screen: the Whack-a-Mole logo, the timer and score labels and the 3x3 grid of mole holes.
 *
 * <p>The activity only builds the screen and reports taps; all rules live in {@link GameLogic}.</p>
 */
public class GameActivity extends AppCompatActivity {

    private GameLogic gameLogic;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game);

        ArrayList<ImageView> moleViews = new ArrayList<>();
        moleViews.add(findViewById(R.id.iv_without_mole_01));
        moleViews.add(findViewById(R.id.iv_without_mole_02));
        moleViews.add(findViewById(R.id.iv_without_mole_03));
        moleViews.add(findViewById(R.id.iv_without_mole_04));
        moleViews.add(findViewById(R.id.iv_without_mole_05));
        moleViews.add(findViewById(R.id.iv_without_mole_06));
        moleViews.add(findViewById(R.id.iv_without_mole_07));
        moleViews.add(findViewById(R.id.iv_without_mole_08));
        moleViews.add(findViewById(R.id.iv_without_mole_09));

        TextView scoreText = findViewById(R.id.tv_score_text);
        TextView timerText = findViewById(R.id.tv_timer_text);

        gameLogic = new GameLogic(this, moleViews, scoreText, timerText);

        // Each hole reports its own position, which is how the model knows whether a tap was a hit.
        for (int i = 0; i < moleViews.size(); i++) {
            final int holeIndex = i;
            moleViews.get(i).setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    gameLogic.whackMole(holeIndex);
                }
            });
        }

        gameLogic.startGame();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        // Never leave the handler or the countdown running once the screen is gone.
        if (gameLogic != null) {
            gameLogic.stopGame();
        }
    }
}
