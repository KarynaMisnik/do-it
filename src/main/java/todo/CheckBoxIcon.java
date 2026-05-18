package todo;

import javax.swing.*;
import java.awt.*;

public class CheckBoxIcon implements Icon {

    private static final int SIZE = 28;
    private final boolean selected;

    public CheckBoxIcon(boolean selected) {
        this.selected = selected;
    }

    @Override
    public int getIconWidth() {
        return SIZE;
    }

    @Override
    public int getIconHeight() {
        return SIZE;
    }

    @Override
    public void paintIcon(Component c, Graphics g, int x, int y) {
        Graphics2D g2 = (Graphics2D) g.create();

        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        g2.setColor(c.getForeground());
        g2.setStroke(new BasicStroke(2));

        // Checkbox border
        g2.drawRoundRect(x + 1, y + 1, SIZE - 3, SIZE - 3, 5, 5);

        // Checkmark
        if (selected) {
            g2.setStroke(new BasicStroke(3));
            g2.drawLine(x + 6, y + 14, x + 12, y + 20);
            g2.drawLine(x + 12, y + 20, x + 22, y + 7);
        }

        g2.dispose();
    }
}