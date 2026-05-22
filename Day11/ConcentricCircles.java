
import java.applet.Applet;
import java.awt.*;
import java.util.Random;

public class ConcentricCircles extends Applet {
    public void paint(Graphics g) {
        int centerX = getWidth() / 2;
        int centerY = getHeight() / 2;
        Random rand = new Random();

        // Draw circles with radii increasing by 10, random color
        for (int r = 10; r < Math.min(centerX, centerY); r += 10) {
            Color randomColor = new Color(
                rand.nextInt(256),
                rand.nextInt(256),
                rand.nextInt(256)
            );
            g.setColor(randomColor);
            g.drawOval(centerX - r, centerY - r, 2 * r, 2 * r);
        }
    }
}
