package picture;
import java.awt.Color;
import java.awt.Graphics2D;
import utils.ScreenConverter;
import utils.SizeInfo;

public class Window implements Drawable {
    private final double x;
    private final double y;
    private final double w;
    private final double h;
    private final Color frameColor =
            new Color(79, 106, 167);
    private final Color glassColor =
            new Color(12, 52, 120);
    private final City city;
    private final Moon moon;

    public Window(double x, double y, double w, double h) {
        this.x = x;
        this.y = y;
        this.w = w;
        this.h = h;
        SizeInfo glass = getGlassSize();
        this.city = new City(glass);
        this.moon = new Moon(
                glass.left() + glass.width() * 0.717,
                glass.top() + glass.height() * 0.074,
                glass.width() * 0.180
        );
    }

    @Override
    public void draw(Graphics2D g, ScreenConverter sc) {
        drawFrame(g, sc);
        drawGlass(g, sc);
        drawView(g, sc);
        drawDivider(g, sc);
    }

    private void drawFrame(Graphics2D g, ScreenConverter sc) {
        g.setColor(frameColor);
        g.fillRect(
                sc.x(x),
                sc.y(y),
                sc.d(w),
                sc.d(h)
        );
    }

    private void drawGlass(Graphics2D g, ScreenConverter sc) {
        SizeInfo glass = getGlassSize();
        g.setColor(glassColor);
        g.fillRect(
                sc.x(glass.left()),
                sc.y(glass.top()),
                sc.x(glass.right()) - sc.x(glass.left()),
                sc.y(glass.bottom()) - sc.y(glass.top())
        );
    }

    private void drawView(Graphics2D g, ScreenConverter sc) {
        SizeInfo glass = getGlassSize();
        Graphics2D g2d = (Graphics2D) g.create();
        g2d.clipRect(
                sc.x(glass.left()),
                sc.y(glass.top()),
                sc.x(glass.right()) - sc.x(glass.left()),
                sc.y(glass.bottom()) - sc.y(glass.top())
        );
        moon.draw(g2d, sc);
        city.draw(g2d, sc);
        g2d.dispose();
    }

    private void drawDivider(Graphics2D g, ScreenConverter sc) {
        double dividerX = x + w * 0.459;
        double dividerWidth = w * 0.034;
        SizeInfo glass = getGlassSize();
        g.setColor(frameColor);
        g.fillRect(
                sc.x(dividerX),
                sc.y(glass.top()),
                sc.d(dividerWidth),
                sc.y(glass.bottom()) - sc.y(glass.top())
        );
    }

    public SizeInfo getGlassSize() {
        double frameWidth = w * 0.038;
        return SizeInfo.bySize(
                x + frameWidth,
                y + frameWidth,
                w - 2 * frameWidth,
                h - 2 * frameWidth
        );
    }
}
