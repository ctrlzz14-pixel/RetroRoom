package picture;
import java.awt.Color;
import java.awt.Graphics2D;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import utils.ScreenConverter;
import utils.SizeInfo;

public class Window implements Drawable, Updatable {
    private final double x;
    private final double y;
    private final double w;
    private final double h;
    private final Color frameColor =
            new Color(79, 106, 167);
    private final Color glassColor =
            new Color(12, 52, 120);
    private final City city;
    private final Moon moon;
    private final List<Star> stars = new ArrayList<>();
    private final List<ShootingStar> shootingStars =
            new ArrayList<>();
    private static final Random rnd = new Random();
    private static final double REFERENCE_WIDTH = 501;
    private static final double REFERENCE_HEIGHT = 405;

    public Window(double x, double y, double w, double h) {
        this.x = x;
        this.y = y;
        this.w = w;
        this.h = h;
        SizeInfo glass = getGlassSize();
        this.city = new City(glass);
        this.moon = new Moon(
                glass.left() + glass.width() * 0.717,
                glass.top() + glass.height() * 0.074,
                glass.width() * 0.180
        );
        generateStars();
        createShootingStars();
        for (ShootingStar s : shootingStars) {
            s.configureFlight(getGlassSize());
        }
    }

    private void generateStars() {
        stars.clear();
        addStar(48, 33, 14, true);
        addStar(187, 157, 14, true);
        addStar(290, 55, 13, true);
        addStar(439, 186, 14, true);
        double[][] positions = {
                {133, 28, 2.7},
                {91, 52, 2.7},
                {194, 34, 2.8},
                {32, 94, 2.6},
                {195, 100, 1.8},
                {52, 142, 2.5},
                {96, 171, 2.7},
                {32, 187, 1.4},
                {140, 201, 2.6},
                {272, 24, 1.2},
                {318, 27, 1.0},
                {469, 33, 2.6},
                {283, 122, 2.6},
                {330, 125, 2.4},
                {467, 144, 2.8},
                {399, 171, 1.7},
                {278, 214, 2.6},
                {375, 225, 2.7},
                {316, 247, 2.5}
        };
        for (double[] position : positions) {
            double starX = position[0]
                    + rnd.nextDouble() * 6 - 3;
            double starY = position[1]
                    + rnd.nextDouble() * 6 - 3;
            double radius = position[2]
                    * (0.9 + rnd.nextDouble() * 0.2);
            addStar(starX, starY, radius, false);
        }
    }

    private void addStar(double starX,
                         double starY,
                         double radius,
                         boolean large) {
        SizeInfo glass = getGlassSize();
        stars.add(new Star(
                glass.left()
                        + glass.width() * starX
                        / REFERENCE_WIDTH,
                glass.top()
                        + glass.height() * starY
                        / REFERENCE_HEIGHT,
                glass.width() * radius
                        / REFERENCE_WIDTH,
                large
        ));
    }

    private void createShootingStars() {
        shootingStars.clear();
        addShootingStar(
                92, 121,
                175, 60,
                4.2
        );
        addShootingStar(
                304, 192,
                372, 140,
                3.8
        );
    }

    private void addShootingStar(double starX,
                                 double starY,
                                 double tailX,
                                 double tailY,
                                 double radius) {
        SizeInfo glass = getGlassSize();
        shootingStars.add(new ShootingStar(
                glass.left()
                        + glass.width() * starX
                        / REFERENCE_WIDTH,
                glass.top()
                        + glass.height() * starY
                        / REFERENCE_HEIGHT,
                glass.left()
                        + glass.width() * tailX
                        / REFERENCE_WIDTH,
                glass.top()
                        + glass.height() * tailY
                        / REFERENCE_HEIGHT,
                glass.width() * radius
                        / REFERENCE_WIDTH
        ));
    }

    @Override
    public void draw(Graphics2D g, ScreenConverter sc) {
        drawFrame(g, sc);
        drawGlass(g, sc);
        drawView(g, sc);
        drawDivider(g, sc);
    }

    private void drawFrame(Graphics2D g,
                           ScreenConverter sc) {
        g.setColor(frameColor);
        g.fillRect(
                sc.x(x),
                sc.y(y),
                sc.d(w),
                sc.d(h)
        );
    }

    private void drawGlass(Graphics2D g,
                           ScreenConverter sc) {
        SizeInfo glass = getGlassSize();
        g.setColor(glassColor);
        g.fillRect(
                sc.x(glass.left()),
                sc.y(glass.top()),
                sc.x(glass.right()) - sc.x(glass.left()),
                sc.y(glass.bottom()) - sc.y(glass.top())
        );
    }

    private void drawView(Graphics2D g,
                          ScreenConverter sc) {
        SizeInfo glass = getGlassSize();
        Graphics2D g2d = (Graphics2D) g.create();
        g2d.clipRect(
                sc.x(glass.left()),
                sc.y(glass.top()),
                sc.x(glass.right()) - sc.x(glass.left()),
                sc.y(glass.bottom()) - sc.y(glass.top())
        );
        for (Star s : stars) {
            s.draw(g2d, sc);
        }
        for (ShootingStar s : shootingStars) {
            s.draw(g2d, sc);
        }
        moon.draw(g2d, sc);
        city.draw(g2d, sc);
        g2d.dispose();
    }

    private void drawDivider(Graphics2D g,
                             ScreenConverter sc) {
        double dividerX = x + w * 0.459;
        double dividerWidth = w * 0.034;
        SizeInfo glass = getGlassSize();
        g.setColor(frameColor);
        g.fillRect(
                sc.x(dividerX),
                sc.y(glass.top()),
                sc.d(dividerWidth),
                sc.y(glass.bottom()) - sc.y(glass.top())
        );
    }

    public SizeInfo getGlassSize() {
        double frameWidth = w * 0.038;
        return SizeInfo.bySize(
                x + frameWidth,
                y + frameWidth,
                w - 2 * frameWidth,
                h - 2 * frameWidth
        );
    }

    @Override
    public void update(double dt) {
        for (Star s : stars) {
            s.update(dt);
        }
        for (ShootingStar s : shootingStars) {
            s.update(dt);
        }
    }
}
