package ru.gr0946x;

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;

public class MainWindow extends JFrame {

    JPanel mainPanel;
    ObjectPainter op = new ObjectPainter();
    BufferedImage bi;
    public MainWindow(){
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(600, 500));
        mainPanel = new JPanel(){
            @Override
            public void paint(Graphics g){
                super.paint(g);
                bi = new BufferedImage(
                        mainPanel.getWidth(),
                        mainPanel.getHeight(),
                        BufferedImage.TYPE_INT_RGB
                );
                var iGr = bi.getGraphics();
                iGr.setColor(Color.WHITE);
                iGr.fillRect(0, 0, bi.getWidth(), bi.getHeight());
                op.paint(iGr);
                g.drawImage(bi, 0, 0, null);
            }
        };
        mainPanel.setBackground(Color.WHITE);
        add(mainPanel);

    }
}
