import java.awt.Color;
import java.awt.HeadlessException;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import picture.World;

public class MainWindow extends JFrame {
    private static final double WORLD_WIDTH = 1200;
    private static final double WORLD_HEIGHT = 900;
    private static final double WALL_HEIGHT = 720;
    private static final Color WALL_COLOR =
            new Color(44, 67, 118);
    private static final Color FLOOR_COLOR =
            new Color(178, 108, 76);
    private static final Color BASEBOARD_COLOR =
            new Color(184, 107, 71);
    private final DrawPanel panel;

    public MainWindow() throws HeadlessException {
        super("RetroRoom");
        World world = new World(
                WORLD_WIDTH,
                WORLD_HEIGHT,
                WALL_HEIGHT,
                WALL_COLOR,
                FLOOR_COLOR,
                BASEBOARD_COLOR
        );
        panel = new DrawPanel(world);
        this.add(panel);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MainWindow window = new MainWindow();
            window.setDefaultCloseOperation(
                    JFrame.DISPOSE_ON_CLOSE
            );
            window.setSize(960, 720);
            window.setLocationRelativeTo(null);
            window.setVisible(true);
        });
    }
}
