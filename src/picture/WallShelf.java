package picture;
import java.awt.Color;
import java.awt.Graphics2D;
import utils.ScreenConverter;

public class WallShelf implements Drawable {
    private final double x;
    private final double y;
    private final double w;
    private final double h;
    private final Color boardColor =
            new Color(190, 115, 79);
    private final Color supportColor =
            new Color(183, 108, 73);

    public WallShelf(double x, double y,
                     double w, double h) {
        this.x = x;
        this.y = y;
        this.w = w;
        this.h = h;
    }

    @Override
    public void draw(Graphics2D g, ScreenConverter sc) {
        drawSupports(g, sc);
        drawBoard(g, sc);
    }

    private void drawSupports(Graphics2D g,
                              ScreenConverter sc) {
        g.setColor(supportColor);
        double supportWidth = w * 0.076;
        double supportHeight = h * 0.60;
        double supportY = y + h * 0.40;
        for (int i = 0; i < 2; i++) {
            double supportX = x + w * 0.112
                    + i * w * 0.720;
            g.fillRoundRect(
                    sc.x(supportX),
                    sc.y(supportY),
                    sc.d(supportWidth),
                    sc.d(supportHeight),
                    sc.d(w * 0.015),
                    sc.d(w * 0.015)
            );
        }
    }

    private void drawBoard(Graphics2D g,
                           ScreenConverter sc) {
        g.setColor(boardColor);
        g.fillRoundRect(
                sc.x(x),
                sc.y(y),
                sc.d(w),
                sc.d(h * 0.48),
                sc.d(w * 0.045),
                sc.d(w * 0.045)
        );
    }

    public double getX() {
        return x;
    }

    public double getTopY() {
        return y;
    }

    public double getWidth() {
        return w;
    }
}
