package picture;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.geom.GeneralPath;
import utils.ScreenConverter;
import utils.SizeInfo;

public class ShootingStar implements Drawable, Updatable {
    private final double x;
    private final double y;
    private final double tailX;
    private final double tailY;
    private final double radius;
    private final Color color = new Color(254, 234, 178);
    private double directionX;
    private double directionY;
    private double distance = 0;
    private double startDistance;
    private double endDistance;
    private double speed;
    private double pause = 0;
    private boolean animationReady = false;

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

    private void drawStar(Graphics2D g, ScreenConverter sc) {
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

    @Override
    public void draw(Graphics2D g, ScreenConverter sc) {
        if (pause > 0) {
            return;
        }
        Graphics2D g2d = (Graphics2D) g.create();
        double offsetX = directionX * distance;
        double offsetY = directionY * distance;
        g2d.translate(
                sc.x(x + offsetX) - sc.x(x),
                sc.y(y + offsetY) - sc.y(y)
        );
        drawStar(g2d, sc);
        g2d.dispose();
    }

    public void configureFlight(SizeInfo bounds) {
        double dx = x - tailX;
        double dy = y - tailY;
        double length = Math.hypot(dx, dy);
        if (length == 0) {
            return;
        }
        directionX = dx / length;
        directionY = dy / length;
        speed = bounds.width()
                * (0.30 + Math.random() * 0.15);
        startDistance = -getExitDistance(
                bounds, -directionX, -directionY
        );
        endDistance = getExitDistance(
                bounds, directionX, directionY
        );
        animationReady = true;
    }

    private double getExitDistance(SizeInfo bounds,
                                   double dx,
                                   double dy) {
        double distanceX = Double.POSITIVE_INFINITY;
        double distanceY = Double.POSITIVE_INFINITY;
        if (dx > 0) {
            distanceX = (
                    bounds.right()
                            - Math.min(x, tailX)
                            + radius
            ) / dx;
        } else if (dx < 0) {
            distanceX = (
                    Math.max(x, tailX)
                            + radius
                            - bounds.left()
            ) / -dx;
        }
        if (dy > 0) {
            distanceY = (
                    bounds.bottom()
                            - Math.min(y, tailY)
                            + radius
            ) / dy;
        } else if (dy < 0) {
            distanceY = (
                    Math.max(y, tailY)
                            + radius
                            - bounds.top()
            ) / -dy;
        }
        return Math.min(distanceX, distanceY);
    }

    @Override
    public void update(double dt) {
        if (!animationReady) {
            return;
        }
        if (pause > 0) {
            pause -= dt;
            return;
        }
        distance += speed * dt;
        if (distance >= endDistance) {
            distance = startDistance;
            pause = 1.5 + Math.random() * 4.0;
        }
    }
}
