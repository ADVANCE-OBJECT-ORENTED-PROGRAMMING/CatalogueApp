import javax.swing.*;

public class CatalogueApp extends JFrame {
    public CatalogueApp() {
        setupFrame();
        setVisible(true);
    }

    private void setupFrame() {
        setTitle("Simple Catalogue");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 500);
        setLocationRelativeTo(null);

    }

}
