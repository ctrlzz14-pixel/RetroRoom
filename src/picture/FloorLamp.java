package picture;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.geom.GeneralPath;
import utils.ScreenConverter;
import java.awt.geom.Ellipse2D;
import java.awt.RadialGradientPaint;
import java.awt.geom.Point2D;

public class FloorLamp implements Drawable {
    private final double x;
    private final double y;
    private final double w;
    private final double h;
    private final Color shadeColor =
            new Color(254, 140, 75);
    private final Color lightColor =
            new Color(254, 231, 164);
    private final Color standColor =
            new Color(32, 44, 74);
    private final Color baseColor =
            new Color(32, 45, 76);
    private boolean on = true;
    private final Color offShadeColor =
            new Color(174, 101, 65);
    private final Color offLightColor =
            new Color(119, 80, 61);
    private final double glowRadius = 0.88;
    private final Color glowCenterColor =
            new Color(255, 193, 122, 64);
    private final Color glowMiddleColor =
            new Color(255, 186, 114, 40);
    private final Color glowEdgeColor =
            new Color(255, 180, 102, 13);
    private final Color glowTransparentColor =
            new Color(255, 180, 102, 0);

    public FloorLamp(double x, double y,
                     double w, double h) {
        this.x = x;
        this.y = y;
        this.w = w;
        this.h = h;
    }

    @Override
    public void draw(Graphics2D g, ScreenConverter sc) {
        drawShade(g, sc);
        drawShadeBottom(g, sc);
        drawStand(g, sc);
        drawBase(g, sc);
    }

    private GeneralPath createShade(ScreenConverter sc) {
        GeneralPath shade = new GeneralPath();
        shade.moveTo(
                sc.x(x),
                sc.y(y + h * 0.240)
        );
        shade.lineTo(
                sc.x(x + w * 0.230),
                sc.y(y + h * 0.020)
        );
        shade.curveTo(
                sc.x(x + w * 0.250),
                sc.y(y - h * 0.006),
                sc.x(x + w * 0.750),
                sc.y(y - h * 0.006),
                sc.x(x + w * 0.770),
                sc.y(y + h * 0.020)
        );
        shade.lineTo(
                sc.x(x + w),
                sc.y(y + h * 0.240)
        );
        shade.closePath();
        return shade;
    }

    private void drawShade(Graphics2D g,
                           ScreenConverter sc) {
        g.setColor(on ? shadeColor : offShadeColor);
        g.fill(createShade(sc));
    }

    private void drawShadeBottom(Graphics2D g,
                                 ScreenConverter sc) {
        g.setColor(on ? lightColor : offLightColor);
        g.fillOval(
                sc.x(x),
                sc.y(y + h * 0.217),
                sc.d(w),
                sc.d(h * 0.048)
        );
    }

    private void drawStand(Graphics2D g,
                           ScreenConverter sc) {
        g.setColor(standColor);
        double standWidth = w * 0.097;
        g.fillRect(
                sc.x(x + w / 2 - standWidth / 2),
                sc.y(y + h * 0.217),
                sc.d(standWidth),
                sc.d(h * 0.750)
        );
    }

    private void drawBase(Graphics2D g,
                          ScreenConverter sc) {
        g.setColor(baseColor);
        double baseX = x + w * 0.17;
        double baseY = y + h * 0.952;
        double baseWidth = w * 0.66;
        GeneralPath base = new GeneralPath();
        base.moveTo(
                sc.x(baseX),
                sc.y(y + h * 0.994)
        );
        base.lineTo(
                sc.x(baseX),
                sc.y(baseY + h * 0.023)
        );
        base.quadTo(
                sc.x(baseX),
                sc.y(baseY),
                sc.x(baseX + baseWidth * 0.13),
                sc.y(baseY)
        );
        base.lineTo(
                sc.x(baseX + baseWidth * 0.87),
                sc.y(baseY)
        );
        base.quadTo(
                sc.x(baseX + baseWidth),
                sc.y(baseY),
                sc.x(baseX + baseWidth),
                sc.y(baseY + h * 0.023)
        );
        base.lineTo(
                sc.x(baseX + baseWidth),
                sc.y(y + h * 0.994)
        );
        base.quadTo(
                sc.x(baseX + baseWidth),
                sc.y(y + h),
                sc.x(baseX + baseWidth * 0.97),
                sc.y(y + h)
        );
        base.lineTo(
                sc.x(baseX + baseWidth * 0.03),
                sc.y(y + h)
        );
        base.quadTo(
                sc.x(baseX),
                sc.y(y + h),
                sc.x(baseX),
                sc.y(y + h * 0.994)
        );
        base.closePath();
        g.fill(base);
    }

    public boolean containsShade(
            int mouseX,
            int mouseY,
            ScreenConverter sc) {
        GeneralPath shade = createShade(sc);
        Ellipse2D shadeBottom = new Ellipse2D.Double(
                sc.x(x),
                sc.y(y + h * 0.217),
                sc.d(w),
                sc.d(h * 0.048)
        );
        return shade.contains(mouseX, mouseY)
                || shadeBottom.contains(mouseX, mouseY);
    }

    public boolean isOn() {
        return on;
    }

    public void toggle() {
        on = !on;
    }

    public void drawLight(Graphics2D g,
                          ScreenConverter sc) {
        if (!on) {
            return;
        }
        Graphics2D g2d = (Graphics2D) g.create();
        try {
            int centerX = sc.x(x + w * 0.5);
            int centerY = sc.y(y + h * 0.30);
            float radius = Math.max(
                    1,
                    sc.d(h * glowRadius)
            );
            float[] fractions = {
                    0.0f,
                    0.4f,
                    0.75f,
                    1.0f
            };
            Color[] colors = {
                    glowCenterColor,
                    glowMiddleColor,
                    glowEdgeColor,
                    glowTransparentColor
            };
            RadialGradientPaint gradient =
                    new RadialGradientPaint(
                            new Point2D.Float(
                                    centerX,
                                    centerY
                            ),
                            radius,
                            fractions,
                            colors
                    );
            g2d.setPaint(gradient);
            g2d.fill(new Ellipse2D.Float(
                    centerX - radius,
                    centerY - radius,
                    radius * 2,
                    radius * 2
            ));
        } finally {
            g2d.dispose();
        }
    }
}
