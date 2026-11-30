
import javax.swing.SwingUtilities;

public class Launcher {
    public static void main(String[] args) {
        
        // Learned from Java Code Junkie
        // Stated in the place I learned this it makes the program threadsafe.
        SwingUtilities.invokeLater(new Runnable() {
            
            @Override
            public void run(){
                Window main = new Window();
            }
        });
    }
}
