package picture;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.geom.GeneralPath;
import utils.ScreenConverter;

public class Cable implements Drawable {
    private final double startX;
    private final double startY;
    private final double endX;
    private final double endY;
    private final double thickness;
    private final Color color =
            new Color(28, 40, 66);

    public Cable(double startX, double startY,
                 double endX, double endY,
                 double thickness) {
        this.startX = startX;
        this.startY = startY;
        this.endX = endX;
        this.endY = endY;
        this.thickness = thickness;
    }

    @Override
    public void draw(Graphics2D g, ScreenConverter sc) {
        double dy = endY - startY;
        GeneralPath cable = new GeneralPath();
        cable.moveTo(
                sc.x(startX),
                sc.y(startY)
        );
        cable.curveTo(
                sc.x(startX + dy * 0.15),
                sc.y(startY + dy * 0.20),
                sc.x(startX + dy * 0.14),
                sc.y(startY + dy * 0.42),
                sc.x(startX - dy * 0.02),
                sc.y(startY + dy * 0.64)
        );
        cable.curveTo(
                sc.x(startX - dy * 0.22),
                sc.y(startY + dy * 0.91),
                sc.x(endX - dy * 0.25),
                sc.y(endY),
                sc.x(endX),
                sc.y(endY)
        );
        Graphics2D g2d = (Graphics2D) g.create();
        g2d.setColor(color);
        g2d.setStroke(new BasicStroke(
                Math.max(1, sc.d(thickness)),
                BasicStroke.CAP_ROUND,
                BasicStroke.JOIN_ROUND
        ));
        g2d.draw(cable);
        g2d.dispose();
    }
}
