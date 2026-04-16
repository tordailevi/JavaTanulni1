package view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AnimatedBackgroundPanel extends JPanel {

    private int x = 0;

    public AnimatedBackgroundPanel() {
        Timer timer = new Timer(1, new ActionListener() { // ~60 FPS
            @Override
            public void actionPerformed(ActionEvent e) {
                x += 2;
                if (x > getWidth()) {
                    x = 0;
                }
                repaint();
            }
        });
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g;

        // háttér
        g2.setColor(Color.BLACK);
        g2.fillRect(0, 0, getWidth(), getHeight());

        // animált elem (pl. mozgó kék sáv)
        g2.setColor(Color.CYAN);
        g2.fillRect(x, 50, 100, 30);
    }
}