package nz.ac.waikato.whackamole;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Looper;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.Random;

/**
 * Holds all of the rules of Whack-a-Mole so that {@link GameActivity} only has to build the screen
 * and forward taps.
 *
 * <p>The class drives two independent things:</p>
 * <ul>
 *     <li>a mole loop built on a {@link Handler}, which pops a mole out of a random hole at a fixed
 *     interval without blocking the UI thread; and</li>
 *     <li>a {@link CountDownTimer} that runs the game for a fixed duration and ends it.</li>
 * </ul>
 */
public class GameLogic {

    /** How long a mole stays out of its hole before it disappears again (milliseconds). */
    private static final long MOLE_DISPLAY_TIME = 900L;

    /** Total length of one game (milliseconds). */
    private static final long GAME_DURATION = 30000L;

    /** Number of seconds a game starts with, used for the initial timer text. */
    private static final int STARTING_TIME_SECONDS = 30;

    private int currentScore;
    private int timeRemaining;
    private int currentMoleIndex;

    private final Handler moleHandler = new Handler(Looper.getMainLooper());
    private Runnable moleRunnable;
    private CountDownTimer gameTimer;

    private final Random random = new Random();
    private final ArrayList<Mole> moles = new ArrayList<>();

    private final TextView scoreText;
    private final TextView timerText;
    private boolean isRunning;
    private final Context context;

    /**
     * @param context   activity that owns the game; used to start the next activity when time is up
     * @param moleViews the nine hole views, in board order (top-left to bottom-right)
     * @param scoreText label that shows the current score
     * @param timerText label that shows the seconds remaining
     */
    public GameLogic(Context context, ArrayList<ImageView> moleViews, TextView scoreText, TextView timerText) {
        this.context = context;
        this.scoreText = scoreText;
        this.timerText = timerText;
        this.currentMoleIndex = -1;

        for (int i = 0; i < moleViews.size(); i++) {
            moles.add(new Mole(i, moleViews.get(i)));
        }
    }

    /**
     * Resets the score and timer and starts both the countdown and the mole loop.
     */
    public void startGame() {
        if (isRunning) {
            return;
        }

        isRunning = true;
        currentScore = 0;
        timeRemaining = STARTING_TIME_SECONDS;
        updateScoreText();
        timerText.setText(context.getString(R.string.timer_format, timeRemaining));

        startTimer();
        startMoleLoop();
    }

    /**
     * Runs the game for {@link #GAME_DURATION} milliseconds, ticking the timer label once a second.
     */
    public void startTimer() {
        gameTimer = new CountDownTimer(GAME_DURATION, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                // Round up so the label reads 30 at the start of the game.
                timeRemaining = (int) ((millisUntilFinished + 999) / 1000);
                timerText.setText(context.getString(R.string.timer_format, timeRemaining));
            }

            @Override
            public void onFinish() {
                timeRemaining = 0;
                timerText.setText(context.getString(R.string.timer_format, timeRemaining));
                endGame();
            }
        };

        gameTimer.start();
    }

    /**
     * Starts the repeating task that hides the old mole and pops a new one out of a random hole.
     */
    public void startMoleLoop() {
        if (moleRunnable == null) {
            moleRunnable = new Runnable() {
                @Override
                public void run() {
                    hideMole();
                    showMole(random.nextInt(moles.size()));
                    moleHandler.postDelayed(this, MOLE_DISPLAY_TIME);
                }
            };
        }

        moleHandler.postDelayed(moleRunnable, MOLE_DISPLAY_TIME);
    }

    /**
     * Stops the mole loop and clears the board. Safe to call more than once.
     */
    public void stopMoleLoop() {
        moleHandler.removeCallbacks(moleRunnable);
        hideMole();
    }

    /**
     * Pops a mole out of the given hole.
     *
     * @param index hole to use (0-8)
     */
    public void showMole(int index) {
        if (!isRunning || index < 0 || index >= moles.size()) {
            return;
        }

        currentMoleIndex = index;
        moles.get(index).setVisible(true);
    }

    /**
     * Puts the mole that is currently out back into its hole, if there is one.
     */
    public void hideMole() {
        if (currentMoleIndex < 0 || currentMoleIndex >= moles.size()) {
            return;
        }

        moles.get(currentMoleIndex).setVisible(false);
        currentMoleIndex = -1;
    }

    /**
     * Registers a successful hit: the score goes up, the mole disappears and the next mole arrives
     * sooner so that a fast player is rewarded.
     *
     * @param index the hole that was tapped
     */
    public void whackMole(int index) {
        if (!isRunning || index != currentMoleIndex) {
            return;
        }

        currentScore++;
        updateScoreText();
        hideMole();

        moleHandler.removeCallbacks(moleRunnable);
        moleHandler.postDelayed(moleRunnable, MOLE_DISPLAY_TIME / 2);
    }

    /**
     * Refreshes the score label from {@link #currentScore}.
     */
    public void updateScoreText() {
        scoreText.setText(context.getString(R.string.score_format, currentScore));
    }

    /**
     * Whether a game is currently in progress.
     */
    public boolean isRunning() {
        return isRunning;
    }

    /**
     * @return the score of the game that has just finished
     */
    public int getCurrentScore() {
        return currentScore;
    }

    /**
     * Stops the ticking and the mole loop and hands the score over to {@link PlayerActivity}.
     */
    private void endGame() {
        isRunning = false;
        stopMoleLoop();

        if (gameTimer != null) {
            gameTimer.cancel();
            gameTimer = null;
        }

        Intent intent = new Intent(context, PlayerActivity.class);
        intent.putExtra(PlayerActivity.EXTRA_SCORE, currentScore);
        context.startActivity(intent);

        if (context instanceof Activity) {
            ((Activity) context).finish();
        }
    }

    /**
     * Releases the timer and handler callbacks, for example when the activity is destroyed.
     */
    public void stopGame() {
        isRunning = false;
        stopMoleLoop();

        if (gameTimer != null) {
            gameTimer.cancel();
            gameTimer = null;
        }
    }
}
