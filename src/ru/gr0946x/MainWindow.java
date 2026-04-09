package ru.gr0946x;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;

public class MainWindow extends JFrame {

    JPanel mainPanel;
    public MainWindow(){
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(600, 500));
        mainPanel = new JPanel();
        mainPanel.setBackground(Color.WHITE);
        mainPanel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                super.mouseClicked(e);
                var op = new ObjectPainter(mainPanel.getWidth(), mainPanel.getHeight());
                op.paint(mainPanel.getGraphics());
            }
        });
        add(mainPanel);

    }
}
