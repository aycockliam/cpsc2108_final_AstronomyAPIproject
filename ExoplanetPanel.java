
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class ExoplanetPanel extends JPanel {

    private JTextField textField = new JTextField();
    private JLabel instructions = new JLabel("Please enter your NASA API key 2:");
    private JButton request = new JButton("Request");



    public ExoplanetPanel() {
        this.add(instructions);
        this.add(textField);
        this.add(request);
        this.setLayout(new FlowLayout(FlowLayout.CENTER));
        this.setBackground(Color.gray);
        initializeListener(request);
    }

    private void initializeListener(JButton b) {
        // Make an event listener for the "Confirm" button.
        b.addActionListener(new ActionListener() {
        @Override 
        public void actionPerformed(ActionEvent e) {
            if (!textField.getText().equals("")){
            
                //System.out.println(key);
            } else {}
        }});
    }

    
}