package picture;
import java.awt.Color;
import java.awt.Graphics2D;
import java.util.ArrayList;
import java.util.List;
import utils.ScreenConverter;
import utils.SizeInfo;

public class Building implements Drawable {
    private final SizeInfo size;
    private final Color buildingColor =
            new Color(17, 38, 76);
    private final Color windowColor =
            new Color(255, 229, 154);
    private final List<SizeInfo> parts = new ArrayList<>();
    private final List<SizeInfo> windows = new ArrayList<>();

    public Building(SizeInfo size) {
        this.size = size;
    }

    public void addPart(SizeInfo part) {
        parts.add(part);
    }

    public void addWindows(SizeInfo firstWindow, int count) {
        double gap = firstWindow.height() * 0.43;
        for (int i = 0; i < count; i++) {
            windows.add(SizeInfo.bySize(
                    firstWindow.left(),
                    firstWindow.top()
                            + i * (firstWindow.height() + gap),
                    firstWindow.width(),
                    firstWindow.height()
            ));
        }
    }

    @Override
    public void draw(Graphics2D g, ScreenConverter sc) {
        g.setColor(buildingColor);
        drawRectangle(g, sc, size);
        for (SizeInfo part : parts) {
            drawRectangle(g, sc, part);
        }
        g.setColor(windowColor);
        for (SizeInfo window : windows) {
            g.fillRoundRect(
                    sc.x(window.left()),
                    sc.y(window.top()),
                    sc.d(window.width()),
                    sc.d(window.height()),
                    Math.max(1, sc.d(window.width() * 0.15)),
                    Math.max(1, sc.d(window.width() * 0.15))
            );
        }
    }

    private void drawRectangle(Graphics2D g,
                               ScreenConverter sc,
                               SizeInfo rectangle) {
        g.fillRect(
                sc.x(rectangle.left()),
                sc.y(rectangle.top()),
                sc.x(rectangle.right())
                        - sc.x(rectangle.left()),
                sc.y(rectangle.bottom())
                        - sc.y(rectangle.top())
        );
    }
}
