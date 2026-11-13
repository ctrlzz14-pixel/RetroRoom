package picture;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.geom.GeneralPath;
import utils.ScreenConverter;
import utils.SizeInfo;

public class CatPicture implements Drawable {
    private final double x;
    private final double y;
    private final double w;
    private final double h;
    private final Color frameColor =
            new Color(172, 190, 249);
    private final Color backgroundColor =
            new Color(66, 103, 180);
    private final Color catColor =
            new Color(32, 46, 81);
    private final Color eyeColor =
            new Color(205, 199, 230);
    private final Color noseColor =
            new Color(46, 62, 100);

    public CatPicture(double x, double y,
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
        drawHead(g, sc);
        drawEyes(g, sc);
        drawNose(g, sc);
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

    private void drawHead(Graphics2D g,
                          ScreenConverter sc) {
        SizeInfo picture = getPictureSize();
        double px = picture.left();
        double py = picture.top();
        double pw = picture.width();
        double ph = picture.height();
        GeneralPath head = new GeneralPath();
        head.moveTo(
                sc.x(px + pw * 0.18),
                sc.y(py + ph * 0.52)
        );
        head.lineTo(
                sc.x(px + pw * 0.17),
                sc.y(py + ph * 0.33)
        );
        head.curveTo(
                sc.x(px + pw * 0.17),
                sc.y(py + ph * 0.18),
                sc.x(px + pw * 0.23),
                sc.y(py + ph * 0.23),
                sc.x(px + pw * 0.37),
                sc.y(py + ph * 0.41)
        );
        head.quadTo(
                sc.x(px + pw * 0.50),
                sc.y(py + ph * 0.38),
                sc.x(px + pw * 0.63),
                sc.y(py + ph * 0.41)
        );
        head.curveTo(
                sc.x(px + pw * 0.77),
                sc.y(py + ph * 0.22),
                sc.x(px + pw * 0.83),
                sc.y(py + ph * 0.18),
                sc.x(px + pw * 0.83),
                sc.y(py + ph * 0.33)
        );
        head.lineTo(
                sc.x(px + pw * 0.83),
                sc.y(py + ph * 0.52)
        );
        head.curveTo(
                sc.x(px + pw * 0.98),
                sc.y(py + ph * 0.82),
                sc.x(px + pw * 0.78),
                sc.y(picture.bottom()),
                sc.x(px + pw * 0.57),
                sc.y(picture.bottom())
        );
        head.lineTo(
                sc.x(px + pw * 0.43),
                sc.y(picture.bottom())
        );
        head.curveTo(
                sc.x(px + pw * 0.19),
                sc.y(picture.bottom()),
                sc.x(px + pw * 0.02),
                sc.y(py + ph * 0.80),
                sc.x(px + pw * 0.18),
                sc.y(py + ph * 0.52)
        );
        head.closePath();
        g.setColor(catColor);
        g.fill(head);
    }

    private void drawEyes(Graphics2D g,
                          ScreenConverter sc) {
        SizeInfo picture = getPictureSize();
        double diameter = picture.width() * 0.114;
        double eyeY = picture.top()
                + picture.height() * 0.65
                - diameter / 2;
        g.setColor(eyeColor);
        for (int i = 0; i < 2; i++) {
            double eyeX = picture.left()
                    + picture.width() * (0.34 + i * 0.315)
                    - diameter / 2;
            g.fillOval(
                    sc.x(eyeX),
                    sc.y(eyeY),
                    sc.d(diameter),
                    sc.d(diameter)
            );
        }
    }

    private void drawNose(Graphics2D g,
                          ScreenConverter sc) {
        SizeInfo picture = getPictureSize();
        double noseWidth = picture.width() * 0.036;
        double noseHeight = picture.height() * 0.026;
        g.setColor(noseColor);
        g.fillOval(
                sc.x(picture.left()
                        + picture.width() / 2
                        - noseWidth / 2),
                sc.y(picture.top()
                        + picture.height() * 0.77
                        - noseHeight / 2),
                Math.max(1, sc.d(noseWidth)),
                Math.max(1, sc.d(noseHeight))
        );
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
