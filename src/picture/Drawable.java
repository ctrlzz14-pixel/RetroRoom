package picture;
import java.awt.Graphics2D;
import utils.ScreenConverter;

public interface Drawable {
    void draw(Graphics2D g, ScreenConverter sc);
}
