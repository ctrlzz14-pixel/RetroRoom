import java.awt.Color;
import java.awt.HeadlessException;
import javax.swing.JFrame;
import picture.World;

public class MainWindow extends JFrame {
    private static final double WORLD_WIDTH = 1200;
    private static final double WORLD_HEIGHT = 900;
    private static final double WALL_HEIGHT = 540;
    private static final Color WALL_COLOR = new Color(44, 67, 118);
    private final DrawPanel panel;

    public MainWindow() throws HeadlessException {
        super("RetroRoom");
        World world = new World(
                WORLD_WIDTH,
                WORLD_HEIGHT,
                WALL_HEIGHT,
                WALL_COLOR
        );
        panel = new DrawPanel(world);
        this.add(panel);
    }
}
