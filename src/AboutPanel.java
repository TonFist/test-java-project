import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextArea;

public class AboutPanel extends JPanel {
    public AboutPanel() {
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createEmptyBorder(8, 12, 12, 12));

        JLabel title = new JLabel("About");
        title.setFont(new Font("Segoe UI", Font.BOLD, 16));
        title.setBorder(BorderFactory.createEmptyBorder(4, 0, 8, 0));

        JTextArea info = new JTextArea(
                "Student Greeting App\n" +
                "Version: 1.1\n\n" +
                "This demo shows a simple login, greeting, and\n" +
                "password reset flow built with Java Swing.\n" +
                "Feel free to extend it with your own pages."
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
