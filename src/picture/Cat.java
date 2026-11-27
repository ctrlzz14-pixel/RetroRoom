package picture;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.geom.GeneralPath;
import utils.ScreenConverter;

public class Cat implements Drawable, Updatable {
    private final double x;
    private final double y;
    private final double w;
    private final double h;
    private static final double REFERENCE_WIDTH = 450;
    private static final double REFERENCE_HEIGHT = 260;
    private final Color bodyColor =
            new Color(28, 37, 64);
    private final Color detailColor =
            new Color(65, 75, 102);
    private final Color faceColor =
            new Color(100, 112, 141);
    private double breathPhase = 0;
    private double breathOffset = 0;
    private final double breathPeriod = 3.0;
    private final double breathAmplitude = 16.0;

    public Cat(double x, double y, double w, double h) {
        this.x = x;
        this.y = y;
        this.w = w;
        this.h = h;
    }

    @Override
    public void draw(Graphics2D g, ScreenConverter sc) {
        drawBody(g, sc);
        drawHead(g, sc);
        drawPaws(g, sc);
        drawTail(g, sc);
        drawEyes(g, sc);
        drawNose(g, sc);
    }

    private void drawBody(Graphics2D g,
                          ScreenConverter sc) {
        GeneralPath body = new GeneralPath();
        body.moveTo(
                px(sc, 154),
                py(sc, 71)
        );
        body.curveTo(
                px(sc, 215),
                py(sc, 17 - breathOffset),
                px(sc, 300),
                py(sc, 11 - breathOffset),
                px(sc, 362),
                py(sc, 47 - breathOffset * 0.65)
        );
        body.curveTo(
                px(sc, 426),
                py(sc, 79 - breathOffset * 0.4),
                px(sc, 450),
                py(sc, 126),
                px(sc, 449),
                py(sc, 177)
        );
        body.curveTo(
                px(sc, 449), py(sc, 226),
                px(sc, 421), py(sc, 257),
                px(sc, 361), py(sc, 257)
        );
        body.lineTo(
                px(sc, 242),
                py(sc, 257)
        );
        body.quadTo(
                px(sc, 210), py(sc, 257),
                px(sc, 203), py(sc, 232)
        );
        body.lineTo(
                px(sc, 103),
                py(sc, 232)
        );
        body.curveTo(
                px(sc, 82), py(sc, 233),
                px(sc, 55), py(sc, 227),
                px(sc, 27), py(sc, 225)
        );
        body.quadTo(
                px(sc, 3), py(sc, 225),
                px(sc, 4), py(sc, 208)
        );
        body.quadTo(
                px(sc, 8), py(sc, 190),
                px(sc, 44), py(sc, 179)
        );
        body.lineTo(
                px(sc, 127),
                py(sc, 139)
        );
        body.closePath();
        g.setColor(bodyColor);
        g.fill(body);
    }

    private void drawHead(Graphics2D g,
                          ScreenConverter sc) {
        GeneralPath head = new GeneralPath();
        head.moveTo(
                px(sc, 12),
                py(sc, 82)
        );
        head.curveTo(
                px(sc, 8), py(sc, 62),
                px(sc, 4), py(sc, 30),
                px(sc, 9), py(sc, 18)
        );
        head.quadTo(
                px(sc, 12), py(sc, 11),
                px(sc, 20), py(sc, 17)
        );
        head.lineTo(
                px(sc, 61),
                py(sc, 44)
        );
        head.quadTo(
                px(sc, 85), py(sc, 37),
                px(sc, 112), py(sc, 40)
        );
        head.lineTo(
                px(sc, 138),
                py(sc, 6)
        );
        head.quadTo(
                px(sc, 148), py(sc, -7),
                px(sc, 155), py(sc, 9)
        );
        head.lineTo(
                px(sc, 176),
                py(sc, 57)
        );
        head.curveTo(
                px(sc, 193), py(sc, 77),
                px(sc, 203), py(sc, 104),
                px(sc, 190), py(sc, 137)
        );
        head.curveTo(
                px(sc, 175), py(sc, 177),
                px(sc, 130), py(sc, 188),
                px(sc, 85), py(sc, 187)
        );
        head.curveTo(
                px(sc, 36), py(sc, 187),
                px(sc, 1), py(sc, 159),
                px(sc, 0), py(sc, 124)
        );
        head.quadTo(
                px(sc, -1), py(sc, 103),
                px(sc, 12), py(sc, 82)
        );
        head.closePath();
        g.setColor(bodyColor);
        g.fill(head);
    }

    private void drawPaws(Graphics2D g,
                          ScreenConverter sc) {
        GeneralPath paw = new GeneralPath();
        paw.moveTo(
                px(sc, 120),
                py(sc, 178)
        );
        paw.curveTo(
                px(sc, 91), py(sc, 184),
                px(sc, 58), py(sc, 193),
                px(sc, 56), py(sc, 216)
        );
        paw.curveTo(
                px(sc, 54), py(sc, 235),
                px(sc, 77), py(sc, 241),
                px(sc, 100), py(sc, 235)
        );
        paw.lineTo(
                px(sc, 233),
                py(sc, 231)
        );
        paw.lineTo(
                px(sc, 233),
                py(sc, 181)
        );
        paw.closePath();
        g.setColor(bodyColor);
        g.fill(paw);
        GeneralPath contour = new GeneralPath();
        contour.moveTo(
                px(sc, 56),
                py(sc, 216)
        );
        contour.curveTo(
                px(sc, 55), py(sc, 190),
                px(sc, 87), py(sc, 181),
                px(sc, 126), py(sc, 177)
        );
        contour.curveTo(
                px(sc, 104), py(sc, 188),
                px(sc, 65), py(sc, 192),
                px(sc, 56), py(sc, 216)
        );
        contour.closePath();
        g.setColor(detailColor);
        g.fill(contour);
    }

    private void drawTail(Graphics2D g,
                          ScreenConverter sc) {
        GeneralPath tail = new GeneralPath();
        tail.moveTo(
                px(sc, 203),
                py(sc, 235)
        );
        tail.curveTo(
                px(sc, 197), py(sc, 204),
                px(sc, 226), py(sc, 190),
                px(sc, 257), py(sc, 191)
        );
        tail.curveTo(
                px(sc, 278), py(sc, 191),
                px(sc, 298), py(sc, 195),
                px(sc, 312), py(sc, 202)
        );
        tail.curveTo(
                px(sc, 269), py(sc, 199),
                px(sc, 214), py(sc, 197),
                px(sc, 203), py(sc, 235)
        );
        tail.closePath();
        g.setColor(detailColor);
        g.fill(tail);
    }

    private void drawEyes(Graphics2D g,
                          ScreenConverter sc) {
        Graphics2D g2d = (Graphics2D) g.create();
        g2d.setColor(faceColor);
        g2d.setStroke(new BasicStroke(
                Math.max(1, sc.d(w * 9 / REFERENCE_WIDTH)),
                BasicStroke.CAP_ROUND,
                BasicStroke.JOIN_ROUND
        ));
        GeneralPath eyes = new GeneralPath();
        eyes.moveTo(
                px(sc, 28),
                py(sc, 124)
        );
        eyes.quadTo(
                px(sc, 44), py(sc, 143),
                px(sc, 59), py(sc, 122)
        );
        eyes.moveTo(
                px(sc, 95),
                py(sc, 120)
        );
        eyes.quadTo(
                px(sc, 111), py(sc, 138),
                px(sc, 127), py(sc, 113)
        );
        g2d.draw(eyes);
        g2d.dispose();
    }

    private void drawNose(Graphics2D g,
                          ScreenConverter sc) {
        GeneralPath nose = new GeneralPath();
        nose.moveTo(
                px(sc, 63),
                py(sc, 150)
        );
        nose.quadTo(
                px(sc, 75), py(sc, 134),
                px(sc, 88), py(sc, 149)
        );
        nose.quadTo(
                px(sc, 96), py(sc, 160),
                px(sc, 83), py(sc, 159)
        );
        nose.lineTo(
                px(sc, 76),
                py(sc, 156)
        );
        nose.quadTo(
                px(sc, 64), py(sc, 164),
                px(sc, 62), py(sc, 155)
        );
        nose.closePath();
        g.setColor(faceColor);
        g.fill(nose);
    }

    private int px(ScreenConverter sc, double value) {
        return sc.x(x + w * value / REFERENCE_WIDTH);
    }

    private int py(ScreenConverter sc, double value) {
        return sc.y(y + h * value / REFERENCE_HEIGHT);
    }

    @Override
    public void update(double dt) {
        breathPhase += 2 * Math.PI * dt / breathPeriod;
        breathPhase %= 2 * Math.PI;
        breathOffset = breathAmplitude
                * (1 - Math.cos(breathPhase)) / 2;
    }
}
