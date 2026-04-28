import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextArea;

public class HelpPanel extends JPanel {
    public HelpPanel() {
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createEmptyBorder(8, 12, 12, 12));

        JLabel title = new JLabel("Help");
        title.setFont(new Font("Segoe UI", Font.BOLD, 16));
        title.setBorder(BorderFactory.createEmptyBorder(4, 0, 8, 0));

        JTextArea info = new JTextArea(
                "Tips:\n" +
                "- Use the Login button to enter the app.\n" +
                "- Register creates a new account.\n" +
                "- Forgot Password lets you reset a password.\n" +
                "- Try adding more panels in the src folder."
        );
        info.setEditable(false);
        info.setFocusable(false);
        info.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        info.setForeground(new Color(50, 50, 50));
        info.setBackground(getBackground());

        add(title, BorderLayout.NORTH);
        add(info, BorderLayout.CENTER);
    }
}
