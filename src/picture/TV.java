package picture;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.geom.GeneralPath;
import utils.ScreenConverter;
import utils.SizeInfo;

public class TV implements Drawable {
    private final double x;
    private final double y;
    private final double w;
    private final double h;
    private final Color sideColor =
            new Color(27, 37, 64);
    private final Color bodyColor =
            new Color(35, 48, 80);
    private final Color screenColor =
            new Color(63, 149, 254);
    private final Color buttonColor =
            new Color(187, 178, 207);
    private final Color speakerColor =
            new Color(24, 34, 60);

    public TV(double x, double y, double w, double h) {
        this.x = x;
        this.y = y;
        this.w = w;
        this.h = h;
    }

    @Override
    public void draw(Graphics2D g, ScreenConverter sc) {
        drawSide(g, sc);
        drawBody(g, sc);
        drawScreen(g, sc);
        drawButtons(g, sc);
        drawSpeaker(g, sc);
    }

    private void drawSide(Graphics2D g, ScreenConverter sc) {
        g.setColor(sideColor);
        GeneralPath side = new GeneralPath();
        side.moveTo(
                sc.x(x + w * 0.14),
                sc.y(y)
        );
        side.lineTo(
                sc.x(x + w * 0.30),
                sc.y(y)
        );
        side.lineTo(
                sc.x(x + w * 0.30),
                sc.y(y + h)
        );
        side.lineTo(
                sc.x(x + w * 0.06),
                sc.y(y + h)
        );
        side.quadTo(
                sc.x(x),
                sc.y(y + h),
                sc.x(x),
                sc.y(y + h * 0.88)
        );
        side.lineTo(
                sc.x(x),
                sc.y(y + h * 0.15)
        );
        side.curveTo(
                sc.x(x),
                sc.y(y + h * 0.05),
                sc.x(x + w * 0.08),
                sc.y(y),
                sc.x(x + w * 0.14),
                sc.y(y)
        );
        side.closePath();
        g.fill(side);
    }

    private void drawBody(Graphics2D g, ScreenConverter sc) {
        g.setColor(bodyColor);
        g.fillRoundRect(
                sc.x(x + w * 0.081),
                sc.y(y),
                sc.d(w * 0.919),
                sc.d(h),
                sc.d(w * 0.105),
                sc.d(w * 0.105)
        );
    }

    private void drawScreen(Graphics2D g, ScreenConverter sc) {
        SizeInfo screen = getScreenSize();
        g.setColor(screenColor);
        g.fillRoundRect(
                sc.x(screen.left()),
                sc.y(screen.top()),
                sc.d(screen.width()),
                sc.d(screen.height()),
                sc.d(w * 0.074),
                sc.d(w * 0.074)
        );
    }

    private void drawButtons(Graphics2D g, ScreenConverter sc) {
        double diameter = w * 0.062;
        double buttonX = x + w * 0.899 - diameter / 2;
        g.setColor(buttonColor);
        for (int i = 0; i < 2; i++) {
            double buttonY = y + h * 0.184
                    + i * h * 0.157
                    - diameter / 2;
            g.fillOval(
                    sc.x(buttonX),
                    sc.y(buttonY),
                    sc.d(diameter),
                    sc.d(diameter)
            );
        }
    }

    private void drawSpeaker(Graphics2D g, ScreenConverter sc) {
        double speakerX = x + w * 0.846;
        double speakerY = y + h * 0.502;
        double lineWidth = w * 0.099;
        double lineHeight = h * 0.026;
        double gap = h * 0.053;
        g.setColor(speakerColor);
        for (int i = 0; i < 5; i++) {
            g.fillRoundRect(
                    sc.x(speakerX),
                    sc.y(speakerY
                            + i * (lineHeight + gap)),
                    sc.d(lineWidth),
                    sc.d(lineHeight),
                    sc.d(lineHeight),
                    sc.d(lineHeight)
            );
        }
    }

    public SizeInfo getScreenSize() {
        return SizeInfo.bySize(
                x + w * 0.166,
                y + h * 0.109,
                w * 0.620,
                h * 0.786
        );
    }
}
