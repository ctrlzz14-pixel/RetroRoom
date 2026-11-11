package picture;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.geom.GeneralPath;
import utils.ScreenConverter;

public class HangingPlant implements Drawable {
    private final double x;
    private final double y;
    private final double w;
    private final double h;
    private static final double REFERENCE_WIDTH = 140;
    private static final double REFERENCE_HEIGHT = 228;
    private final Color potColor =
            new Color(205, 119, 75);
    private final Color leafColor =
            new Color(82, 154, 71);
    private final Color stemColor =
            new Color(47, 100, 71);

    public HangingPlant(double x, double y,
                        double w, double h) {
        this.x = x;
        this.y = y;
        this.w = w;
        this.h = h;
    }

    @Override
    public void draw(Graphics2D g, ScreenConverter sc) {
        drawStem(g, sc);
        drawLeftLeaf(g, sc);
        drawTopLeaf(g, sc);
        drawRightLeaf(g, sc);
        for (int i = 0; i < 2; i++) {
            drawHeartLeaf(g, sc, 99 + i * 68);
        }
        drawPot(g, sc);
    }

    private void drawStem(Graphics2D g,
                          ScreenConverter sc) {
        GeneralPath stem = new GeneralPath();
        stem.moveTo(
                px(sc, 49),
                py(sc, 58)
        );
        stem.curveTo(
                px(sc, 44), py(sc, 37),
                px(sc, 75), py(sc, 13),
                px(sc, 83), py(sc, 11)
        );
        stem.curveTo(
                px(sc, 106), py(sc, 12),
                px(sc, 104), py(sc, 48),
                px(sc, 109), py(sc, 78)
        );
        stem.curveTo(
                px(sc, 115), py(sc, 117),
                px(sc, 111), py(sc, 164),
                px(sc, 112), py(sc, 202)
        );
        Graphics2D g2d = (Graphics2D) g.create();
        g2d.setColor(stemColor);
        g2d.setStroke(new BasicStroke(
                Math.max(1, sc.d(w * 0.032)),
                BasicStroke.CAP_ROUND,
                BasicStroke.JOIN_ROUND
        ));
        g2d.draw(stem);
        g2d.dispose();
    }

    private void drawLeftLeaf(Graphics2D g,
                              ScreenConverter sc) {
        g.setColor(leafColor);
        GeneralPath leaf = new GeneralPath();
        leaf.moveTo(
                px(sc, 49),
                py(sc, 52)
        );
        leaf.curveTo(
                px(sc, 18), py(sc, 60),
                px(sc, -5), py(sc, 37),
                px(sc, 1), py(sc, 14)
        );
        leaf.curveTo(
                px(sc, 19), py(sc, 0),
                px(sc, 48), py(sc, 17),
                px(sc, 49), py(sc, 52)
        );
        leaf.closePath();
        g.fill(leaf);
    }

    private void drawTopLeaf(Graphics2D g,
                             ScreenConverter sc) {
        g.setColor(leafColor);
        GeneralPath leaf = new GeneralPath();
        leaf.moveTo(
                px(sc, 47),
                py(sc, 48)
        );
        leaf.curveTo(
                px(sc, 42), py(sc, 11),
                px(sc, 67), py(sc, -12),
                px(sc, 97), py(sc, 7)
        );
        leaf.curveTo(
                px(sc, 106), py(sc, 34),
                px(sc, 82), py(sc, 40),
                px(sc, 61), py(sc, 39)
        );
        leaf.quadTo(
                px(sc, 51), py(sc, 39),
                px(sc, 51), py(sc, 54)
        );
        leaf.closePath();
        g.fill(leaf);
    }

    private void drawRightLeaf(Graphics2D g,
                               ScreenConverter sc) {
        g.setColor(leafColor);
        GeneralPath leaf = new GeneralPath();
        leaf.moveTo(
                px(sc, 87),
                py(sc, 42)
        );
        leaf.curveTo(
                px(sc, 117), py(sc, 15),
                px(sc, 145), py(sc, 47),
                px(sc, 130), py(sc, 82)
        );
        leaf.curveTo(
                px(sc, 108), py(sc, 82),
                px(sc, 78), py(sc, 66),
                px(sc, 87), py(sc, 42)
        );
        leaf.closePath();
        g.fill(leaf);
    }

    private void drawHeartLeaf(Graphics2D g,
                               ScreenConverter sc,
                               double leafY) {
        g.setColor(leafColor);
        GeneralPath leaf = new GeneralPath();
        leaf.moveTo(
                px(sc, 112),
                py(sc, leafY + 10)
        );
        leaf.curveTo(
                px(sc, 91), py(sc, leafY - 14),
                px(sc, 73), py(sc, leafY + 13),
                px(sc, 92), py(sc, leafY + 33)
        );
        leaf.curveTo(
                px(sc, 104), py(sc, leafY + 46),
                px(sc, 110), py(sc, leafY + 54),
                px(sc, 112), py(sc, leafY + 61)
        );
        leaf.curveTo(
                px(sc, 115), py(sc, leafY + 53),
                px(sc, 120), py(sc, leafY + 45),
                px(sc, 132), py(sc, leafY + 32)
        );
        leaf.curveTo(
                px(sc, 151), py(sc, leafY + 11),
                px(sc, 132), py(sc, leafY - 14),
                px(sc, 112), py(sc, leafY + 10)
        );
        leaf.closePath();
        g.fill(leaf);
    }

    private void drawPot(Graphics2D g,
                         ScreenConverter sc) {
        g.setColor(potColor);
        GeneralPath pot = new GeneralPath();
        pot.moveTo(
                px(sc, 15),
                py(sc, 57)
        );
        pot.quadTo(
                px(sc, 14), py(sc, 53),
                px(sc, 19), py(sc, 53)
        );
        pot.lineTo(
                px(sc, 80),
                py(sc, 53)
        );
        pot.quadTo(
                px(sc, 85), py(sc, 53),
                px(sc, 84), py(sc, 58)
        );
        pot.lineTo(
                px(sc, 73),
                py(sc, 104)
        );
        pot.lineTo(
                px(sc, 26),
                py(sc, 104)
        );
        pot.closePath();
        g.fill(pot);
    }

    private int px(ScreenConverter sc, double value) {
        return sc.x(x + w * value / REFERENCE_WIDTH);
    }

    private int py(ScreenConverter sc, double value) {
        return sc.y(y + h * value / REFERENCE_HEIGHT);
    }
}
