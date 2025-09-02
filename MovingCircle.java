
import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class MovingCircle extends JPanel implements KeyListener {

    private int x, y;
    private int radius = 20;
    private final int step = 10;

    public MovingCircle() {
        x = 100;
        y = 100;
        setFocusable(true);
        addKeyListener(this);
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(Color.RED);
        g.fillOval(x - radius, y - radius, 2 * radius, 2 * radius);
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int keyCode = e.getKeyCode();
        switch (keyCode) {
            case KeyEvent.VK_UP:
                y -= step;
                break;
            case KeyEvent.VK_DOWN:
                y += step;
                break;
            case KeyEvent.VK_LEFT:
                x -= step;
                break;
            case KeyEvent.VK_RIGHT:
                x += step;
                break;
            case KeyEvent.VK_SPACE:
                radius += 10;
                break;
            case KeyEvent.VK_0:
                radius -= 10;
                break;

        }
        repaint();
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }

    @Override
    public void keyReleased(KeyEvent e) {

    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Moving Circle");
        MovingCircle panel = new MovingCircle();
        frame.add(panel);
        frame.setSize(400, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}