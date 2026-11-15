package picture;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.geom.Ellipse2D;
import java.awt.geom.GeneralPath;
import utils.ScreenConverter;

public class PlanetPoster implements Drawable {
    private final double x;
    private final double y;
    private final double w;
    private final double h;
    private static final double REFERENCE_WIDTH = 190;
    private static final double REFERENCE_HEIGHT = 212;
    private final Color backgroundColor =
            new Color(32, 44, 76);
    private final Color planetColor =
            new Color(190, 175, 212);
    private final Color ringColor =
            new Color(171, 155, 199);
    private final Color frontRingColor =
            new Color(149, 132, 181);
    private final Color starColor =
            new Color(188, 176, 214);

    public PlanetPoster(double x, double y,
                        double w, double h) {
        this.x = x;
        this.y = y;
        this.w = w;
        this.h = h;
    }

    @Override
    public void draw(Graphics2D g, ScreenConverter sc) {
        drawBackground(g, sc);
        drawRing(g, sc, false, ringColor);
        drawPlanet(g, sc);
        drawRing(g, sc, true, ringColor);
        drawRingShadow(g, sc);
        drawStar(g, sc, 38, 34, 18);
        drawStar(g, sc, 160, 132, 13);
        drawTitle(g, sc);
    }

    private void drawBackground(Graphics2D g,
                                ScreenConverter sc) {
        g.setColor(backgroundColor);
        g.fillRoundRect(
                sc.x(x),
                sc.y(y),
                sc.d(w),
                sc.d(h),
                sc.d(w * 0.032),
                sc.d(w * 0.032)
        );
    }

    private void drawPlanet(Graphics2D g,
                            ScreenConverter sc) {
        g.setColor(planetColor);
        g.fill(getPlanetShape(sc));
    }

    private Ellipse2D getPlanetShape(ScreenConverter sc) {
        double diameter = sc.d(w * 72 / REFERENCE_WIDTH);
        return new Ellipse2D.Double(
                px(sc, 103) - diameter / 2,
                py(sc, 87) - diameter / 2,
                diameter,
                diameter
        );
    }

    private void drawRing(Graphics2D g,
                          ScreenConverter sc,
                          boolean front,
                          Color color) {
        Graphics2D g2d = (Graphics2D) g.create();
        g2d.setColor(color);
        g2d.setStroke(new BasicStroke(
                Math.max(1, sc.d(w * 10 / REFERENCE_WIDTH)),
                BasicStroke.CAP_ROUND,
                BasicStroke.JOIN_ROUND
        ));
        g2d.rotate(
                Math.toRadians(-33),
                px(sc, 99),
                py(sc, 88)
        );
        int ringX = px(sc, 22);
        int ringY = py(sc, 73);
        int ringWidth = sc.d(w * 154 / REFERENCE_WIDTH);
        int ringHeight = sc.d(h * 30 / REFERENCE_HEIGHT);
        if (front) {
            g2d.drawArc(
                    ringX,
                    ringY,
                    ringWidth,
                    ringHeight,
                    180,
                    180
            );
        } else {
            g2d.drawOval(
                    ringX,
                    ringY,
                    ringWidth,
                    ringHeight
            );
        }
        g2d.dispose();
    }

    private void drawRingShadow(Graphics2D g,
                                ScreenConverter sc) {
        Graphics2D g2d = (Graphics2D) g.create();
        g2d.clip(getPlanetShape(sc));
        drawRing(g2d, sc, true, frontRingColor);
        g2d.dispose();
    }

    private void drawStar(Graphics2D g,
                          ScreenConverter sc,
                          double sx,
                          double sy,
                          double radius) {
        double inner = radius * 0.20;
        GeneralPath star = new GeneralPath();
        star.moveTo(
                px(sc, sx),
                py(sc, sy - radius)
        );
        star.quadTo(
                px(sc, sx + inner),
                py(sc, sy - inner),
                px(sc, sx + radius),
                py(sc, sy)
        );
        star.quadTo(
                px(sc, sx + inner),
                py(sc, sy + inner),
                px(sc, sx),
                py(sc, sy + radius)
        );
        star.quadTo(
                px(sc, sx - inner),
                py(sc, sy + inner),
                px(sc, sx - radius),
                py(sc, sy)
        );
        star.quadTo(
                px(sc, sx - inner),
                py(sc, sy - inner),
                px(sc, sx),
                py(sc, sy - radius)
        );
        star.closePath();
        g.setColor(starColor);
        g.fill(star);
    }

    private void drawTitle(Graphics2D g,
                           ScreenConverter sc) {
        Graphics2D g2d = (Graphics2D) g.create();
        String title = "SATURN";
        g2d.setColor(planetColor);
        Font font = new Font(
                Font.SANS_SERIF,
                Font.BOLD,
                Math.max(1, sc.d(h * 0.175))
        );
        g2d.setFont(font);
        FontMetrics fm = g2d.getFontMetrics();
        int maxWidth = Math.max(1, sc.d(w * 0.78));
        if (fm.stringWidth(title) > maxWidth) {
            float fontSize = font.getSize2D()
                    * maxWidth
                    / fm.stringWidth(title);
            g2d.setFont(font.deriveFont(fontSize));
            fm = g2d.getFontMetrics();
        }
        int textX = px(sc, 95)
                - fm.stringWidth(title) / 2;
        int textY = py(sc, 185);
        g2d.drawString(title, textX, textY);
        g2d.dispose();
    }

    private int px(ScreenConverter sc, double value) {
        return sc.x(x + w * value / REFERENCE_WIDTH);
    }

    private int py(ScreenConverter sc, double value) {
        return sc.y(y + h * value / REFERENCE_HEIGHT);
    }
}
