import javax.swing.*;
import java.awt.*;
import java.util.*;

public class Design extends JPanel {
    Random rand = new Random();
    int[] num = new int[10];

    public int[] apple(int[] nums) {
        Random rand = new Random();
        for (int i = 0; i < nums.length; i++) {
            nums[i] = rand.nextInt(100);
        }
        return nums;
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(Color.RED);
        g.fillOval(50, 50, 100, 100);
        g.setColor(Color.BLUE);
        g.fillRect(200, 50, 100, 100);

    }

    public JFrame init() {
        JFrame jFrame = new JFrame();
        jFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        jFrame.setSize(300, 300);

        jFrame.setVisible(true);
        return jFrame;
    }

    public static void main(String[] args) {
        Design design = new Design();
        int[] num = new int[10];
        int[] james = design.apple(num);
        for (int j = 0; j < james.length; j++) {
            System.out.print(james[j] + " ");
        }
        design.init();

    }
}
