package picture;
import java.awt.Color;
import java.awt.Graphics2D;
import java.util.ArrayList;
import java.util.List;
import utils.ScreenConverter;
import utils.SizeInfo;

public class World implements Drawable, Updatable {
    private final double width;
    private final double height;
    private final Wall wall;
    private final Floor floor;
    private final Window window;
    private final Bed bed;
    private final BedsideTable bedsideTable;
    private final Carpet carpet;
    private final TVStand tvStand;
    private final TV tv;
    private final MarioScene marioScene;
    private final GameConsole gameConsole;
    private final GameController gameController;
    private final Cable cable;
    private final FloorLamp floorLamp;
    private final WallShelf wallShelf;
    private final HangingPlant hangingPlant;
    private final MountainPicture mountainPicture;
    private final CatPicture catPicture;
    private final PlanetPoster planetPoster;
    private final Cat cat;
    private final YarnBall yarnBall;
    private final List<Book> books = new ArrayList<>();
    private final List<Book> tvBooks = new ArrayList<>();
    private final List<Book> shelfBooks = new ArrayList<>();
    private final Plant plant;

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
        this.carpet = new Carpet(
                width * 0.029,
                height * 0.838,
                width * 0.670,
                height * 0.141
        );
        this.tvStand = new TVStand(
                width * 0.032,
                height * 0.652,
                width * 0.341,
                height * 0.173
        );
        SizeInfo shelf = tvStand.getShelfSize();
        double consoleWidth = shelf.width() * 0.418;
        double consoleHeight = shelf.height() * 0.656;
        this.gameConsole = new GameConsole(
                shelf.left() + shelf.width() * 0.126,
                shelf.bottom() - consoleHeight,
                consoleWidth,
                consoleHeight
        );
        this.gameController = new GameController(
                width * 0.227,
                height * 0.875,
                width * 0.097,
                height * 0.053
        );
        this.cable = new Cable(
                gameConsole.getPortX(),
                gameConsole.getPortY(),
                gameController.getCableX(),
                gameController.getCableY(),
                width * 0.0035
        );
        double tvWidth = tvStand.getWidth() * 0.879;
        double tvHeight = tvStand.getWidth() * 0.540;
        this.tv = new TV(
                tvStand.getX() + tvStand.getWidth() * 0.061,
                tvStand.getTopY() - tvHeight,
                tvWidth,
                tvHeight
        );
        this.marioScene = new MarioScene(
                tv.getScreenSize().left(),
                tv.getScreenSize().top(),
                tv.getScreenSize().width(),
                tv.getScreenSize().height()
        );
        this.wallShelf = new WallShelf(
                width * 0.027,
                height * 0.176,
                width * 0.209,
                height * 0.052
        );
        this.window = new Window(
                width * 0.4945,
                height * 0.071,
                width * 0.4696,
                height * 0.513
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
        double tableX = bedsideTable.getX();
        double tableTop = bedsideTable.getTopY();
        double tableW = bedsideTable.getWidth();
        double bottomBookHeight = tableW * 0.086;
        double topBookHeight = tableW * 0.083;
        books.add(new Book(
                tableX + tableW * 0.165,
                tableTop - bottomBookHeight,
                tableW * 0.383,
                bottomBookHeight,
                new Color(185, 197, 248)
        ));
        books.add(new Book(
                tableX + tableW * 0.199,
                tableTop - bottomBookHeight - topBookHeight,
                tableW * 0.314,
                topBookHeight,
                new Color(43, 77, 149)
        ));
        double firstBookWidth = shelf.width() * 0.076;
        double secondBookWidth = shelf.width() * 0.081;
        double thirdBookWidth = shelf.width() * 0.076;
        double firstBookHeight = shelf.height() * 0.806;
        double secondBookHeight = shelf.height() * 0.860;
        double thirdBookHeight = shelf.height() * 0.860;
        double bookX = shelf.left() + shelf.width() * 0.701;
        tvBooks.add(new Book(
                bookX,
                shelf.bottom() - firstBookHeight,
                firstBookWidth,
                firstBookHeight,
                new Color(38, 70, 134),
                true
        ));
        tvBooks.add(new Book(
                bookX + firstBookWidth,
                shelf.bottom() - secondBookHeight,
                secondBookWidth,
                secondBookHeight,
                new Color(74, 107, 188),
                true
        ));
        tvBooks.add(new Book(
                bookX + firstBookWidth + secondBookWidth,
                shelf.bottom() - thirdBookHeight,
                thirdBookWidth,
                thirdBookHeight,
                new Color(235, 62, 67),
                true
        ));
        this.floorLamp = new FloorLamp(
                width * 0.374,
                height * 0.307,
                width * 0.114,
                height * 0.505
        );
        double shelfX = wallShelf.getX();
        double shelfTop = wallShelf.getTopY();
        double shelfW = wallShelf.getWidth();
        shelfBooks.add(new Book(
                shelfX + shelfW * 0.545,
                shelfTop - shelfW * 0.287,
                shelfW * 0.069,
                shelfW * 0.287,
                new Color(65, 110, 200),
                true,
                -16
        ));
        shelfBooks.add(new Book(
                shelfX + shelfW * 0.069,
                shelfTop - shelfW * 0.347,
                shelfW * 0.162,
                shelfW * 0.347,
                new Color(53, 85, 143),
                true
        ));
        shelfBooks.add(new Book(
                shelfX + shelfW * 0.231,
                shelfTop - shelfW * 0.413,
                shelfW * 0.132,
                shelfW * 0.413,
                new Color(106, 133, 217),
                true
        ));
        shelfBooks.add(new Book(
                shelfX + shelfW * 0.363,
                shelfTop - shelfW * 0.363,
                shelfW * 0.119,
                shelfW * 0.363,
                new Color(238, 63, 67),
                true
        ));
        this.hangingPlant = new HangingPlant(
                shelfX + shelfW * 201 / 303,
                shelfTop - shelfW * 104 / 303,
                shelfW * 140 / 303,
                shelfW * 228 / 303
        );
        this.mountainPicture = new MountainPicture(
                width * 0.0711,
                height * 0.257,
                width * 0.0573,
                height * 0.0856
        );
        this.catPicture = new CatPicture(
                width * 0.150,
                height * 0.2855,
                width * 0.054,
                height * 0.0746
        );
        this.planetPoster = new PlanetPoster(
                width * 0.291,
                height * 0.083,
                width * 0.131,
                height * 0.195
        );
        this.cat = new Cat(
                width * 0.457,
                height * 0.810,
                width * 0.156,
                height * 0.119
        );
        this.yarnBall = new YarnBall(
                width * 0.414,
                height * 0.873,
                width * 0.048
        );
        double plantWidth = tableW * 0.378;
        double plantHeight = tableW * 0.473;
        this.plant = new Plant(
                tableX + tableW * 0.601,
                tableTop - plantHeight,
                plantWidth,
                plantHeight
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
        carpet.draw(g, sc);
        floorLamp.drawLight(g, sc);
        window.draw(g, sc);
        mountainPicture.draw(g, sc);
        catPicture.draw(g, sc);
        planetPoster.draw(g, sc);
        wallShelf.draw(g, sc);
        for (Book b : shelfBooks) {
            b.draw(g, sc);
        }
        hangingPlant.draw(g, sc);
        floorLamp.draw(g, sc);
        tvStand.draw(g, sc);
        gameConsole.draw(g, sc);
        for (Book b : tvBooks) {
            b.draw(g, sc);
        }
        tv.draw(g, sc);
        if (tv.isOn()) {
            marioScene.draw(g, sc);
        }
        bedsideTable.draw(g, sc);
        for (Book b : books) {
            b.draw(g, sc);
        }
        plant.draw(g, sc);
        bed.draw(g, sc);
        cable.draw(g, sc);
        gameController.draw(g, sc);
        cat.draw(g, sc);
        yarnBall.draw(g, sc);
    }

    @Override
    public void update(double dt) {
        window.update(dt);
        if (tv.isOn()) {
            marioScene.update(dt);
        }
        cat.update(dt);
    }

    public void handleClick(int mouseX,
                            int mouseY,
                            ScreenConverter sc) {
        if (tv.containsPowerButton(mouseX, mouseY, sc)) {
            tv.toggle();
        } else if (floorLamp.containsShade(
                mouseX, mouseY, sc)) {
            floorLamp.toggle();
        }
    }
}
