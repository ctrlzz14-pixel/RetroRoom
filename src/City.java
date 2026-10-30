package picture;
import java.awt.Graphics2D;
import java.util.ArrayList;
import java.util.List;
import utils.ScreenConverter;
import utils.SizeInfo;

public class City implements Drawable {
    private final SizeInfo size;
    private final List<Building> buildings =
            new ArrayList<>();
    private static final double REFERENCE_WIDTH = 501;
    private static final double REFERENCE_HEIGHT = 405;

    public City(SizeInfo size) {
        this.size = size;
        createBuildings();
    }

    private void createBuildings() {
        Building b1 = addBuilding(0, 256, 82);
        b1.addPart(rect(34, 230, 28, 26));
        b1.addPart(rect(46, 205, 5, 25));
        b1.addWindows(
                rect(42, 279, 14, 20),
                2
        );
        addBuilding(82, 308, 18);
        Building b2 = addBuilding(100, 297, 28);
        b2.addWindows(
                rect(111, 333, 13, 20),
                2
        );
        Building b3 = addBuilding(128, 256, 65);
        b3.addPart(rect(157, 236, 5, 20));
        b3.addWindows(
                rect(162, 277, 13, 20),
                1
        );
        addBuilding(193, 327, 19);
        Building b4 = addBuilding(212, 297, 103);
        b4.addPart(rect(273, 276, 25, 21));
        b4.addPart(rect(284, 254, 5, 22));
        b4.addWindows(
                rect(277, 317, 13, 20),
                2
        );
        addBuilding(315, 328, 25);
        addBuilding(340, 347, 15);
        addBuilding(355, 295, 19);
        Building b5 = addBuilding(374, 268, 48);
        b5.addPart(rect(396, 255, 4, 13));
        b5.addWindows(
                rect(385, 308, 13, 20),
                2
        );
        addBuilding(422, 317, 25);
        Building b6 = addBuilding(447, 246, 54);
        b6.addPart(rect(465, 223, 5, 23));
        b6.addWindows(
                rect(469, 267, 13, 20),
                2
        );
    }

    private Building addBuilding(double x,
                                 double y,
                                 double w) {
        Building building = new Building(
                rect(
                        x,
                        y,
                        w,
                        REFERENCE_HEIGHT - y
                )
        );
        buildings.add(building);
        return building;
    }

    private SizeInfo rect(double x, double y,
                          double w, double h) {
        return SizeInfo.bySize(
                size.left()
                        + size.width() * x / REFERENCE_WIDTH,
                size.top()
                        + size.height() * y / REFERENCE_HEIGHT,
                size.width() * w / REFERENCE_WIDTH,
                size.height() * h / REFERENCE_HEIGHT
        );
    }

    @Override
    public void draw(Graphics2D g, ScreenConverter sc) {
        for (Building b : buildings) {
            b.draw(g, sc);
        }
    }
}
