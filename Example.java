import javax.swing.JButton;
import javax.swing.JFrame;
import java.awt.FlowLayout;

public class Example {
    public static void main(String[] args){
        JFrame f =new JFrame("WindowAdapter Example");
        f.setSize(300,300);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLayout(new FlowLayout());

        for (int i=1;i<=5;i++){
            f.add(new JButton("Button"+ i));
        }
        f.setVisible(true);
    }
    
}
