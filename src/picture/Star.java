package picture;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.geom.GeneralPath;
import utils.ScreenConverter;
import java.awt.AlphaComposite;

public class Star implements Drawable, Updatable {
    private final double x;
    private final double y;
    private final double radius;
    private final boolean large;
    private final Color color = new Color(254, 234, 178);
    private double phase = Math.random() * 2 * Math.PI;
    private final double twinkleSpeed =
            0.8 + Math.random() * 1.2;
    private float alpha = 1.0f;

    public Star(double x, double y,
                double radius, boolean large) {
        this.x = x;
        this.y = y;
        this.radius = radius;
        this.large = large;
    }

    @Override
    public void draw(Graphics2D g, ScreenConverter sc) {
        Graphics2D g2d = (Graphics2D) g.create();
        g2d.setComposite(AlphaComposite.getInstance(
                AlphaComposite.SRC_OVER,
                alpha
        ));
        drawStar(g2d, sc);
        g2d.dispose();
    }

    private void drawStar(Graphics2D g, ScreenConverter sc) {
        g.setColor(color);
        if (large) {
            drawLargeStar(g, sc);
        } else {
            drawSmallStar(g, sc);
        }
    }

    private void drawSmallStar(Graphics2D g,
                               ScreenConverter sc) {
        int diameter = Math.max(1, sc.d(radius * 2));
        g.fillOval(
                sc.x(x) - diameter / 2,
                sc.y(y) - diameter / 2,
                diameter,
                diameter
        );
    }

    private void drawLargeStar(Graphics2D g,
                               ScreenConverter sc) {
        double inner = radius * 0.20;
        GeneralPath star = new GeneralPath();
        star.moveTo(
                sc.x(x),
                sc.y(y - radius)
        );
        star.quadTo(
                sc.x(x + inner),
                sc.y(y - inner),
                sc.x(x + radius),
                sc.y(y)
        );
        star.quadTo(
                sc.x(x + inner),
                sc.y(y + inner),
                sc.x(x),
                sc.y(y + radius)
        );
        star.quadTo(
                sc.x(x - inner),
                sc.y(y + inner),
                sc.x(x - radius),
                sc.y(y)
        );
        star.quadTo(
                sc.x(x - inner),
                sc.y(y - inner),
                sc.x(x),
                sc.y(y - radius)
        );
        star.closePath();
        g.fill(star);
    }

    @Override
    public void update(double dt) {
        phase += twinkleSpeed * dt;
        phase %= 2 * Math.PI;
        alpha = (float) (0.775 + 0.225 * Math.sin(phase));
    }
}
