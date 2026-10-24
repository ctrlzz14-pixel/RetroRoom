package picture;
import java.awt.Color;
import java.awt.Graphics2D;
import utils.ScreenConverter;

public class Floor implements Drawable {
    private final double x;
    private final double y;
    private final double w;
    private final double h;
    private final Color color;
    private final Color baseboardColor;

    public Floor(double x,
                 double y,
                 double w,
                 double h,
                 Color color,
                 Color baseboardColor) {
        this.x = x;
        this.y = y;
        this.w = w;
        this.h = h;
        this.color = color;
        this.baseboardColor = baseboardColor;
    }

    @Override
    public void draw(Graphics2D g, ScreenConverter sc) {
        g.setColor(color);
        g.fillRect(
                sc.x(x),
                sc.y(y),
                sc.x(x + w) - sc.x(x),
                sc.y(y + h) - sc.y(y)
        );
        drawBaseboard(g, sc);
    }

    private void drawBaseboard(Graphics2D g, ScreenConverter sc) {
        double baseboardHeight = h * 0.08;
        g.setColor(baseboardColor);
        g.fillRect(
                sc.x(x),
                sc.y(y),
                sc.x(x + w) - sc.x(x),
                sc.y(y + baseboardHeight) - sc.y(y)
        );
    }
}
