package picture;
import java.awt.Color;
import java.awt.Graphics2D;
import utils.ScreenConverter;

public class GameConsole implements Drawable {
    private final double x;
    private final double y;
    private final double w;
    private final double h;
    private final Color topColor =
            new Color(179, 174, 202);
    private final Color bottomColor =
            new Color(48, 59, 89);
    private final Color panelColor =
            new Color(159, 152, 182);
    private final Color buttonColor =
            new Color(52, 62, 93);
    private final Color indicatorColor =
            new Color(234, 70, 72);
    private final Color portColor =
            new Color(29, 39, 66);

    public GameConsole(double x, double y,
                       double w, double h) {
        this.x = x;
        this.y = y;
        this.w = w;
        this.h = h;
    }

    @Override
    public void draw(Graphics2D g, ScreenConverter sc) {
        drawBody(g, sc);
        drawTop(g, sc);
        drawPanel(g, sc);
        drawButtons(g, sc);
        drawPorts(g, sc);
    }

    private void drawBody(Graphics2D g, ScreenConverter sc) {
        g.setColor(bottomColor);
        g.fillRoundRect(
                sc.x(x),
                sc.y(y),
                sc.d(w),
                sc.d(h),
                sc.d(h * 0.18),
                sc.d(h * 0.18)
        );
    }

    private void drawTop(Graphics2D g, ScreenConverter sc) {
        g.setColor(topColor);
        g.fillRoundRect(
                sc.x(x),
                sc.y(y),
                sc.d(w),
                sc.d(h * 0.59),
                sc.d(h * 0.18),
                sc.d(h * 0.18)
        );
        g.fillRect(
                sc.x(x),
                sc.y(y + h * 0.30),
                sc.d(w),
                sc.y(y + h * 0.59)
                        - sc.y(y + h * 0.30)
        );
    }

    private void drawPanel(Graphics2D g, ScreenConverter sc) {
        g.setColor(panelColor);
        g.fillRect(
                sc.x(x + w * 0.34),
                sc.y(y + h * 0.37),
                sc.d(w * 0.55),
                sc.d(h * 0.22)
        );
    }

    private void drawButtons(Graphics2D g, ScreenConverter sc) {
        g.setColor(indicatorColor);
        g.fillRoundRect(
                sc.x(x + w * 0.14),
                sc.y(y + h * 0.36),
                sc.d(w * 0.20),
                sc.d(h * 0.085),
                sc.d(h * 0.05),
                sc.d(h * 0.05)
        );
        g.setColor(buttonColor);
        g.fillRoundRect(
                sc.x(x + w * 0.71),
                sc.y(y + h * 0.23),
                sc.d(w * 0.17),
                sc.d(h * 0.18),
                sc.d(h * 0.06),
                sc.d(h * 0.06)
        );
    }

    private void drawPorts(Graphics2D g, ScreenConverter sc) {
        g.setColor(portColor);
        double portWidth = w * 0.18;
        double portHeight = h * 0.11;
        double portY = y + h * 0.74;
        for (int i = 0; i < 2; i++) {
            double portX = x + w * 0.15
                    + i * w * 0.56;
            g.fillRoundRect(
                    sc.x(portX),
                    sc.y(portY),
                    sc.d(portWidth),
                    sc.d(portHeight),
                    sc.d(portHeight * 0.5),
                    sc.d(portHeight * 0.5)
            );
        }
    }

    public double getPortX() {
        return x + w * 0.80;
    }

    public double getPortY() {
        return y + h * 0.795;
    }
}
