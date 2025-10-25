import javax.swing.*;
import java.awt.*;

public class CatalogueApp extends JFrame {

    JPanel cardsPanel;
    JTextField searchField;

    public CatalogueApp() {
        setupFrame();
        createUI();
        setVisible(true);
    }

    private void setupFrame() {
        setTitle("Simple Catalogue");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 500);
        setLocationRelativeTo(null);

    }

    public void createUI() {
        JPanel searchPanel = new JPanel();
        searchField = new JTextField(20);
        searchPanel.add(new JLabel("Search:"));
        searchPanel.add(searchField);

        cardsPanel = new JPanel(new GridLayout(0, 3, 10, 10));
        cardsPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        setLayout(new BorderLayout());
        add(searchPanel, BorderLayout.NORTH);
        add(new JScrollPane(cardsPanel), BorderLayout.CENTER);

    }
}
