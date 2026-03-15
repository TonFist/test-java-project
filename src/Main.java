import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.util.HashMap;
import java.util.Map;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class Main {
    private final Map<String, String> accounts = new HashMap<>();
    private int greetCount = 0;
    private String loggedInUser = null;

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {
        }

        SwingUtilities.invokeLater(() -> {
            Main app = new Main();
            app.buildUi();
        });
    }

    private void buildUi() {
        JFrame frame = new JFrame("Student Greeting App");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        accounts.put("student", "1234");

        JLabel header = new JLabel("Please log in to start.");
        header.setFont(new Font("Segoe UI", Font.BOLD, 16));
        header.setBorder(BorderFactory.createEmptyBorder(12, 12, 8, 12));

        JTextField usernameField = new JTextField();
        usernameField.setPreferredSize(new Dimension(160, 28));

        JPasswordField passwordField = new JPasswordField();
        passwordField.setPreferredSize(new Dimension(160, 28));

        JButton loginButton = new JButton("Login");
        JButton registerButton = new JButton("Register");

        JLabel authStatus = new JLabel("Default account: student / 1234");
        authStatus.setForeground(new Color(60, 90, 60));
        authStatus.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        authStatus.setBorder(BorderFactory.createEmptyBorder(6, 0, 0, 0));

        JTextField nameField = new JTextField();
        nameField.setPreferredSize(new Dimension(220, 28));
        nameField.setEnabled(false);

        JButton greetButton = new JButton("Greet");
        greetButton.setEnabled(false);

        JLabel output = new JLabel("Your greeting will appear here.");
        output.setForeground(new Color(25, 85, 15));
        output.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        output.setBorder(BorderFactory.createEmptyBorder(8, 0, 0, 0));

        JLabel counter = new JLabel("Greetings sent: 0");
        counter.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        counter.setForeground(new Color(90, 90, 90));

        JPanel authPanel = new JPanel(new GridBagLayout());
        authPanel.setBorder(BorderFactory.createEmptyBorder(8, 12, 4, 12));
        GridBagConstraints authGbc = new GridBagConstraints();
        authGbc.gridx = 0;
        authGbc.gridy = 0;
        authGbc.anchor = GridBagConstraints.WEST;
        authGbc.insets = new Insets(4, 0, 4, 8);
        authPanel.add(new JLabel("Username:"), authGbc);

        authGbc.gridx = 1;
        authGbc.fill = GridBagConstraints.HORIZONTAL;
        authGbc.weightx = 1.0;
        authPanel.add(usernameField, authGbc);

        authGbc.gridx = 2;
        authGbc.fill = GridBagConstraints.NONE;
        authGbc.weightx = 0.0;
        authGbc.insets = new Insets(4, 8, 4, 0);
        authPanel.add(loginButton, authGbc);

        authGbc.gridx = 0;
        authGbc.gridy = 1;
        authGbc.insets = new Insets(4, 0, 4, 8);
        authPanel.add(new JLabel("Password:"), authGbc);

        authGbc.gridx = 1;
        authGbc.fill = GridBagConstraints.HORIZONTAL;
        authGbc.weightx = 1.0;
        authPanel.add(passwordField, authGbc);

        authGbc.gridx = 2;
        authGbc.fill = GridBagConstraints.NONE;
        authGbc.weightx = 0.0;
        authGbc.insets = new Insets(4, 8, 4, 0);
        authPanel.add(registerButton, authGbc);

        authGbc.gridx = 0;
        authGbc.gridy = 2;
        authGbc.gridwidth = 3;
        authGbc.insets = new Insets(2, 0, 0, 0);
        authPanel.add(authStatus, authGbc);

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createEmptyBorder(4, 12, 12, 12));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.WEST;
        gbc.insets = new Insets(4, 0, 4, 8);
        formPanel.add(new JLabel("Name:"), gbc);

        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        formPanel.add(nameField, gbc);

        gbc.gridx = 2;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0.0;
        gbc.insets = new Insets(4, 8, 4, 0);
        formPanel.add(greetButton, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 3;
        gbc.insets = new Insets(8, 0, 0, 0);
        formPanel.add(output, gbc);

        gbc.gridy = 2;
        gbc.insets = new Insets(4, 0, 0, 0);
        formPanel.add(counter, gbc);

        greetButton.addActionListener(event -> {
            if (loggedInUser == null) {
                output.setText("Please log in first.");
                output.setForeground(new Color(160, 70, 20));
                return;
            }
            String name = nameField.getText().trim();
            if (name.isEmpty()) {
                output.setText("Please type a name first.");
                output.setForeground(new Color(160, 70, 20));
                return;
            }

            greetCount++;
            output.setText("Hello, " + name + "! Great to see you today.");
            output.setForeground(new Color(25, 85, 15));
            counter.setText("Greetings sent: " + greetCount);
            nameField.requestFocusInWindow();
            nameField.selectAll();
        });

        loginButton.addActionListener(event -> {
            String username = usernameField.getText().trim();
            String password = new String(passwordField.getPassword());
            if (username.isEmpty() || password.isEmpty()) {
                authStatus.setText("Please enter username and password.");
                authStatus.setForeground(new Color(160, 70, 20));
                return;
            }

            String storedPassword = accounts.get(username);
            if (storedPassword != null && storedPassword.equals(password)) {
                loggedInUser = username;
                authStatus.setText("Logged in as: " + username);
                authStatus.setForeground(new Color(25, 85, 15));
                header.setText("Welcome, " + username + "! Type your name and press Greet.");
                nameField.setEnabled(true);
                greetButton.setEnabled(true);
                nameField.requestFocusInWindow();
            } else {
                authStatus.setText("Invalid credentials. Try again.");
                authStatus.setForeground(new Color(160, 70, 20));
            }
        });

        registerButton.addActionListener(event -> {
            String username = usernameField.getText().trim();
            String password = new String(passwordField.getPassword());
            if (username.isEmpty() || password.isEmpty()) {
                authStatus.setText("Please enter username and password.");
                authStatus.setForeground(new Color(160, 70, 20));
                return;
            }

            if (accounts.containsKey(username)) {
                authStatus.setText("Username already exists.");
                authStatus.setForeground(new Color(160, 70, 20));
                return;
            }

            accounts.put(username, password);
            authStatus.setText("Registered! Now click Login.");
            authStatus.setForeground(new Color(25, 85, 15));
        });

        frame.getContentPane().setLayout(new BorderLayout());
        frame.getContentPane().add(header, BorderLayout.NORTH);
        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.add(authPanel, BorderLayout.NORTH);
        centerPanel.add(formPanel, BorderLayout.CENTER);
        frame.getContentPane().add(centerPanel, BorderLayout.CENTER);

        frame.setSize(560, 320);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
