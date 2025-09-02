import java.awt.Color;
import java.awt.Graphics;

import javax.swing.ImageIcon;

public class Bomb {
    boolean explode = false;
    int x;
    int y;

    public Bomb(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void fall() {
        y += 5;
        x += 0;

    }

    public void explode() {
        System.out.println("exploded");

    }

    public void draw(ImageIcon image, Graphics g) {
        // Draw the image if itexists, otherwise draw a rectangle
        if (explode == false) {
            if (image != null && image.getImage() != null) {
                g.drawImage(image.getImage(), x, y, 50, 100, null);

            } else {
                g.setColor(Color.BLUE);
                g.fillRect(x, y, 50, 100);
            }
        } else {
            g.setColor(Color.ORANGE);
            g.fillRect(x, y, 200, 200);
        }
    }
}
