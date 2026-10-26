package picture;
import java.awt.Color;
import java.awt.Graphics2D;
import utils.ScreenConverter;
import utils.SizeInfo;

public class World implements Drawable {
    private final double width;
    private final double height;
    private final Wall wall;
    private final Floor floor;
    private final Bed bed;
    private final BedsideTable bedsideTable;

    public World(double width,
                 double height,
                 double wallHeight,
                 Color wallColor,
                 Color floorColor,
                 Color baseboardColor) {
        this.width = width;
        this.height = height;
        this.wall = new Wall(
                0,
                0,
                width,
                wallHeight,
                wallColor
        );
        this.floor = new Floor(
                0,
                wallHeight,
                width,
                height - wallHeight,
                floorColor,
                baseboardColor
        );
        this.bed = new Bed(
                width * 0.692,
                height * 0.686,
                width * 0.308,
                height * 0.286
        );
        this.bedsideTable = new BedsideTable(
                width * 0.798,
                height * 0.601,
                width * 0.180,
                height * 0.300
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
        floor.draw(g, sc);
        bedsideTable.draw(g, sc);
        bed.draw(g, sc);
    }
}
