package nz.ac.waikato.whackamole;

import android.widget.ImageView;

/**
 * Represents one mole hole on the 3x3 game board.
 *
 * <p>A {@code Mole} owns the {@link ImageView} that draws its hole and knows whether a mole is
 * currently poking out of it. Hiding and showing the mole is done by swapping the drawable of that
 * view, so the game board never has to be rebuilt.</p>
 */
public class Mole {

    private final int index;
    private final ImageView imageView;
    private boolean isVisible;

    /**
     * @param index     position of this hole on the board (0-8)
     * @param imageView the view that draws this hole
     */
    public Mole(int index, ImageView imageView) {
        this.index = index;
        this.imageView = imageView;
        this.isVisible = false;
    }

    public int getIndex() {
        return index;
    }

    public ImageView getImageView() {
        return imageView;
    }

    public boolean isVisible() {
        return isVisible;
    }

    /**
     * Puts a mole into, or takes it out of, this hole and updates the matching drawable.
     *
     * @param visible {@code true} to show the mole, {@code false} to show an empty hole
     */
    public void setVisible(boolean visible) {
        this.isVisible = visible;
        imageView.setImageResource(visible ? R.drawable.img_with_mole : R.drawable.img_without_mole);
    }
}
