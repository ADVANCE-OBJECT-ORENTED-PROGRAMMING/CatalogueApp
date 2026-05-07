import javax.swing.*;
import javax.swing.event.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CatalogueApp extends JFrame {

    JPanel cardsPanel;
    JTextField searchField;

    List<String[]> allItems = new ArrayList<>();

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

        createItems();

        setLayout(new BorderLayout());
        add(searchPanel, BorderLayout.NORTH);
        add(new JScrollPane(cardsPanel), BorderLayout.CENTER);

        searchField.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) { filterCards(); }
            public void removeUpdate(DocumentEvent e) { filterCards(); }
            public void changedUpdate(DocumentEvent e) { filterCards(); }
        });

    }

    public void createItems() {
        String[][] items = {
                {"Laptop", "Powerful laptop for work and gaming", "resources/Macbook-laptop.png"},
                {"Smartphone", "Latest smartphone with great camera", "resources/samsung.jpg"},
                {"Headphones", "Wireless headphones with noise cancellation", "resources/Headphones.jpg"},
                {"Camera", "Professional DSLR camera", "resources/camera.jpg"},
                {"Watch", "Smart watch with health monitoring", "resources/Watch.png"},
                {"Tablet", "Versatile tablet for entertainment", "resources/Tablet.jpg"},
                {"Speaker", "Portable Bluetooth speaker", "resources/Speaker.jpg"},
                {"Book", "Interesting novel to read", "resources/Book.jpg"}
        };

        Collections.addAll(allItems, items);
        displayCards(allItems);
    }
    public void displayCards(List<String[]> itemsToShow) {
        cardsPanel.removeAll();
        for (String[] item : itemsToShow) {
            cardsPanel.add(createCard(item[0], item[1], item[2]));
        }
        cardsPanel.revalidate();
        cardsPanel.repaint();
    }

    public void filterCards() {
        String query = searchField.getText().trim().toLowerCase();
        List<String[]> filtered = new ArrayList<>();

        for (String[] item : allItems) {
            if (item[0].toLowerCase().contains(query) ||
                    item[1].toLowerCase().contains(query)) {
                filtered.add(item);
            }
        }

        displayCards(filtered);
    }

    public JPanel createCard(String title, String description, String imagePath) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        card.setBackground(Color.WHITE);
        card.setPreferredSize(new Dimension(200, 200));

        ImageIcon icon = new ImageIcon(imagePath);
        Image img = icon.getImage().getScaledInstance(150, 120, Image.SCALE_SMOOTH);
        JLabel imageLabel = new JLabel(new ImageIcon(img));
        imageLabel.setHorizontalAlignment(JLabel.CENTER);

        JLabel titleLabel = new JLabel(
                "<html><div style='text-align:center;'>" + title + "</div></html>",
                JLabel.CENTER
        );

        titleLabel.setFont(new Font("Arial", Font.BOLD, 14));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));

        JButton viewButton = new JButton("View Details");

        card.add(imageLabel, BorderLayout.NORTH);
        card.add(titleLabel, BorderLayout.CENTER);
        card.add(viewButton, BorderLayout.SOUTH);

        card.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                card.setBorder(BorderFactory.createLineBorder(Color.BLUE, 2));
            }
            public void mouseExited(MouseEvent e) {
                card.setBorder(BorderFactory.createLineBorder(Color.GRAY));
            }
            public void mouseClicked(MouseEvent e) {
                showDetails(title, description);
            }
        });

        viewButton.addActionListener(e -> showDetails(title, description));

        return card;
    }
    // Show details in a dialog

    public void showDetails(String title, String description) {
        JOptionPane.showMessageDialog(this,
                "<html><b>" + title + "</b><br><br>" + description + "</html>",
                "Item Details",
                JOptionPane.INFORMATION_MESSAGE);
    }

}
