package picture;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.geom.GeneralPath;
import utils.ScreenConverter;

public class GameController implements Drawable {
    private final double x;
    private final double y;
    private final double w;
    private final double h;
    private final Color bodyColor =
            new Color(180, 174, 202);
    private final Color bottomColor =
            new Color(132, 127, 156);
    private final Color crossColor =
            new Color(29, 40, 68);
    private final Color panelColor =
            new Color(61, 71, 104);
    private final Color buttonColor =
            new Color(248, 57, 60);
    private final Color middleButtonColor =
            new Color(152, 144, 173);

    public GameController(double x, double y,
                          double w, double h) {
        this.x = x;
        this.y = y;
        this.w = w;
        this.h = h;
    }

    @Override
    public void draw(Graphics2D g, ScreenConverter sc) {
        drawBottom(g, sc);
        drawBody(g, sc);
        drawCross(g, sc);
        drawMiddleButtons(g, sc);
        drawButtonPanel(g, sc);
        drawButtons(g, sc);
    }

    private void drawBottom(Graphics2D g,
                            ScreenConverter sc) {
        g.setColor(bottomColor);
        g.fillRoundRect(
                sc.x(x),
                sc.y(y + h * 0.12),
                sc.d(w),
                sc.d(h * 0.88),
                sc.d(h * 0.22),
                sc.d(h * 0.22)
        );
    }

    private void drawBody(Graphics2D g,
                          ScreenConverter sc) {
        g.setColor(bodyColor);
        GeneralPath body = new GeneralPath();
        body.moveTo(
                sc.x(x + w * 0.045),
                sc.y(y)
        );
        body.lineTo(
                sc.x(x + w * 0.918),
                sc.y(y)
        );
        body.quadTo(
                sc.x(x + w * 0.958),
                sc.y(y),
                sc.x(x + w * 0.967),
                sc.y(y + h * 0.10)
        );
        body.lineTo(
                sc.x(x + w * 0.998),
                sc.y(y + h * 0.75)
        );
        body.quadTo(
                sc.x(x + w),
                sc.y(y + h * 0.81),
                sc.x(x + w * 0.97),
                sc.y(y + h * 0.81)
        );
        body.lineTo(
                sc.x(x + w * 0.045),
                sc.y(y + h * 0.81)
        );
        body.quadTo(
                sc.x(x),
                sc.y(y + h * 0.81),
                sc.x(x),
                sc.y(y + h * 0.70)
        );
        body.lineTo(
                sc.x(x),
                sc.y(y + h * 0.11)
        );
        body.quadTo(
                sc.x(x),
                sc.y(y),
                sc.x(x + w * 0.045),
                sc.y(y)
        );
        body.closePath();
        g.fill(body);
    }

    private void drawCross(Graphics2D g,
                           ScreenConverter sc) {
        g.setColor(crossColor);
        double centerX = x + w * 0.195;
        double centerY = y + h * 0.425;
        double length = h * 0.49;
        double thickness = length * 0.35;
        double arc = thickness * 0.40;
        g.fillRoundRect(
                sc.x(centerX - thickness / 2),
                sc.y(centerY - length / 2),
                sc.d(thickness),
                sc.d(length),
                sc.d(arc),
                sc.d(arc)
        );
        g.fillRoundRect(
                sc.x(centerX - length / 2),
                sc.y(centerY - thickness / 2),
                sc.d(length),
                sc.d(thickness),
                sc.d(arc),
                sc.d(arc)
        );
    }

    private void drawMiddleButtons(Graphics2D g,
                                   ScreenConverter sc) {
        g.setColor(middleButtonColor);
        g.fillRoundRect(
                sc.x(x + w * 0.365),
                sc.y(y + h * 0.28),
                sc.d(w * 0.16),
                sc.d(h * 0.14),
                sc.d(h * 0.08),
                sc.d(h * 0.08)
        );
        g.setColor(new Color(138, 129, 163));
        g.fillRoundRect(
                sc.x(x + w * 0.375),
                sc.y(y + h * 0.53),
                sc.d(w * 0.13),
                sc.d(h * 0.085),
                sc.d(h * 0.08),
                sc.d(h * 0.08)
        );
    }

    private void drawButtonPanel(Graphics2D g,
                                 ScreenConverter sc) {
        g.setColor(panelColor);
        g.fillRoundRect(
                sc.x(x + w * 0.52),
                sc.y(y + h * 0.17),
                sc.d(w * 0.39),
                sc.d(h * 0.50),
                sc.d(h * 0.09),
                sc.d(h * 0.09)
        );
    }

    private void drawButtons(Graphics2D g,
                             ScreenConverter sc) {
        g.setColor(buttonColor);
        double diameter = h * 0.28;
        for (int i = 0; i < 2; i++) {
            double buttonX = x + w * 0.64
                    + i * w * 0.16;
            double buttonY = y + h * 0.435;
            g.fillOval(
                    sc.x(buttonX - diameter / 2),
                    sc.y(buttonY - diameter / 2),
                    sc.d(diameter),
                    sc.d(diameter)
            );
        }
    }

    public double getCableX() {
        return x;
    }

    public double getCableY() {
        return y + h * 0.33;
    }
}
