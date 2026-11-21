package utils;
import picture.Updatable;
import javax.swing.AbstractAction;
import javax.swing.Timer;
import java.awt.event.ActionEvent;

public class UpdateManager {
    private final Timer t;
    private long lastTime;

    public UpdateManager(int delay, Updatable u) {
        t = new Timer(delay, new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                long currentTime = System.currentTimeMillis();
                u.update((currentTime - lastTime) * 0.001);
                lastTime = currentTime;
            }
        });
    }

    public void start() {
        lastTime = System.currentTimeMillis();
        t.start();
    }

    public void stop() {
        t.stop();
    }
}