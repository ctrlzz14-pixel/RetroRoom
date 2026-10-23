import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MainWindow window = new MainWindow();
            window.setDefaultCloseOperation(
                    javax.swing.JFrame.DISPOSE_ON_CLOSE
            );
            window.setSize(960, 720);
            window.setLocationRelativeTo(null);
            window.setVisible(true);
        });
    }
}
