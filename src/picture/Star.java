package picture;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.geom.GeneralPath;
import utils.ScreenConverter;

public class Star implements Drawable {
    private final double x;
    private final double y;
    private final double radius;
    private final boolean large;
    private final Color color = new Color(254, 234, 178);

    public Star(double x, double y,
                double radius, boolean large) {
        this.x = x;
        this.y = y;
        this.radius = radius;
        this.large = large;
    }

    @Override
    public void draw(Graphics2D g, ScreenConverter sc) {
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
}
