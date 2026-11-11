package picture;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Polygon;
import utils.ScreenConverter;
import utils.SizeInfo;

public class MountainPicture implements Drawable {
    private final double x;
    private final double y;
    private final double w;
    private final double h;
    private final Color frameColor =
            new Color(178, 194, 249);
    private final Color backgroundColor =
            new Color(64, 101, 179);
    private final Color mountainColor =
            new Color(20, 53, 110);

    public MountainPicture(double x, double y,
                           double w, double h) {
        this.x = x;
        this.y = y;
        this.w = w;
        this.h = h;
    }

    @Override
    public void draw(Graphics2D g, ScreenConverter sc) {
        drawFrame(g, sc);
        drawBackground(g, sc);
        drawMountains(g, sc);
    }

    private void drawFrame(Graphics2D g,
                           ScreenConverter sc) {
        g.setColor(frameColor);
        g.fillRoundRect(
                sc.x(x),
                sc.y(y),
                sc.d(w),
                sc.d(h),
                sc.d(w * 0.045),
                sc.d(w * 0.045)
        );
    }

    private void drawBackground(Graphics2D g,
                                ScreenConverter sc) {
        SizeInfo picture = getPictureSize();
        g.setColor(backgroundColor);
        g.fillRect(
                sc.x(picture.left()),
                sc.y(picture.top()),
                sc.x(picture.right())
                        - sc.x(picture.left()),
                sc.y(picture.bottom())
                        - sc.y(picture.top())
        );
    }

    private void drawMountains(Graphics2D g,
                               ScreenConverter sc) {
        SizeInfo picture = getPictureSize();
        double px = picture.left();
        double py = picture.top();
        double pw = picture.width();
        double ph = picture.height();
        Polygon mountains = new Polygon();
        mountains.addPoint(
                sc.x(px),
                sc.y(py + ph * 0.654)
        );
        mountains.addPoint(
                sc.x(px + pw * 0.26),
                sc.y(py + ph * 0.418)
        );
        mountains.addPoint(
                sc.x(px + pw * 0.478),
                sc.y(py + ph * 0.620)
        );
        mountains.addPoint(
                sc.x(px + pw * 0.728),
                sc.y(py + ph * 0.375)
        );
        mountains.addPoint(
                sc.x(picture.right()),
                sc.y(py + ph * 0.635)
        );
        mountains.addPoint(
                sc.x(picture.right()),
                sc.y(picture.bottom())
        );
        mountains.addPoint(
                sc.x(picture.left()),
                sc.y(picture.bottom())
        );
        g.setColor(mountainColor);
        g.fillPolygon(mountains);
    }

    private SizeInfo getPictureSize() {
        double frameWidth = w * 0.13;
        return SizeInfo.bySize(
                x + frameWidth,
                y + frameWidth,
                w - 2 * frameWidth,
                h - 2 * frameWidth
        );
    }
}
