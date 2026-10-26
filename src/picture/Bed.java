package picture;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.geom.GeneralPath;
import utils.ScreenConverter;

public class Bed implements Drawable {
    private final double x;
    private final double y;
    private final double w;
    private final double h;
    private final Color legColor = new Color(98, 57, 49);
    private final Color frameColor = new Color(120, 77, 76);
    private final Color blanketColor = new Color(42, 72, 140);
    private final Color pillowColor = new Color(117, 144, 219);

    public Bed(double x, double y, double w, double h) {
        this.x = x;
        this.y = y;
        this.w = w;
        this.h = h;
    }

    @Override
    public void draw(Graphics2D g, ScreenConverter sc) {
        drawLeg(g, sc);
        drawFrame(g, sc);
        drawBlanket(g, sc);
        drawPillow(g, sc);
    }

    private void drawLeg(Graphics2D g, ScreenConverter sc) {
        g.setColor(legColor);
        g.fillRoundRect(
                sc.x(x + w * 0.092),
                sc.y(y + h * 0.820),
                sc.d(w * 0.101),
                sc.d(h * 0.180),
                sc.d(w * 0.008),
                sc.d(w * 0.008)
        );
    }

    private void drawFrame(Graphics2D g, ScreenConverter sc) {
        g.setColor(frameColor);
        g.fillRect(
                sc.x(x + w * 0.090),
                sc.y(y + h * 0.723),
                sc.d(w * 0.910),
                sc.d(h * 0.174)
        );
    }

    private void drawBlanket(Graphics2D g, ScreenConverter sc) {
        g.setColor(blanketColor);
        GeneralPath blanket = new GeneralPath();
        blanket.moveTo(
                sc.x(x + w * 0.226),
                sc.y(y + h * 0.158)
        );
        blanket.lineTo(
                sc.x(x + w),
                sc.y(y + h * 0.158)
        );
        blanket.lineTo(
                sc.x(x + w),
                sc.y(y + h * 0.745)
        );
        blanket.lineTo(
                sc.x(x + w * 0.226),
                sc.y(y + h * 0.745)
        );
        blanket.curveTo(
                sc.x(x + w * 0.134),
                sc.y(y + h * 0.745),
                sc.x(x + w * 0.069),
                sc.y(y + h * 0.812),
                sc.x(x + w * 0.031),
                sc.y(y + h * 0.790)
        );
        blanket.curveTo(
                sc.x(x - w * 0.016),
                sc.y(y + h * 0.768),
                sc.x(x - w * 0.002),
                sc.y(y + h * 0.662),
                sc.x(x + w * 0.004),
                sc.y(y + h * 0.555)
        );
        blanket.curveTo(
                sc.x(x + w * 0.013),
                sc.y(y + h * 0.310),
                sc.x(x + w * 0.081),
                sc.y(y + h * 0.158),
                sc.x(x + w * 0.226),
                sc.y(y + h * 0.158)
        );
        blanket.closePath();
        g.fill(blanket);
    }

    private void drawPillow(Graphics2D g, ScreenConverter sc) {
        g.setColor(pillowColor);
        GeneralPath pillow = new GeneralPath();
        pillow.moveTo(
                sc.x(x + w * 0.682),
                sc.y(y + h * 0.216)
        );
        pillow.curveTo(
                sc.x(x + w * 0.713),
                sc.y(y + h * 0.058),
                sc.x(x + w * 0.805),
                sc.y(y),
                sc.x(x + w * 0.892),
                sc.y(y)
        );
        pillow.curveTo(
                sc.x(x + w * 0.930),
                sc.y(y),
                sc.x(x + w * 0.964),
                sc.y(y + h * 0.003),
                sc.x(x + w),
                sc.y(y + h * 0.016)
        );
        pillow.lineTo(
                sc.x(x + w),
                sc.y(y + h * 0.226)
        );
        pillow.lineTo(
                sc.x(x + w * 0.688),
                sc.y(y + h * 0.226)
        );
        pillow.quadTo(
                sc.x(x + w * 0.679),
                sc.y(y + h * 0.226),
                sc.x(x + w * 0.682),
                sc.y(y + h * 0.216)
        );
        pillow.closePath();
        g.fill(pillow);
    }
}
