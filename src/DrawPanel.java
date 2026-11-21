import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.JPanel;
import picture.World;
import utils.ScreenConverter;
import utils.ScreenConverterSimpleImpl;
import utils.SizeInfo;
import picture.Updatable;
import utils.UpdateManager;

public class DrawPanel extends JPanel {
    private static final Color BACKGROUND_COLOR = new Color(20, 20, 28);
    private final World world;
    private final UpdateManager um;

    public DrawPanel(World world) {
        this.world = world;
        this.setBackground(BACKGROUND_COLOR);
        um = new UpdateManager(40, new Updatable() {
            @Override
            public void update(double dt) {
                world.update(dt);
                repaint();
            }
        });
    }

    @Override
    protected void paintComponent(Graphics gr) {
        super.paintComponent(gr);
        if (getWidth() <= 0 || getHeight() <= 0) {
            return;
        }
        Graphics2D g = (Graphics2D) gr.create();
        try {
            g.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON
            );
            ScreenConverter sc =
                    new ScreenConverterSimpleImpl(
                            world.getWidth(),
                            world.getHeight(),
                            getWidth(),
                            getHeight()
                    );
            SizeInfo size = world.getSize();
            g.clipRect(
                    sc.x(size.left()),
                    sc.y(size.top()),
                    sc.x(size.right()) - sc.x(size.left()),
                    sc.y(size.bottom()) - sc.y(size.top())
            );
            world.draw(g, sc);
        } finally {
            g.dispose();
        }
    }

    @Override
    public void addNotify() {
        super.addNotify();
        um.start();
    }

    @Override
    public void removeNotify() {
        um.stop();
        super.removeNotify();
    }
}
