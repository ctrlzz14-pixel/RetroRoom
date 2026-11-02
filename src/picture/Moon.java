package picture;
import java.awt.Color;
import java.awt.Graphics2D;
import utils.ScreenConverter;

public class Moon implements Drawable {
    private final double x;
    private final double y;
    private final double diameter;
    private final Color color = new Color(254, 231, 172);

    public Moon(double x, double y, double diameter) {
        this.x = x;
        this.y = y;
        this.diameter = diameter;
    }

    @Override
    public void draw(Graphics2D g, ScreenConverter sc) {
        g.setColor(color);
        g.fillOval(
                sc.x(x),
                sc.y(y),
                sc.d(diameter),
                sc.d(diameter)
        );
    }
}
