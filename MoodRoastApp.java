import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class MoodRoastApp extends JFrame {

  private CardLayout cardLayout;
  private JPanel mainPanel;
  private MoodDetectorPanel moodPanel;
  private RoastGeneratorPanel roastPanel;

  public MoodRoastApp() {
    setTitle("Mood & Roast Analyzer 😎🔥");
    setSize(520, 480);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setLocationRelativeTo(null); // Center the window

    // Initialize CardLayout and Main Panel
    cardLayout = new CardLayout();
    mainPanel = new JPanel(cardLayout);

    // Initialize Feature Panels
    moodPanel = new MoodDetectorPanel();
    roastPanel = new RoastGeneratorPanel();

    // Add Screens to CardLayout
    mainPanel.add(createMenuPanel(), "Menu");
    mainPanel.add(moodPanel, "Mood");
    mainPanel.add(roastPanel, "Roast");

    // Setup 'Back' button navigation for feature panels
    moodPanel.setBackListener(e -> cardLayout.show(mainPanel, "Menu"));
    roastPanel.setBackListener(e -> cardLayout.show(mainPanel, "Menu"));

    add(mainPanel);

    // --- Footer Disclaimer is always visible? No, let's put it on the menu or
    // separate ---
    // Ideally, adding it to the SOUTH of JFrame makes it visible everywhere
    JLabel releaseLabel = new JLabel("⚠️ Disclaimer: This app is for fun only! Don't take it seriously.",
        SwingConstants.CENTER);
    releaseLabel.setFont(new Font("Arial", Font.ITALIC, 10));
    releaseLabel.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
    add(releaseLabel, BorderLayout.SOUTH);
  }

  private JPanel createMenuPanel() {
    JPanel menu = new JPanel();
    menu.setLayout(new GridLayout(3, 1, 10, 10));
    menu.setBackground(new Color(245, 245, 245));
    menu.setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));

    JLabel welcomeLabel = new JLabel("Welcome to Fun Zone!", SwingConstants.CENTER);
    welcomeLabel.setFont(new Font("Segoe UI", Font.BOLD, 26));
    welcomeLabel.setForeground(new Color(50, 50, 50));
    menu.add(welcomeLabel);

    JButton moodBtn = new JButton("Mood Detector 😎");
    moodBtn.setFont(new Font("Segoe UI", Font.BOLD, 18));
    moodBtn.setBackground(new Color(100, 180, 255));
    moodBtn.setForeground(Color.WHITE);
    moodBtn.setFocusPainted(false);
    moodBtn.addActionListener(e -> cardLayout.show(mainPanel, "Mood"));
    menu.add(moodBtn);

    JButton roastBtn = new JButton("Friend Roast Generator 🔥");
    roastBtn.setFont(new Font("Segoe UI", Font.BOLD, 18));
    roastBtn.setBackground(new Color(255, 100, 100));
    roastBtn.setForeground(Color.WHITE);
    roastBtn.setFocusPainted(false);
    roastBtn.addActionListener(e -> cardLayout.show(mainPanel, "Roast"));
    menu.add(roastBtn);

    return menu;
  }

  public static void main(String[] args) {
    SwingUtilities.invokeLater(() -> {
      new MoodRoastApp().setVisible(true);
    });
  }
}
