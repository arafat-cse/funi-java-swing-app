import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.Random;

public class RoastGeneratorPanel extends JPanel {

  private JTextField friendNameField;
  private JComboBox<String> friendTypeBox;
  private JTextArea roastResultArea;
  private JButton backButton;

  private final String[] lazyRoasts = {
      "If laziness was an Olympic sport, {name} would come in fourth so they wouldn't have to walk to the podium. 🐌\n(অলসতা যদি অলিম্পিক খেলা হতো, তবে {name} চতুর্থ হতো যাতে তাকে মঞ্চে হাঁটতে না হয়।)",
      "{name}'s spirit animal is a sloth on a sunday. 🛌\n({name}-এর স্পিরিট অ্যানিমেল হলো রবিবার দিনের একটি স্লথ।)",
      "I saw {name} move once. It was a terrifying 3 seconds. 🐢\n(আমি একবার {name}-কে নড়তে দেখেছিলাম। সেটা ছিল একটি ভয়ংকর ৩ সেকেন্ড।)"
  };
  private final String[] smartRoasts = {
      "{name} uses big words to hide the fact that they have no idea what's going on. 🤓\n({name} বড় বড় শব্দ ব্যবহার করে এটা লুকাতে যে সে আসলে কিছুই বুঝছে না।)",
      "If brains were dynamite, {name} wouldn't have enough to blow their nose. (Just kidding!) 🧠\n(যদি মগজ ডিনামাইট হতো, তবে {name}-এর নাক ঝাড়ার জন্যও যথেষ্ট থাকত না। (মজা করছি!))",
      "{name} is the reason we have instructions on shampoo bottles. 🧴\n(শ্যাম্পুর বোতলে নির্দেশনা থাকার কারণ হলো {name}।)"
  };
  private final String[] romanticRoasts = {
      "{name} falls in love faster than my wifi disconnects. 💔\n(আমার ওয়াইফাই ডিসকানেক্ট হওয়ার চেয়েও দ্রুত {name} প্রেমে পড়ে।)",
      "If {name} was a vegetable, they'd be a 'cute-cumber'. 🥒\n(যদি {name} সবজি হতো, তবে সে হতো 'কিউট-কাম্বার'।)",
      "{name} is flirting with disaster... and disaster is texting back. 📱\n({name} বিপদের সাথে ফ্লার্ট করছে... এবং বিপদ রিপ্লাই দিচ্ছে।)"
  };
  private final String[] attitudeRoasts = {
      "{name}'s ego is big enough to have its own gravitational pull. 🪐\n({name}-এর ইগো এতই বড় যে তার নিজস্ব মাধ্যাকর্ষণ শক্তি আছে।)",
      "I'd agree with {name}, but then we’d both be wrong. 🤷\n(আমি {name}-এর সাথে একমত হতাম, কিন্তু তাহলে আমরা দুজনেই ভুল হতাম।)",
      "{name} is not bossy, they just have better ideas... allegedly. 👑\n({name} হুকুমবাজ নয়, তার নাকি ভালো আইডিয়া আছে... তথাকথিত।)"
  };

  public RoastGeneratorPanel() {
    setLayout(new GridBagLayout()); // Center layout
    setBackground(new Color(255, 230, 230)); // Light Red

    GridBagConstraints gbc = new GridBagConstraints();
    gbc.insets = new Insets(10, 10, 10, 10); // Spacing
    gbc.fill = GridBagConstraints.HORIZONTAL;
    gbc.gridx = 0;
    gbc.gridy = 0;
    gbc.gridwidth = 2; // Full width

    // Header
    JLabel headerLabel = new JLabel("🔥 Friend Roast Generator", SwingConstants.CENTER);
    headerLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
    headerLabel.setForeground(new Color(204, 0, 0));
    add(headerLabel, gbc);

    // Name Row
    gbc.gridy++;
    gbc.gridwidth = 1;
    gbc.anchor = GridBagConstraints.EAST;
    JLabel friendNameLabel = new JLabel("Friend's Name:");
    friendNameLabel.setHorizontalAlignment(SwingConstants.RIGHT);
    add(friendNameLabel, gbc);

    gbc.gridx = 1;
    gbc.anchor = GridBagConstraints.WEST;
    friendNameField = new JTextField(15);
    add(friendNameField, gbc);

    // Type Row
    gbc.gridx = 0;
    gbc.gridy++;
    gbc.anchor = GridBagConstraints.EAST;
    JLabel typeLabel = new JLabel("Friend Type:");
    typeLabel.setHorizontalAlignment(SwingConstants.RIGHT);
    add(typeLabel, gbc);

    gbc.gridx = 1;
    gbc.anchor = GridBagConstraints.WEST;
    String[] types = { "Lazy", "Smart", "Romantic", "Attitude" };
    friendTypeBox = new JComboBox<>(types);
    friendTypeBox.setPreferredSize(new Dimension(170, 25)); // Match text field width roughly
    add(friendTypeBox, gbc);

    // Action Button
    gbc.gridx = 0;
    gbc.gridy++;
    gbc.gridwidth = 2;
    gbc.fill = GridBagConstraints.NONE;
    gbc.anchor = GridBagConstraints.CENTER;

    JButton roastBtn = new JButton("Generate Roast 🔥");
    roastBtn.setPreferredSize(new Dimension(180, 40));
    roastBtn.setBackground(new Color(255, 69, 0));
    roastBtn.setForeground(Color.WHITE);
    roastBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
    roastBtn.setFocusPainted(false);
    add(roastBtn, gbc);

    // Result Area
    gbc.gridy++;
    gbc.fill = GridBagConstraints.HORIZONTAL;
    roastResultArea = new JTextArea(4, 30);
    roastResultArea.setLineWrap(true);
    roastResultArea.setWrapStyleWord(true);
    roastResultArea.setEditable(false);
    roastResultArea.setBorder(BorderFactory.createLineBorder(new Color(220, 20, 60), 2));
    roastResultArea.setFont(new Font("Nirmala UI", Font.PLAIN, 16));
    add(new JScrollPane(roastResultArea), gbc);

    // Back Button
    gbc.gridy++;
    gbc.fill = GridBagConstraints.NONE;
    backButton = new JButton("<< Back to Menu");
    backButton.setPreferredSize(new Dimension(140, 30));
    backButton.setBackground(new Color(119, 136, 153));
    backButton.setForeground(Color.WHITE);
    add(backButton, gbc);

    // Logic
    roastBtn.addActionListener(e -> generateRoast());
  }

  private void generateRoast() {
    String name = friendNameField.getText().trim();
    if (name.isEmpty()) {
      JOptionPane.showMessageDialog(this, "Please enter your friend's name!", "Error", JOptionPane.ERROR_MESSAGE);
      return;
    }

    String type = (String) friendTypeBox.getSelectedItem();
    String roast = "";
    Random rand = new Random();

    switch (type) {
      case "Lazy":
        roast = lazyRoasts[rand.nextInt(lazyRoasts.length)];
        break;
      case "Smart":
        roast = smartRoasts[rand.nextInt(smartRoasts.length)];
        break;
      case "Romantic":
        roast = romanticRoasts[rand.nextInt(romanticRoasts.length)];
        break;
      case "Attitude":
        roast = attitudeRoasts[rand.nextInt(attitudeRoasts.length)];
        break;
    }

    roast = roast.replace("{name}", name);
    String result = "ROAST ALERT! 🚨\n\n" + roast;
    roastResultArea.setText(result);

    // Create a text area for the dialog to ensure Bangla font is used
    JTextArea popupArea = new JTextArea(result);
    popupArea.setFont(new Font("Nirmala UI", Font.PLAIN, 14));
    popupArea.setEditable(false);
    popupArea.setOpaque(false);
    popupArea.setBackground(new Color(0, 0, 0, 0)); // Transparent

    JOptionPane.showMessageDialog(this, popupArea, "Roast Result 🔥", JOptionPane.INFORMATION_MESSAGE);
  }

  public void setBackListener(ActionListener action) {
    backButton.addActionListener(action);
  }
}
