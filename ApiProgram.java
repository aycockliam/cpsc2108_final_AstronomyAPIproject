import javax.swing.*;

class ApiProgram extends JFrame{
    public ApiProgram(){
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JFrame frame = new JFrame();
        frame.setSize(400, 300);

        JButton button1 = new JButton("Button 1!");
        button1.setBounds(150, 200, 220, 50);

        JButton button2 = new JButton("Button 2!");
        button2.setBounds(getBounds());

        JButton button3 = new JButton("Button 3!");
        button3.setBounds(getBounds());

        frame.add(button1);

        frame.setVisible(true);
    }

    public static void main(String[] args){
        ApiProgram program = new ApiProgram();
    }
}