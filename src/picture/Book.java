package picture;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.geom.GeneralPath;
import utils.ScreenConverter;

public class Book implements Drawable {
    private final double x;
    private final double y;
    private final double w;
    private final double h;
    private final Color color;
    private final boolean vertical;
    private final double angle;

    public Book(double x, double y,
                double w, double h, Color color) {
        this(x, y, w, h, color, false, 0);
    }

    public Book(double x, double y,
                double w, double h, Color color,
                boolean vertical) {
        this(x, y, w, h, color, vertical, 0);
    }

    public Book(double x, double y,
                double w, double h, Color color,
                boolean vertical, double angle) {
        this.x = x;
        this.y = y;
        this.w = w;
        this.h = h;
        this.color = color;
        this.vertical = vertical;
        this.angle = angle;
    }

    @Override
    public void draw(Graphics2D g, ScreenConverter sc) {
        Graphics2D g2d = (Graphics2D) g.create();
        if (angle != 0) {
            g2d.rotate(
                    Math.toRadians(angle),
                    sc.x(x),
                    sc.y(y + h)
            );
        }
        g2d.setColor(color);
        if (vertical) {
            drawVertical(g2d, sc);
        } else {
            drawHorizontal(g2d, sc);
        }
        g2d.dispose();
    }

    private void drawHorizontal(Graphics2D g,
                                ScreenConverter sc) {
        GeneralPath book = new GeneralPath();
        double radius = h / 2;
        book.moveTo(
                sc.x(x + radius),
                sc.y(y)
        );
        book.lineTo(
                sc.x(x + w),
                sc.y(y)
        );
        book.lineTo(
                sc.x(x + w),
                sc.y(y + h)
        );
        book.lineTo(
                sc.x(x + radius),
                sc.y(y + h)
        );
        book.curveTo(
                sc.x(x),
                sc.y(y + h),
                sc.x(x),
                sc.y(y),
                sc.x(x + radius),
                sc.y(y)
        );
        book.closePath();
        g.fill(book);
    }

    private void drawVertical(Graphics2D g,
                              ScreenConverter sc) {
        double radius = w * 0.12;
        GeneralPath book = new GeneralPath();
        book.moveTo(
                sc.x(x),
                sc.y(y + h)
        );
        book.lineTo(
                sc.x(x),
                sc.y(y + radius)
        );
        book.quadTo(
                sc.x(x),
                sc.y(y),
                sc.x(x + radius),
                sc.y(y)
        );
        book.lineTo(
                sc.x(x + w - radius),
                sc.y(y)
        );
        book.quadTo(
                sc.x(x + w),
                sc.y(y),
                sc.x(x + w),
                sc.y(y + radius)
        );
        book.lineTo(
                sc.x(x + w),
                sc.y(y + h)
        );
        book.closePath();
        g.fill(book);
    }
}
