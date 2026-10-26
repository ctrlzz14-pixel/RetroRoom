package picture;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics2D;
import utils.ScreenConverter;

public class BedsideTable implements Drawable {
    private final double x;
    private final double y;
    private final double w;
    private final double h;
    private final Color bodyColor = new Color(192, 114, 77);
    private final Color drawerColor = new Color(167, 94, 64);
    private final Color handleColor = new Color(156, 89, 62);

    public BedsideTable(double x, double y, double w, double h) {
        this.x = x;
        this.y = y;
        this.w = w;
        this.h = h;
    }

    @Override
    public void draw(Graphics2D g, ScreenConverter sc) {
        drawBody(g, sc);
        drawDrawers(g, sc);
        drawHandles(g, sc);
    }

    private void drawBody(Graphics2D g, ScreenConverter sc) {
        g.setColor(bodyColor);
        g.fillRoundRect(
                sc.x(x),
                sc.y(y),
                sc.d(w),
                sc.d(h),
                sc.d(w * 0.05),
                sc.d(w * 0.05)
        );
    }

    private void drawDrawers(Graphics2D g, ScreenConverter sc) {
        double drawerX = x + w * 0.08;
        double drawerY = y + w * 0.08;
        double drawerWidth = w * 0.84;
        double drawerHeight = w * 0.235;
        Graphics2D g2d = (Graphics2D) g.create();
        g2d.setColor(drawerColor);
        g2d.setStroke(new BasicStroke(
                Math.max(1, sc.d(w * 0.014))
        ));
        g2d.drawRoundRect(
                sc.x(drawerX),
                sc.y(drawerY),
                sc.d(drawerWidth),
                sc.d(drawerHeight * 2),
                sc.d(w * 0.02),
                sc.d(w * 0.02)
        );
        g2d.drawLine(
                sc.x(drawerX),
                sc.y(drawerY + drawerHeight),
                sc.x(drawerX + drawerWidth),
                sc.y(drawerY + drawerHeight)
        );
        g2d.dispose();
    }

    private void drawHandles(Graphics2D g, ScreenConverter sc) {
        double diameter = w * 0.085;
        double drawerHeight = w * 0.235;
        g.setColor(handleColor);
        for (int i = 0; i < 2; i++) {
            double handleX = x + w / 2 - diameter / 2;
            double handleY = y + w * 0.08
                    + drawerHeight * (i + 0.5)
                    - diameter / 2;
            g.fillOval(
                    sc.x(handleX),
                    sc.y(handleY),
                    sc.d(diameter),
                    sc.d(diameter)
            );
        }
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
