package picture;
import java.awt.Color;
import java.awt.Graphics2D;
import utils.ScreenConverter;
import utils.SizeInfo;

public class World implements Drawable {
    private final double width;
    private final double height;
    private final Wall wall;

    public World(double width,
                 double height,
                 double wallHeight,
                 Color wallColor) {
        this.width = width;
        this.height = height;
        this.wall = new Wall(
                0,
                0,
                width,
                wallHeight,
                wallColor
        );
    }

    public double getWidth() {
        return width;
    }

    public double getHeight() {
        return height;
    }

    public SizeInfo getSize() {
        return SizeInfo.bySize(
                0,
                0,
                getWidth(),
                getHeight()
        );
    }

    @Override
    public void draw(Graphics2D g, ScreenConverter sc) {
        wall.draw(g, sc);
    }
}
