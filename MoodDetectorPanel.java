import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.Random;

public class MoodDetectorPanel extends JPanel {

  private JTextField nameField;
  private JRadioButton happyBtn, sadBtn, angryBtn, lazyBtn;
  private ButtonGroup moodGroup;
  private JTextArea moodResultArea;
  private JButton backButton;

  private final String[] happyMessages = {
      "Keep shining! Your smile is contagious! 😎\n(চালিয়ে যাও! তোমার হাসি সংক্রামক!)",
      "You are glowing today! Spread that joy! ✨\n(আজ তোমাকে উজ্জ্বল দেখাচ্ছে! আনন্দ ছড়িয়ে দাও!)",
      "Awesome vibes strictly! Have a fantastic day! 🚀\n(শুধু অসাধারণ অনুভূতি! দিনটি দারুণ কাটুক!)"
  };
  private final String[] sadMessages = {
      "Chin up! Even the darkest night will end and the sun will rise. 🌅\n(মন খারাপ করো না! গভীরতম রাতও শেষ হয় এবং সূর্য ওঠে।)",
      "It's okay not to be okay. Treat yourself to some chocolate! 🍫\n(ঠিক না থাকাটাও ঠিক আছে। নিজেকে চকলেট দিয়ে খুশি করো!)",
      "Sending virtual hugs! 🤗 Tomorrow is a fresh start.\n(ভার্চুয়াল আলিঙ্গন! আগামীকাল একটি নতুন শুরু।)"
  };
  private final String[] angryMessages = {
      "Take a deep breath... count to ten... or punch a pillow! 🥊\n(গভীর শ্বাস নাও... দশ পর্যন্ত গুনো... অথবা বালিশে ঘুষি মারো!)",
      "Who upset you? Shall we send the ninjas? 🥷\n(কে তোমাকে রাগিয়েছে? আমরা কি নিনজা পাঠাবো?)",
      "Cool down, tiger! 🐯 Peace is power.\n(শান্ত হও বাঘ! শান্তিই শক্তি।)"
  };
  private final String[] lazyMessages = {
      "Productivity can wait. Naps are essential! 😴\n(কাজ অপেক্ষা করতে পারে। ঘুম অপরিহার্য!)",
      "You are in energy-saving mode. Very eco-friendly! 🌿\n(তুমি এখন এনার্জি সেভিং মোডে আছো। খুবই পরিবেশবান্ধব!)",
      "Embrace the potato life today! 🥔\n(আজকের জন্য আলুর জীবন বরণ করো!)"
  };

  public MoodDetectorPanel() {
    setLayout(new GridBagLayout()); // Center layout
    setBackground(new Color(230, 240, 255)); // Light Blue

    GridBagConstraints gbc = new GridBagConstraints();
    gbc.insets = new Insets(10, 10, 10, 10); // Spacing
    gbc.fill = GridBagConstraints.HORIZONTAL;
    gbc.gridx = 0;
    gbc.gridy = 0;
    gbc.gridwidth = 2; // Span across columns

    // Banner / Header
    JLabel headerLabel = new JLabel("😎 Mood Detector", SwingConstants.CENTER);
    headerLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
    headerLabel.setForeground(new Color(0, 102, 204));
    add(headerLabel, gbc);

    // Name Input Row
    gbc.gridy++;
    gbc.gridwidth = 1;
    gbc.anchor = GridBagConstraints.EAST;
    JLabel nameLabel = new JLabel("Enter Your Name:");
    nameLabel.setHorizontalAlignment(SwingConstants.RIGHT);
    add(nameLabel, gbc);

    gbc.gridx = 1;
    gbc.anchor = GridBagConstraints.WEST;
    nameField = new JTextField(15);
    add(nameField, gbc);

    // Mood Selection Label
    gbc.gridx = 0;
    gbc.gridy++;
    gbc.gridwidth = 2;
    gbc.anchor = GridBagConstraints.CENTER;
    JLabel moodLabel = new JLabel("Select Your Mood:", SwingConstants.CENTER);
    add(moodLabel, gbc);

    // Radio Buttons Panel
    gbc.gridy++;
    JPanel radioPanel = new JPanel();
    radioPanel.setOpaque(false);

    happyBtn = new JRadioButton("Happy");
    sadBtn = new JRadioButton("Sad");
    angryBtn = new JRadioButton("Angry");
    lazyBtn = new JRadioButton("Lazy");

    // Style radio buttons
    Color bg = new Color(230, 240, 255);
    happyBtn.setBackground(bg);
    sadBtn.setBackground(bg);
    angryBtn.setBackground(bg);
    lazyBtn.setBackground(bg);

    moodGroup = new ButtonGroup();
    moodGroup.add(happyBtn);
    moodGroup.add(sadBtn);
    moodGroup.add(angryBtn);
    moodGroup.add(lazyBtn);

    radioPanel.add(happyBtn);
    radioPanel.add(sadBtn);
    radioPanel.add(angryBtn);
    radioPanel.add(lazyBtn);

    add(radioPanel, gbc);

    // Action Button
    gbc.gridy++;
    gbc.fill = GridBagConstraints.NONE; // Don't stretch button too much
    JButton checkMoodBtn = new JButton("Analyze Mood");
    checkMoodBtn.setPreferredSize(new Dimension(150, 35));
    checkMoodBtn.setBackground(new Color(0, 123, 255));
    checkMoodBtn.setForeground(Color.WHITE);
    checkMoodBtn.setFocusPainted(false);
    checkMoodBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
    add(checkMoodBtn, gbc);

    // Result Area
    gbc.gridy++;
    gbc.fill = GridBagConstraints.HORIZONTAL;
    moodResultArea = new JTextArea(4, 30);
    moodResultArea.setLineWrap(true);
    moodResultArea.setWrapStyleWord(true);
    moodResultArea.setEditable(false);
    moodResultArea.setBorder(BorderFactory.createLineBorder(new Color(100, 149, 237), 2));
    moodResultArea.setFont(new Font("Nirmala UI", Font.PLAIN, 16));
    moodResultArea.setBackground(new Color(255, 255, 255));
    add(new JScrollPane(moodResultArea), gbc);

    // Back Button
    gbc.gridy++;
    gbc.fill = GridBagConstraints.NONE;
    backButton = new JButton("<< Back to Menu");
    backButton.setPreferredSize(new Dimension(140, 30));
    backButton.setBackground(new Color(119, 136, 153));
    backButton.setForeground(Color.WHITE);
    add(backButton, gbc);

    // Logic
    checkMoodBtn.addActionListener(e -> analyzeMood());
  }

  private void analyzeMood() {
    String name = nameField.getText().trim();
    if (name.isEmpty()) {
      JOptionPane.showMessageDialog(this, "Please enter your name!", "Error", JOptionPane.ERROR_MESSAGE);
      return;
    }

    String message = "";
    Random rand = new Random();

    if (happyBtn.isSelected()) {
      message = happyMessages[rand.nextInt(happyMessages.length)];
    } else if (sadBtn.isSelected()) {
      message = sadMessages[rand.nextInt(sadMessages.length)];
    } else if (angryBtn.isSelected()) {
      message = angryMessages[rand.nextInt(angryMessages.length)];
    } else if (lazyBtn.isSelected()) {
      message = lazyMessages[rand.nextInt(lazyMessages.length)];
    } else {
      JOptionPane.showMessageDialog(this, "Please select a mood!", "Warning", JOptionPane.WARNING_MESSAGE);
      return;
    }

    String result = "Hello " + name + "!\n\n" + message;
    moodResultArea.setText(result);

    // Create a text area for the dialog to ensure Bangla font is used
    JTextArea popupArea = new JTextArea(result);
    popupArea.setFont(new Font("Nirmala UI", Font.PLAIN, 14));
    popupArea.setEditable(false);
    popupArea.setOpaque(false);
    popupArea.setBackground(new Color(0, 0, 0, 0)); // Transparent

    JOptionPane.showMessageDialog(this, popupArea, "Your Mood 😎", JOptionPane.INFORMATION_MESSAGE);
  }

  public void setBackListener(ActionListener action) {
    backButton.addActionListener(action);
  }
}
