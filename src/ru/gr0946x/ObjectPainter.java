package ru.gr0946x;

import java.awt.*;

public class ObjectPainter {

    private int width;
    private int height;
    public ObjectPainter(int width, int height){
        this.width = width;
        this.height = height;
    }
    public void paint(Graphics g){
        g.setColor(Color.BLUE);
        var colors = new Color[]{
                Color.RED,
                Color.YELLOW,
                Color.GREEN,
                Color.BLUE,
        };
        for (int k = 0; k < 4; k++) {
            final int colorIndex = k;
            var th = new Thread(() -> {
                for (int i = 4 * colorIndex; i < width; i+=4*4){

                    for (int j = 0; j < height; j++){
                        synchronized (g) {
                            g.setColor(colors[(i / 4) % 4]);
                            g.fillRect(i, j, 4, 1);
                        }
                        try {
                            Thread.sleep(1);
                        } catch (InterruptedException e) {
                        }
                    }
                }
            });
            th.start();
        }
    }
}
