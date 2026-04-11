import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.time.Instant;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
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
    private static class Storage {
        private final Map<String, String> cookies = new HashMap<>();
        private final Map<String, String> localStorage = new HashMap<>();
        private final Map<String, String> sessionStorage = new HashMap<>();

        private void clearSession() {
            sessionStorage.clear();
            cookies.remove("SESSION_ID");
        }
    }

    private final Map<String, String> accounts = new HashMap<>();
    private final Map<String, String> sessions = new HashMap<>();
    private final Storage storage = new Storage();
    private int greetCount = 0;
    private String loggedInUser = null;
    private final CardLayout cardLayout = new CardLayout();
    private final JPanel cardPanel = new JPanel(cardLayout);

    private JLabel header;
    private JLabel authStatus;
    private JLabel output;
    private JLabel counter;
    private JLabel cookieView;
    private JLabel sessionView;
    private JLabel localView;
    private JTextField nameField;
    private JButton greetButton;
    private JButton logoutButton;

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

        header = new JLabel(getMainHeaderText());
        header.setFont(new Font("Segoe UI", Font.BOLD, 16));
        header.setBorder(BorderFactory.createEmptyBorder(12, 12, 8, 12));

        JPanel navPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        navPanel.setBorder(BorderFactory.createEmptyBorder(0, 8, 8, 8));
        JButton navMainButton = new JButton("Main");
        JButton navForgotButton = new JButton("Forgot Password");
        JButton navAboutButton = new JButton("About");
        JButton navHelpButton = new JButton("Help");
        navPanel.add(navMainButton);
        navPanel.add(navForgotButton);
        navPanel.add(navAboutButton);
        navPanel.add(navHelpButton);

        JTextField usernameField = new JTextField();
        usernameField.setPreferredSize(new Dimension(160, 28));

        JPasswordField passwordField = new JPasswordField();
        passwordField.setPreferredSize(new Dimension(160, 28));

        JButton loginButton = new JButton("Login");
        JButton registerButton = new JButton("Register");
        logoutButton = new JButton("Logout");
        logoutButton.setEnabled(false);
        JButton forgotButton = new JButton("Forgot Password");

        authStatus = new JLabel("Default account: student / 1234");
        authStatus.setForeground(new Color(60, 90, 60));
        authStatus.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        authStatus.setBorder(BorderFactory.createEmptyBorder(6, 0, 0, 0));

        nameField = new JTextField();
        nameField.setPreferredSize(new Dimension(220, 28));
        nameField.setEnabled(false);

        greetButton = new JButton("Greet");
        greetButton.setEnabled(false);

        output = new JLabel("Your greeting will appear here.");
        output.setForeground(new Color(25, 85, 15));
        output.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        output.setBorder(BorderFactory.createEmptyBorder(8, 0, 0, 0));

        counter = new JLabel("Greetings sent: 0");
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

        authGbc.gridx = 3;
        authGbc.insets = new Insets(4, 8, 4, 0);
        authPanel.add(logoutButton, authGbc);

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
        authGbc.gridwidth = 4;
        authGbc.insets = new Insets(2, 0, 0, 0);
        authPanel.add(authStatus, authGbc);

        authGbc.gridx = 0;
        authGbc.gridy = 3;
        authGbc.gridwidth = 4;
        authGbc.insets = new Insets(6, 0, 0, 0);
        authPanel.add(forgotButton, authGbc);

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
            storage.localStorage.put("lastGreetedName", name);
            storage.localStorage.put("greetCount", String.valueOf(greetCount));
            updateStorageView();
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
                String sessionId = UUID.randomUUID().toString();
                sessions.put(sessionId, username);
                storage.cookies.put("SESSION_ID", sessionId);
                storage.sessionStorage.put("sessionUser", username);
                storage.sessionStorage.put("loginTime", Instant.now().toString());
                storage.localStorage.put("lastUser", username);
                authStatus.setText("Logged in as: " + username);
                authStatus.setForeground(new Color(25, 85, 15));
                header.setText(getMainHeaderText());
                nameField.setEnabled(true);
                greetButton.setEnabled(true);
                logoutButton.setEnabled(true);
                updateStorageView();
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
            storage.localStorage.put("lastRegistered", username);
            authStatus.setText("Registered! Now click Login.");
            authStatus.setForeground(new Color(25, 85, 15));
            updateStorageView();
        });

        logoutButton.addActionListener(event -> handleLogout());

        JPanel forgotPasswordPanel = buildForgotPasswordPanel();
        JPanel aboutPanel = buildInfoPanel("About",
                "This demo shows a basic login flow with simulated",
                "cookies, session storage, and local storage.");
        JPanel helpPanel = buildInfoPanel("Help",
                "Login with your account, then send a greeting.",
                "Use Forgot Password to reset a password.");

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.add(authPanel, BorderLayout.NORTH);
        mainPanel.add(formPanel, BorderLayout.CENTER);
        mainPanel.add(buildStoragePanel(), BorderLayout.SOUTH);

        cardPanel.add(mainPanel, "MAIN");
        cardPanel.add(forgotPasswordPanel, "FORGOT");
        cardPanel.add(aboutPanel, "ABOUT");
        cardPanel.add(helpPanel, "HELP");

        navMainButton.addActionListener(event -> {
            cardLayout.show(cardPanel, "MAIN");
            header.setText(getMainHeaderText());
        });
        navForgotButton.addActionListener(event -> {
            cardLayout.show(cardPanel, "FORGOT");
            header.setText("Reset your password");
        });
        navAboutButton.addActionListener(event -> {
            cardLayout.show(cardPanel, "ABOUT");
            header.setText("About this demo");
        });
        navHelpButton.addActionListener(event -> {
            cardLayout.show(cardPanel, "HELP");
            header.setText("Need some help?");
        });
        forgotButton.addActionListener(event -> {
            cardLayout.show(cardPanel, "FORGOT");
            header.setText("Reset your password");
        });

        frame.getContentPane().setLayout(new BorderLayout());
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.add(header, BorderLayout.NORTH);
        topPanel.add(navPanel, BorderLayout.SOUTH);
        frame.getContentPane().add(topPanel, BorderLayout.NORTH);
        frame.getContentPane().add(cardPanel, BorderLayout.CENTER);

        frame.setSize(720, 420);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private JPanel buildForgotPasswordPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.WEST;
        gbc.insets = new Insets(6, 0, 6, 10);
        panel.add(new JLabel("Username:"), gbc);

        JTextField userField = new JTextField();
        userField.setPreferredSize(new Dimension(200, 28));
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        panel.add(userField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0.0;
        panel.add(new JLabel("New password:"), gbc);

        JPasswordField newPass = new JPasswordField();
        newPass.setPreferredSize(new Dimension(200, 28));
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        panel.add(newPass, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0.0;
        panel.add(new JLabel("Confirm password:"), gbc);

        JPasswordField confirmPass = new JPasswordField();
        confirmPass.setPreferredSize(new Dimension(200, 28));
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        panel.add(confirmPass, gbc);

        JLabel resetStatus = new JLabel(" ");
        resetStatus.setForeground(new Color(160, 70, 20));
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(10, 0, 6, 0);
        panel.add(resetStatus, gbc);

        JButton resetButton = new JButton("Reset Password");
        JButton backButton = new JButton("Back to Main");
        JPanel actions = new JPanel(new FlowLayout(FlowLayout.LEFT));
        actions.add(resetButton);
        actions.add(backButton);
        gbc.gridy = 4;
        gbc.insets = new Insets(6, 0, 0, 0);
        panel.add(actions, gbc);

        resetButton.addActionListener(event -> {
            String username = userField.getText().trim();
            String newPassword = new String(newPass.getPassword());
            String confirmPassword = new String(confirmPass.getPassword());
            if (username.isEmpty() || newPassword.isEmpty() || confirmPassword.isEmpty()) {
                resetStatus.setText("Please fill out all fields.");
                resetStatus.setForeground(new Color(160, 70, 20));
                return;
            }
            if (!accounts.containsKey(username)) {
                resetStatus.setText("No account found for that username.");
                resetStatus.setForeground(new Color(160, 70, 20));
                return;
            }
            if (!newPassword.equals(confirmPassword)) {
                resetStatus.setText("Passwords do not match.");
                resetStatus.setForeground(new Color(160, 70, 20));
                return;
            }

            accounts.put(username, newPassword);
            resetStatus.setText("Password updated. Return to login.");
            resetStatus.setForeground(new Color(25, 85, 15));
        });

        backButton.addActionListener(event -> {
            cardLayout.show(cardPanel, "MAIN");
            header.setText(getMainHeaderText());
        });

        return panel;
    }

    private JPanel buildInfoPanel(String title, String line1, String line2) {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.WEST;
        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        panel.add(titleLabel, gbc);

        gbc.gridy = 1;
        gbc.insets = new Insets(8, 0, 0, 0);
        panel.add(new JLabel(line1), gbc);

        gbc.gridy = 2;
        panel.add(new JLabel(line2), gbc);

        return panel;
    }

    private JPanel buildStoragePanel() {
        JPanel storagePanel = new JPanel(new GridBagLayout());
        storagePanel.setBorder(BorderFactory.createTitledBorder("Storage (simulated)"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.WEST;
        gbc.insets = new Insets(4, 8, 4, 8);
        storagePanel.add(new JLabel("Cookie:"), gbc);

        cookieView = new JLabel("SESSION_ID=(none)");
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        storagePanel.add(cookieView, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0.0;
        gbc.fill = GridBagConstraints.NONE;
        storagePanel.add(new JLabel("Session:"), gbc);

        sessionView = new JLabel("(empty)");
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        storagePanel.add(sessionView, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.weightx = 0.0;
        gbc.fill = GridBagConstraints.NONE;
        storagePanel.add(new JLabel("Local:"), gbc);

        localView = new JLabel("(empty)");
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        storagePanel.add(localView, gbc);

        updateStorageView();
        return storagePanel;
    }

    private void updateStorageView() {
        String sessionId = storage.cookies.get("SESSION_ID");
        cookieView.setText("SESSION_ID=" + (sessionId == null ? "(none)" : sessionId));
        sessionView.setText(storage.sessionStorage.isEmpty() ? "(empty)" : storage.sessionStorage.toString());
        localView.setText(storage.localStorage.isEmpty() ? "(empty)" : storage.localStorage.toString());
    }

    private void handleLogout() {
        if (loggedInUser == null) {
            return;
        }
        String sessionId = storage.cookies.get("SESSION_ID");
        if (sessionId != null) {
            sessions.remove(sessionId);
        }
        loggedInUser = null;
        storage.clearSession();
        authStatus.setText("Logged out.");
        authStatus.setForeground(new Color(90, 90, 90));
        header.setText(getMainHeaderText());
        nameField.setText("");
        nameField.setEnabled(false);
        greetButton.setEnabled(false);
        logoutButton.setEnabled(false);
        updateStorageView();
    }

    private String getMainHeaderText() {
        if (loggedInUser == null) {
            return "Please log in to start.";
        }
        return "Welcome, " + loggedInUser + "! Type your name and press Greet.";
    }
}
