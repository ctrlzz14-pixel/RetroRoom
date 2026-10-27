package picture;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.geom.GeneralPath;
import utils.ScreenConverter;

public class Plant implements Drawable {
    private final double x;
    private final double y;
    private final double w;
    private final double h;
    private final Color potColor = new Color(199, 106, 65);
    private final Color leafColor = new Color(83, 150, 71);
    private final Color stemColor = new Color(72, 112, 90);

    public Plant(double x, double y, double w, double h) {
        this.x = x;
        this.y = y;
        this.w = w;
        this.h = h;
    }

    @Override
    public void draw(Graphics2D g, ScreenConverter sc) {
        drawStem(g, sc);
        drawLeftLeaf(g, sc);
        drawRightLeaf(g, sc);
        drawPot(g, sc);
    }

    private void drawStem(Graphics2D g, ScreenConverter sc) {
        g.setColor(stemColor);
        g.fillRect(
                sc.x(x + w * 0.465),
                sc.y(y + h * 0.35),
                Math.max(1, sc.d(w * 0.055)),
                sc.d(h * 0.25)
        );
    }

    private void drawLeftLeaf(Graphics2D g,
                              ScreenConverter sc) {
        g.setColor(leafColor);
        GeneralPath leaf = new GeneralPath();
        leaf.moveTo(
                sc.x(x + w * 0.48),
                sc.y(y + h * 0.42)
        );
        leaf.curveTo(
                sc.x(x + w * 0.18),
                sc.y(y + h * 0.49),
                sc.x(x - w * 0.06),
                sc.y(y + h * 0.19),
                sc.x(x + w * 0.015),
                sc.y(y + h * 0.02)
        );
        leaf.curveTo(
                sc.x(x + w * 0.26),
                sc.y(y - h * 0.04),
                sc.x(x + w * 0.53),
                sc.y(y + h * 0.22),
                sc.x(x + w * 0.48),
                sc.y(y + h * 0.42)
        );
        leaf.closePath();
        g.fill(leaf);
    }

    private void drawRightLeaf(Graphics2D g,
                               ScreenConverter sc) {
        g.setColor(leafColor);
        GeneralPath leaf = new GeneralPath();
        leaf.moveTo(
                sc.x(x + w * 0.48),
                sc.y(y + h * 0.42)
        );
        leaf.curveTo(
                sc.x(x + w * 0.40),
                sc.y(y + h * 0.20),
                sc.x(x + w * 0.76),
                sc.y(y + h * 0.015),
                sc.x(x + w * 0.98),
                sc.y(y + h * 0.045)
        );
        leaf.curveTo(
                sc.x(x + w * 1.04),
                sc.y(y + h * 0.28),
                sc.x(x + w * 0.78),
                sc.y(y + h * 0.49),
                sc.x(x + w * 0.48),
                sc.y(y + h * 0.42)
        );
        leaf.closePath();
        g.fill(leaf);
    }

    private void drawPot(Graphics2D g, ScreenConverter sc) {
        g.setColor(potColor);
        GeneralPath pot = new GeneralPath();
        pot.moveTo(
                sc.x(x + w * 0.10),
                sc.y(y + h * 0.51)
        );
        pot.lineTo(
                sc.x(x + w * 0.85),
                sc.y(y + h * 0.51)
        );
        pot.quadTo(
                sc.x(x + w * 0.90),
                sc.y(y + h * 0.51),
                sc.x(x + w * 0.87),
                sc.y(y + h * 0.56)
        );
        pot.lineTo(
                sc.x(x + w * 0.70),
                sc.y(y + h)
        );
        pot.lineTo(
                sc.x(x + w * 0.27),
                sc.y(y + h)
        );
        pot.lineTo(
                sc.x(x + w * 0.075),
                sc.y(y + h * 0.56)
        );
        pot.quadTo(
                sc.x(x + w * 0.055),
                sc.y(y + h * 0.51),
                sc.x(x + w * 0.10),
                sc.y(y + h * 0.51)
        );
        pot.closePath();
        g.fill(pot);
    }
}
