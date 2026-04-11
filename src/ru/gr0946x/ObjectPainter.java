package ru.gr0946x;

import java.awt.*;
import java.awt.image.BufferedImage;

public class ObjectPainter {

    private int width;
    private int height;
    public ObjectPainter(int width, int height){
        this.width = width;
        this.height = height;
    }
    public void paint(Graphics g){
        var procs = Runtime.getRuntime().availableProcessors();
        var colors = new Color[procs];
        for (int i = 0; i< procs; i++){
            colors[i] = new Color(
                    (float)Math.random(),
                    (float)Math.random(),
                    (float)Math.random()
            );
        }
        for (int k = 0; k < procs; k++) {
            final int colorIndex = k;
            BufferedImage bi = new BufferedImage(
                    width / procs + 1,
                    height,
                    BufferedImage.TYPE_INT_RGB
            );
            var iGr = bi.getGraphics();
            var th = new Thread(() -> {
                for (int i = 0; i <= width / procs; i+=4){
                    for (int j = 0; j < height; j++){
                        iGr.setColor(colors[colorIndex]);
                        iGr.fillRect(i, j, 4, 1);
                        try {
                            Thread.sleep(1);
                        } catch (InterruptedException e) {
                        }
                    }
                }
                synchronized (g){
                    g.drawImage(bi, colorIndex * width / procs, 0, null);
                }
            });
            th.start();
        }
    }
}
