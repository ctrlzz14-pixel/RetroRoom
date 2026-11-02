package picture;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.geom.GeneralPath;
import utils.ScreenConverter;

public class Carpet implements Drawable {
    private final double x;
    private final double y;
    private final double w;
    private final double h;
    private final Color borderColor =
            new Color(77, 105, 167);
    private final Color centerColor =
            new Color(44, 76, 131);

    public Carpet(double x, double y, double w, double h) {
        this.x = x;
        this.y = y;
        this.w = w;
        this.h = h;
    }

    @Override
    public void draw(Graphics2D g, ScreenConverter sc) {
        drawBorder(g, sc);
        drawCenter(g, sc);
    }

    private void drawBorder(Graphics2D g, ScreenConverter sc) {
        g.setColor(borderColor);
        GeneralPath border = new GeneralPath();
        border.moveTo(
                sc.x(x + w * 0.079),
                sc.y(y)
        );
        border.lineTo(
                sc.x(x + w * 0.930),
                sc.y(y)
        );
        border.quadTo(
                sc.x(x + w * 0.942),
                sc.y(y),
                sc.x(x + w * 0.947),
                sc.y(y + h * 0.085)
        );
        border.lineTo(
                sc.x(x + w * 0.997),
                sc.y(y + h * 0.890)
        );
        border.quadTo(
                sc.x(x + w * 1.010),
                sc.y(y + h),
                sc.x(x + w * 0.984),
                sc.y(y + h)
        );
        border.lineTo(
                sc.x(x + w * 0.016),
                sc.y(y + h)
        );
        border.quadTo(
                sc.x(x - w * 0.010),
                sc.y(y + h),
                sc.x(x + w * 0.003),
                sc.y(y + h * 0.890)
        );
        border.lineTo(
                sc.x(x + w * 0.063),
                sc.y(y + h * 0.085)
        );
        border.quadTo(
                sc.x(x + w * 0.068),
                sc.y(y),
                sc.x(x + w * 0.079),
                sc.y(y)
        );
        border.closePath();
        g.fill(border);
    }

    private void drawCenter(Graphics2D g, ScreenConverter sc) {
        g.setColor(centerColor);
        GeneralPath center = new GeneralPath();
        center.moveTo(
                sc.x(x + w * 0.089),
                sc.y(y + h * 0.137)
        );
        center.lineTo(
                sc.x(x + w * 0.915),
                sc.y(y + h * 0.137)
        );
        center.quadTo(
                sc.x(x + w * 0.920),
                sc.y(y + h * 0.137),
                sc.x(x + w * 0.922),
                sc.y(y + h * 0.170)
        );
        center.lineTo(
                sc.x(x + w * 0.963),
                sc.y(y + h * 0.810)
        );
        center.quadTo(
                sc.x(x + w * 0.966),
                sc.y(y + h * 0.843),
                sc.x(x + w * 0.960),
                sc.y(y + h * 0.843)
        );
        center.lineTo(
                sc.x(x + w * 0.040),
                sc.y(y + h * 0.843)
        );
        center.quadTo(
                sc.x(x + w * 0.033),
                sc.y(y + h * 0.843),
                sc.x(x + w * 0.037),
                sc.y(y + h * 0.810)
        );
        center.lineTo(
                sc.x(x + w * 0.083),
                sc.y(y + h * 0.170)
        );
        center.quadTo(
                sc.x(x + w * 0.085),
                sc.y(y + h * 0.137),
                sc.x(x + w * 0.089),
                sc.y(y + h * 0.137)
        );
        center.closePath();
        g.fill(center);
    }
}
