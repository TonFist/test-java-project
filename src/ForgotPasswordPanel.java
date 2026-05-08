import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

public class ForgotPasswordPanel extends JPanel {
    public interface ResetHandler {
        String handle(String username, String newPassword, String confirmPassword);
    }

    private final JLabel status;
    private final JTextField usernameField;
    private final JPasswordField newPasswordField;
    private final JPasswordField confirmField;

    public ForgotPasswordPanel(ResetHandler resetHandler, Runnable backAction) {
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createEmptyBorder(8, 12, 12, 12));

        JLabel title = new JLabel("Reset your password");
        title.setFont(new Font("Segoe UI", Font.BOLD, 16));
        title.setBorder(BorderFactory.createEmptyBorder(4, 0, 8, 0));
        add(title, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.WEST;
        gbc.insets = new Insets(4, 0, 4, 8);
        form.add(new JLabel("Username:"), gbc);

        usernameField = new JTextField();
        usernameField.setColumns(18);
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        form.add(usernameField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0.0;
        form.add(new JLabel("New password:"), gbc);

        newPasswordField = new JPasswordField();
        newPasswordField.setColumns(18);
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        form.add(newPasswordField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0.0;
        form.add(new JLabel("Confirm password:"), gbc);

        confirmField = new JPasswordField();
        confirmField.setColumns(18);
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        form.add(confirmField, gbc);

        JPanel actions = new JPanel();
        JButton resetButton = new JButton("Reset Password");
        JButton backButton = new JButton("Back");
        actions.add(resetButton);
        actions.add(backButton);

        status = new JLabel("Enter your username and a new password.");
        status.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        status.setForeground(new Color(90, 90, 90));
        status.setBorder(BorderFactory.createEmptyBorder(6, 0, 0, 0));

        resetButton.addActionListener(event -> {
            String username = usernameField.getText().trim();
            String newPassword = new String(newPasswordField.getPassword());
            String confirm = new String(confirmField.getPassword());
            String message = resetHandler.handle(username, newPassword, confirm);
            if (message == null) {
                status.setText("Password updated. You can log in now.");
                status.setForeground(new Color(25, 85, 15));
                newPasswordField.setText("");
                confirmField.setText("");
            } else {
                status.setText(message);
                status.setForeground(new Color(160, 70, 20));
            }
        });

        backButton.addActionListener(event -> backAction.run());

        JPanel center = new JPanel(new BorderLayout());
        center.add(form, BorderLayout.NORTH);
        center.add(actions, BorderLayout.CENTER);
        center.add(status, BorderLayout.SOUTH);

        add(center, BorderLayout.CENTER);
    }
}
