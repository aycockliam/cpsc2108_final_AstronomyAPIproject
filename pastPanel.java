import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.LayoutManager;
import javax.swing.JPanel;

public class pastPanel extends JPanel{

    public pastPanel(Window w) {
        this.setName("homePanel");
        this.setLayout((LayoutManager) new FlowLayout(FlowLayout.CENTER));
        this.setBackground(Color.gray);
    }
}
