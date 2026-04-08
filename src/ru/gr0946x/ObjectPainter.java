package ru.gr0946x;

import java.awt.*;

public class ObjectPainter {
    public void paint(Graphics g){
        g.setColor(Color.BLUE);
        g.fillOval(20, 50, 100, 60);
        g.setColor(Color.CYAN);
        g.fillRect(60, 10, 230, 240);
    }
}
