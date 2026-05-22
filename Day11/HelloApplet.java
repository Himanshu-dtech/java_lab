import java.applet.Applet;
import java.awt.*;

public class HelloApplet extends Applet implements Runnable {
    String paramMessage;          // from HTML parameter
    String displayedText = "";
    int phase = 0;
    Thread t;

    public void init() {
        paramMessage = getParameter("extra");
        if (paramMessage == null) paramMessage = "How are you?";
        t = new Thread(this);
        t.start();
    }

    public void run() {
        String[] phases = {
            "Hello friends!",
            "Hello friends! I am fine.",
            "Hello friends! I am fine. " + paramMessage
        };
        for (int i = 0; i < phases.length; i++) {
            displayedText = phases[i];
            repaint();
            try { Thread.sleep(2000); } catch (InterruptedException e) {}
        }
    }

    public void paint(Graphics g) {
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString(displayedText, 10, 100);
    }
}
