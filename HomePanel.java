
import java.awt.Color;
import java.awt.FlowLayout;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class HomePanel extends JPanel{
    private JLabel instructions = new JLabel("Welcome to the NASA API Program.\n \n Please put your NASA Open API key in the text field above and click confirm. \n \n Otherwise it will default to mine. :)");



    public HomePanel(JFrame window) {
        this.setName("homePanel");
        this.add(instructions);
        this.setLayout(new FlowLayout(FlowLayout.CENTER));
        this.setBackground(Color.gray);

    }
    
}