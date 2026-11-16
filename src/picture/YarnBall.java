package picture;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.geom.Ellipse2D;
import java.awt.geom.GeneralPath;
import utils.ScreenConverter;

public class YarnBall implements Drawable {
    private final double x;
    private final double y;
    private final double diameter;
    private static final double REFERENCE_SIZE = 70;
    private final Color ballColor =
            new Color(242, 58, 65);
    private final Color threadColor =
            new Color(223, 51, 58);

    public YarnBall(double x, double y,
                    double diameter) {
        this.x = x;
        this.y = y;
        this.diameter = diameter;
    }

    @Override
    public void draw(Graphics2D g, ScreenConverter sc) {
        drawLooseThread(g, sc);
        drawBall(g, sc);
        drawThreads(g, sc);
    }

    private void drawBall(Graphics2D g,
                          ScreenConverter sc) {
        g.setColor(ballColor);
        g.fillOval(
                sc.x(x),
                sc.y(y),
                sc.d(diameter),
                sc.d(diameter)
        );
    }

    private void drawThreads(Graphics2D g,
                             ScreenConverter sc) {
        Graphics2D g2d = (Graphics2D) g.create();
        g2d.clip(new Ellipse2D.Double(
                sc.x(x),
                sc.y(y),
                sc.d(diameter),
                sc.d(diameter)
        ));
        g2d.setColor(threadColor);
        g2d.setStroke(new BasicStroke(
                Math.max(1, sc.d(diameter * 4 / REFERENCE_SIZE)),
                BasicStroke.CAP_ROUND,
                BasicStroke.JOIN_ROUND
        ));
        GeneralPath threads = new GeneralPath();
        threads.moveTo(
                px(sc, 11),
                py(sc, 5)
        );
        threads.quadTo(
                px(sc, 35), py(sc, 19),
                px(sc, 52), py(sc, 43)
        );
        threads.quadTo(
                px(sc, 62), py(sc, 50),
                px(sc, 75), py(sc, 55)
        );
        threads.moveTo(
                px(sc, 26),
                py(sc, -3)
        );
        threads.quadTo(
                px(sc, 47), py(sc, 12),
                px(sc, 61), py(sc, 36)
        );
        threads.lineTo(
                px(sc, 75),
                py(sc, 47)
        );
        threads.moveTo(
                px(sc, -1),
                py(sc, 48)
        );
        threads.quadTo(
                px(sc, 13), py(sc, 22),
                px(sc, 30), py(sc, 18)
        );
        threads.moveTo(
                px(sc, 13),
                py(sc, 73)
        );
        threads.quadTo(
                px(sc, 15), py(sc, 44),
                px(sc, 34), py(sc, 22)
        );
        threads.moveTo(
                px(sc, 31),
                py(sc, 74)
        );
        threads.quadTo(
                px(sc, 25), py(sc, 40),
                px(sc, 51), py(sc, 24)
        );
        threads.moveTo(
                px(sc, 39),
                py(sc, 34)
        );
        threads.lineTo(
                px(sc, 69),
                py(sc, 59)
        );
        threads.moveTo(
                px(sc, 32),
                py(sc, 46)
        );
        threads.lineTo(
                px(sc, 61),
                py(sc, 70)
        );
        g2d.draw(threads);
        g2d.dispose();
    }

    private void drawLooseThread(Graphics2D g,
                                 ScreenConverter sc) {
        GeneralPath thread = new GeneralPath();
        thread.moveTo(
                px(sc, 55),
                py(sc, 56)
        );
        thread.curveTo(
                px(sc, 73), py(sc, 72),
                px(sc, 93), py(sc, 76),
                px(sc, 114), py(sc, 68)
        );
        thread.curveTo(
                px(sc, 139), py(sc, 60),
                px(sc, 150), py(sc, 56),
                px(sc, 169), py(sc, 70)
        );
        thread.curveTo(
                px(sc, 185), py(sc, 83),
                px(sc, 195), py(sc, 80),
                px(sc, 209), py(sc, 75)
        );
        thread.curveTo(
                px(sc, 220), py(sc, 71),
                px(sc, 225), py(sc, 74),
                px(sc, 228), py(sc, 76)
        );
        Graphics2D g2d = (Graphics2D) g.create();
        g2d.setColor(ballColor);
        g2d.setStroke(new BasicStroke(
                Math.max(1, sc.d(diameter * 7 / REFERENCE_SIZE)),
                BasicStroke.CAP_ROUND,
                BasicStroke.JOIN_ROUND
        ));
        g2d.draw(thread);
        g2d.dispose();
    }

    private int px(ScreenConverter sc, double value) {
        return sc.x(x + diameter * value / REFERENCE_SIZE);
    }

    private int py(ScreenConverter sc, double value) {
        return sc.y(y + diameter * value / REFERENCE_SIZE);
    }
}
