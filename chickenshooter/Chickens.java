package chickenshooter;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Random;
import static javax.swing.JOptionPane.showMessageDialog;

public class Chickens extends JPanel {
    private ArrayList<Chicken> chickens;
    private ArrayList<Bullet> bullets;
    private Shooter shooter;
    private Timer timer;

    public Chickens() {
        chickens = new ArrayList<>();
        bullets = new ArrayList<>();
        shooter = new Shooter();
        setPreferredSize(new Dimension(800, 600));
        setBackground(Color.WHITE);

        for (int i = 0; i < 20; i++) {
            chickens.add(new Chicken());
        }

        timer = new Timer(10, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                for (Chicken chicken : chickens) {
                    chicken.move();
                }
                Iterator<Bullet> bulletIterator = bullets.iterator();
                while (bulletIterator.hasNext()) {
                    Bullet bullet = bulletIterator.next();
                    bullet.move();
                    if (bullet.y < 0) {
                        bulletIterator.remove();
                    }
                }
                checkCollisions();
                repaint();
            }
        });
        timer.start();

        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                shooter.handleKeyPress(e);
            }
        });
        setFocusable(true);
    }

    private void checkCollisions() {
        Iterator<Chicken> chickenIterator = chickens.iterator();
        while (chickenIterator.hasNext()) {
            Chicken chicken = chickenIterator.next();
            Rectangle chickenRect = new Rectangle(chicken.x, chicken.y, 20, 20);
            for (Bullet bullet : bullets) {
                Rectangle bulletRect = new Rectangle(bullet.x, bullet.y, 5, 10);
                if (chickenRect.intersects(bulletRect)) {
                    chickenIterator.remove();
                    break;
                }
                Rectangle shooterRect = new Rectangle(shooter.x, shooter.y, 20, 20);
                if (chickenRect.intersects(shooterRect)) {
                    showMessageDialog(null, "Game Over!");
                    System.exit(0);
                }

            }
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        for (Chicken chicken : chickens) {
            chicken.draw(g);
        }
        for (Bullet bullet : bullets) {
            bullet.draw(g);
        }
        shooter.draw(g);
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Chicken Shooter");
        Chickens panel = new Chickens();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(panel);
        frame.pack();
        frame.setVisible(true);
    }

    class Chicken {
        int x, y;
        int dx, dy;

        public Chicken() {
            Random rand = new Random();
            x = rand.nextInt(750);
            y = rand.nextInt(550);
            dx = rand.nextInt(3) + 1;
            dy = rand.nextInt(3) + 1;
        }

        public void move() {
            x += dx;
            y += dy;
            if (x <= 0 || x >= 780)
                dx = -dx;
            if (y <= 0 || y >= 580)
                dy = -dy;
        }

        public void draw(Graphics g) {
            g.setColor(Color.RED);
            g.fillOval(x, y, 20, 20);
        }
    }

    class Shooter {
        int x = 390, y = 550;
        int speed = 100;

        public void handleKeyPress(KeyEvent e) {
            switch (e.getKeyCode()) {
                case KeyEvent.VK_LEFT:
                    if (x > 0)
                        x -= speed;
                    break;
                case KeyEvent.VK_RIGHT:
                    if (x < 780)
                        x += speed;
                    break;
                case KeyEvent.VK_UP:
                    if (y > 0)
                        y -= speed;
                    break;
                case KeyEvent.VK_DOWN:
                    if (y < 580)
                        y += speed;
                    break;
                case KeyEvent.VK_SPACE:
                    bullets.add(new Bullet(x + 7, y));
                    break;
            }
        }

        public void draw(Graphics g) {
            g.setColor(Color.BLUE);
            g.fillRect(x, y, 20, 20);
        }
    }

    class Bullet {
        int x, y;
        int dy = 15;

        public Bullet(int x, int y) {
            this.x = x;
            this.y = y;
        }

        public void move() {
            y -= dy;
        }

        public void draw(Graphics g) {
            g.setColor(Color.BLACK);
            g.fillRect(x, y, 5, 10);
        }
    }
}
