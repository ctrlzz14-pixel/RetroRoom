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

    public Book(double x, double y,
                double w, double h, Color color) {
        this.x = x;
        this.y = y;
        this.w = w;
        this.h = h;
        this.color = color;
    }

    @Override
    public void draw(Graphics2D g, ScreenConverter sc) {
        g.setColor(color);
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
}
