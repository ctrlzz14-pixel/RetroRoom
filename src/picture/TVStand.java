package picture;
import java.awt.Color;
import java.awt.Graphics2D;
import utils.ScreenConverter;
import utils.SizeInfo;

public class TVStand implements Drawable {
    private final double x;
    private final double y;
    private final double w;
    private final double h;
    private final Color bodyColor =
            new Color(189, 113, 79);
    private final Color shelfColor =
            new Color(71, 50, 51);
    private final Color bottomColor =
            new Color(120, 73, 62);

    public TVStand(double x, double y, double w, double h) {
        this.x = x;
        this.y = y;
        this.w = w;
        this.h = h;
    }

    @Override
    public void draw(Graphics2D g, ScreenConverter sc) {
        drawBody(g, sc);
        drawShelf(g, sc);
        drawBottom(g, sc);
    }

    private void drawBody(Graphics2D g, ScreenConverter sc) {
        g.setColor(bodyColor);
        g.fillRoundRect(
                sc.x(x),
                sc.y(y),
                sc.d(w),
                sc.d(h),
                sc.d(w * 0.045),
                sc.d(w * 0.045)
        );
    }

    private void drawShelf(Graphics2D g, ScreenConverter sc) {
        SizeInfo shelf = getShelfSize();
        g.setColor(shelfColor);
        g.fillRoundRect(
                sc.x(shelf.left()),
                sc.y(shelf.top()),
                sc.d(shelf.width()),
                sc.d(shelf.height()),
                sc.d(w * 0.016),
                sc.d(w * 0.016)
        );
    }

    private void drawBottom(Graphics2D g, ScreenConverter sc) {
        double bottomX = x + w * 0.05;
        double bottomY = y + h * 0.885;
        double bottomWidth = w * 0.90;
        double bottomHeight = h * 0.115;
        g.setColor(bottomColor);
        g.fillRoundRect(
                sc.x(bottomX),
                sc.y(bottomY),
                sc.d(bottomWidth),
                sc.d(bottomHeight),
                sc.d(w * 0.016),
                sc.d(w * 0.016)
        );
        g.fillRect(
                sc.x(bottomX),
                sc.y(bottomY + bottomHeight / 2),
                sc.d(bottomWidth),
                sc.y(y + h)
                        - sc.y(bottomY + bottomHeight / 2)
        );
    }

    public SizeInfo getShelfSize() {
        return SizeInfo.bySize(
                x + w * 0.05,
                y + h * 0.117,
                w * 0.90,
                h * 0.495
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
