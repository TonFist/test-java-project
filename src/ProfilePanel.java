import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class ProfilePanel extends JPanel {
    private final JLabel usernameValue;
    private final JLabel greetingsValue;
    private final JLabel status;

    public ProfilePanel() {
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        JLabel title = new JLabel("Profile");
        title.setFont(new Font("Segoe UI", Font.BOLD, 18));
        title.setBorder(BorderFactory.createEmptyBorder(0, 0, 8, 0));

        JPanel content = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.WEST;
        gbc.insets = new Insets(6, 0, 6, 8);

        content.add(new JLabel("Username:"), gbc);

        usernameValue = new JLabel("Not logged in");
        usernameValue.setFont(new Font("Segoe UI", Font.BOLD, 13));
        gbc.gridx = 1;
        gbc.insets = new Insets(6, 0, 6, 0);
        content.add(usernameValue, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.insets = new Insets(6, 0, 6, 8);
        content.add(new JLabel("Greetings sent:"), gbc);

        greetingsValue = new JLabel("0");
        greetingsValue.setFont(new Font("Segoe UI", Font.BOLD, 13));
        gbc.gridx = 1;
        gbc.insets = new Insets(6, 0, 6, 0);
        content.add(greetingsValue, gbc);

        status = new JLabel("Log in to view profile details.");
        status.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        status.setForeground(new Color(90, 90, 90));
        status.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 0));

        add(title, BorderLayout.NORTH);
        add(content, BorderLayout.CENTER);
        add(status, BorderLayout.SOUTH);
    }

    public void updateProfile(String username, int greetCount) {
        if (username == null || username.trim().isEmpty()) {
            usernameValue.setText("Not logged in");
            greetingsValue.setText("0");
            status.setText("Log in to view profile details.");
            status.setForeground(new Color(160, 70, 20));
            return;
        }

        usernameValue.setText(username);
        greetingsValue.setText(Integer.toString(greetCount));
        status.setText("Profile is up to date.");
        status.setForeground(new Color(25, 85, 15));
    }
}
