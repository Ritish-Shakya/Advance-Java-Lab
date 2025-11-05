import javax.swing.*;
import java.awt.*;

public class MyJFrame extends JFrame {
    public MyJFrame() {
        setTitle("My JFrame");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 300);
        setLocation(100, 100);
        setResizable(false);

        
        setLayout(new FlowLayout());

        JButton button = new JButton("Click Me!");
        add(button);

       
        Image img = new ImageIcon("E:/PROJECT/fish1.png").getImage();
        setIconImage(img);

        setVisible(true); 
    }

    public static void main(String[] args) {
        new MyJFrame();
    }
}
