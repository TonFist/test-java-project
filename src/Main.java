import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class Main {
    private int greetCount = 0;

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

        JLabel header = new JLabel("Welcome! Type your name and press Greet.");
        header.setFont(new Font("Segoe UI", Font.BOLD, 16));
        header.setBorder(BorderFactory.createEmptyBorder(12, 12, 8, 12));

        JTextField nameField = new JTextField();
        nameField.setPreferredSize(new Dimension(220, 28));

        JButton greetButton = new JButton("Greet");

        JLabel output = new JLabel("Your greeting will appear here.");
        output.setForeground(new Color(25, 85, 15));
        output.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        output.setBorder(BorderFactory.createEmptyBorder(8, 0, 0, 0));

        JLabel counter = new JLabel("Greetings sent: 0");
        counter.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        counter.setForeground(new Color(90, 90, 90));

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createEmptyBorder(8, 12, 12, 12));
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

        frame.getContentPane().setLayout(new BorderLayout());
        frame.getContentPane().add(header, BorderLayout.NORTH);
        frame.getContentPane().add(formPanel, BorderLayout.CENTER);

        frame.setSize(520, 240);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
