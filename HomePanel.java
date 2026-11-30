
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Panel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class HomePanel extends JPanel{
    private JLabel instructions = new JLabel("Welcome to the NASA API Program.\n \n Please put your NASA Open API key in the text field above and click confirm. \n \n Otherwise it will default to mine. :)");



    public HomePanel(JFrame window) {
        this.setName("homePanel");
        this.add(instructions);
        this.setLayout(new FlowLayout(FlowLayout.CENTER));
        this.setBackground(Color.gray);
        // initializeListener(confirm, window);

    }

    public JPanel getPanel(){
        return this;
    }


    private void initializeListener(JButton b, JFrame w) {
        // Make an event listener for the "Confirm" button.
        b.addActionListener(new ActionListener() {
        @Override 
        public void actionPerformed(ActionEvent e) {
            //if (!textField.getText().equals("")){
                //key = textField.getText();
                //System.out.println(key);
                //w.setSize(1000, 1000);
            //} else {}
        }});
    }

    
}