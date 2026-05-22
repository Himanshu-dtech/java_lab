import java.applet.Applet;
import java.awt.*;
import java.awt.event.*;

public class ColorShapeApplet extends Applet implements ActionListener {
    TextField redField, greenField, blueField;
    Choice shapeChoice;
    Button drawBtn;
    int red = 0, green = 0, blue = 0;
    String shape = "Rectangle";

    public void init() {
        setLayout(new FlowLayout());

        add(new Label("Red (0-255):"));
        redField = new TextField("255", 5);
        add(redField);

        add(new Label("Green:"));
        greenField = new TextField("0", 5);
        add(greenField);

        add(new Label("Blue:"));
        blueField = new TextField("0", 5);
        add(blueField);

        add(new Label("Shape:"));
        shapeChoice = new Choice();
        shapeChoice.add("Rectangle");
        shapeChoice.add("Oval");
        shapeChoice.add("Line");
        add(shapeChoice);

        drawBtn = new Button("Draw");
        drawBtn.addActionListener(this);
        add(drawBtn);
    }

    public void actionPerformed(ActionEvent e) {
        // Read colours from text fields
        try {
            red = Integer.parseInt(redField.getText());
            green = Integer.parseInt(greenField.getText());
            blue = Integer.parseInt(blueField.getText());
        } catch (NumberFormatException ex) {
            // ignore, keep previous
        }
        shape = shapeChoice.getSelectedItem();
        repaint();
    }

    public void paint(Graphics g) {
        Color myColor = new Color(
            Math.min(255, Math.max(0, red)),
            Math.min(255, Math.max(0, green)),
            Math.min(255, Math.max(0, blue))
        );
        g.setColor(myColor);

        int x = 150, y = 150, width = 200, height = 150;

        switch (shape) {
            case "Rectangle":
                g.fillRect(x, y, width, height);
                break;
            case "Oval":
                g.fillOval(x, y, width, height);
                break;
            case "Line":
                g.drawLine(x, y, x + width, y + height);
                break;
        }
    }
}