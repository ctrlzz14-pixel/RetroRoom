package picture;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.geom.GeneralPath;
import utils.ScreenConverter;
import utils.SizeInfo;
import java.awt.geom.Ellipse2D;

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
    private boolean on = true;
    private final Color offScreenColor =
            new Color(19, 28, 48);
    private final Color offButtonColor =
            new Color(119, 117, 142);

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

    private void drawScreen(Graphics2D g,
                            ScreenConverter sc) {
        SizeInfo screen = getScreenSize();
        g.setColor(on ? screenColor : offScreenColor);
        g.fillRoundRect(
                sc.x(screen.left()),
                sc.y(screen.top()),
                sc.d(screen.width()),
                sc.d(screen.height()),
                sc.d(w * 0.074),
                sc.d(w * 0.074)
        );
    }

    private SizeInfo getButtonSize(int index) {
        double diameter = w * 0.062;
        double buttonX = x + w * 0.899
                - diameter / 2;
        double buttonY = y + h * 0.184
                + index * h * 0.157
                - diameter / 2;
        return SizeInfo.bySize(
                buttonX,
                buttonY,
                diameter,
                diameter
        );
    }

    private void drawButtons(Graphics2D g,
                             ScreenConverter sc) {
        for (int i = 0; i < 2; i++) {
            SizeInfo button = getButtonSize(i);
            if (i == 0 && !on) {
                g.setColor(offButtonColor);
            } else {
                g.setColor(buttonColor);
            }
            g.fillOval(
                    sc.x(button.left()),
                    sc.y(button.top()),
                    sc.d(button.width()),
                    sc.d(button.height())
            );
        }
    }

    public boolean containsPowerButton(
            int mouseX,
            int mouseY,
            ScreenConverter sc) {
        SizeInfo button = getButtonSize(0);
        Ellipse2D powerButton = new Ellipse2D.Double(
                sc.x(button.left()),
                sc.y(button.top()),
                sc.d(button.width()),
                sc.d(button.height())
        );
        return powerButton.contains(mouseX, mouseY);
    }

    public boolean isOn() {
        return on;
    }

    public void toggle() {
        on = !on;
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
