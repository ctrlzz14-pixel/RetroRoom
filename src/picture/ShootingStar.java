package picture;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.geom.GeneralPath;
import utils.ScreenConverter;

public class ShootingStar implements Drawable {
    private final double x;
    private final double y;
    private final double tailX;
    private final double tailY;
    private final double radius;
    private final Color color = new Color(254, 234, 178);

    public ShootingStar(double x,
                        double y,
                        double tailX,
                        double tailY,
                        double radius) {
        this.x = x;
        this.y = y;
        this.tailX = tailX;
        this.tailY = tailY;
        this.radius = radius;
    }

    @Override
    public void draw(Graphics2D g, ScreenConverter sc) {
        double dx = tailX - x;
        double dy = tailY - y;
        double length = Math.sqrt(dx * dx + dy * dy);
        if (length == 0) {
            return;
        }
        double ux = dx / length;
        double uy = dy / length;
        double nx = -uy * radius;
        double ny = ux * radius;
        GeneralPath star = new GeneralPath();
        star.moveTo(
                sc.x(x + nx),
                sc.y(y + ny)
        );
        star.lineTo(
                sc.x(tailX),
                sc.y(tailY)
        );
        star.lineTo(
                sc.x(x - nx),
                sc.y(y - ny)
        );
        star.curveTo(
                sc.x(x - nx - ux * radius * 4 / 3),
                sc.y(y - ny - uy * radius * 4 / 3),
                sc.x(x + nx - ux * radius * 4 / 3),
                sc.y(y + ny - uy * radius * 4 / 3),
                sc.x(x + nx),
                sc.y(y + ny)
        );
        star.closePath();
        g.setColor(color);
        g.fill(star);
    }
}
