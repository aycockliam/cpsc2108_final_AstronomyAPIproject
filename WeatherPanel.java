
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class WeatherPanel extends JPanel {

    private JTextField textField = new JTextField();
    //private JPanel panel = new JPanel();
    private JLabel instructions = new JLabel("Please enter your NASA API key 3:");
    private JButton confirm = new JButton("Confirm");
    private String key = "WfbWMjfkmfqgrqNQWhjMhPdJHTdgNGtkM8MCNNqK";


    public WeatherPanel() {
        this.setName("homePanel");
        this.add(instructions);
        this.add(textField);
        this.add(confirm);
        this.setLayout(new FlowLayout(FlowLayout.CENTER));
        this.setBackground(Color.gray);
        initializeListener(confirm);

    }

    public JPanel getPanel(){
        return this;
    }


    private void initializeListener(JButton b) {
        // Make an event listener for the "Confirm" button.
        b.addActionListener(new ActionListener() {
        @Override 
        public void actionPerformed(ActionEvent e) {
            if (!textField.getText().equals("")){
                key = textField.getText();
                System.out.println(key);
            } else {}
        }});
    }

    
}