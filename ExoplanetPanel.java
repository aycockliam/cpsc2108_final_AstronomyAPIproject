import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import javax.swing.JButton;
import javax.swing.JPanel;

public class ExoplanetPanel extends JPanel {
    private JButton request = new JButton("Request");

    public ExoplanetPanel(Window w) {
        this.add(request);
        this.setLayout(new FlowLayout(FlowLayout.CENTER));
        this.setBackground(Color.gray);
        initializeListener(request);
    }

    private void initializeListener(JButton b) {
        // Make an event listener for the "Confirm" button.
        b.addActionListener((ActionEvent e) -> {
            System.out.println("Request from exoplanet pane pressed!");
        });
    }

    
}