import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import javax.swing.JButton;
import javax.swing.JPanel;

public class NEOPanel extends JPanel {
    private final JButton request = new JButton("Request");

    public NEOPanel(Window w) {
        this.setName("NEO Panel");
        this.setLayout(new FlowLayout(FlowLayout.CENTER));
        this.setBackground(Color.gray);
        this.add(request);
        initializeListener();
    }

    private void initializeListener() {
        // Make an event listener for the "Confirm" button.
        request.addActionListener((ActionEvent e) -> {
            System.out.println("Request from NEO pane pressed!");
        });
    }
}