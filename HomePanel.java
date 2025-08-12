import javax.swing.*;
import java.awt.*;

public class HomePanel extends JPanel {

    public HomePanel(CollegeFrontPageFull frame) {
        setLayout(new BorderLayout());

        // Scrollable content panel
        JPanel content = new JPanel();
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setBackground(Color.WHITE);

        // 1. Banner Image
        JLabel banner = new JLabel(new ImageIcon("C:\\Users\\Pradnya\\Desktop\\GP_PRoject_photo\\gpfront1.jpg"));
        banner.setAlignmentX(Component.CENTER_ALIGNMENT);
        content.add(banner);

        // 2. Principal Section
        JPanel principalPanel = new JPanel();
        principalPanel.setOpaque(false);
        principalPanel.setLayout(new BoxLayout(principalPanel, BoxLayout.Y_AXIS));
        principalPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 10, 20));

        JLabel principalTitle = new JLabel("Principal");
        principalTitle.setFont(new Font("Segoe UI", Font.BOLD, 24));
        principalTitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel principalImage = new JLabel(new ImageIcon("C:\\Users\\Pradnya\\Desktop\\GP_PRoject_photo\\principal.jpg"));
        principalImage.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel principalName = new JLabel("Dr. A. B. Patil");
        principalName.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        principalName.setAlignmentX(Component.CENTER_ALIGNMENT);

        principalPanel.add(principalTitle);
        principalPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        principalPanel.add(principalImage);
        principalPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        principalPanel.add(principalName);

        content.add(principalPanel);

        // 3. Staff Section
        JPanel staffPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 30, 20));
        staffPanel.setBackground(new Color(245, 245, 255));
        staffPanel.setBorder(BorderFactory.createTitledBorder("Our Dedicated Staff"));

        // Add few sample staff members
        staffPanel.add(createStaffCard("Prof. Mehta", "HOD, Computer", "C:\\Users\\Pradnya\\Desktop\\GP_PRoject_photo\\staff1.jpg"));
        staffPanel.add(createStaffCard("Prof. Joshi", "Lecturer, Electrical", "C:\\Users\\Pradnya\\Desktop\\GP_PRoject_photo\\staff2.jpg"));
        staffPanel.add(createStaffCard("Prof. Pawar", "Lecturer, Civil", "C:\\Users\\Pradnya\\Desktop\\GP_PRoject_photo\\staff3.jpg"));

        content.add(staffPanel);

        // Scroll pane
        JScrollPane scrollPane = new JScrollPane(content);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        add(scrollPane, BorderLayout.CENTER);
    }

    private JPanel createStaffCard(String name, String role, String imgPath) {
        JPanel card = new JPanel();
        card.setPreferredSize(new Dimension(180, 240));
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));

        JLabel photo = new JLabel(new ImageIcon(new ImageIcon(imgPath).getImage().getScaledInstance(150, 150, Image.SCALE_SMOOTH)));
        photo.setAlignmentX(Component.CENTER_ALIGNMENT);
        JLabel nameLabel = new JLabel(name, JLabel.CENTER);
        nameLabel.setFont(new Font("Arial", Font.BOLD, 14));
        JLabel roleLabel = new JLabel(role, JLabel.CENTER);
        roleLabel.setFont(new Font("Arial", Font.PLAIN, 12));

        card.add(Box.createRigidArea(new Dimension(0, 10)));
        card.add(photo);
        card.add(Box.createRigidArea(new Dimension(0, 10)));
        card.add(nameLabel);
        card.add(roleLabel);

        return card;
    }
}