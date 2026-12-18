/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package btthuchanh1;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

/**
 *
 * @author ubuntu
 */
public class Ball {
    private JPanel box;
    private static final int XSIZE = 10;
    private static final int YSIZE = 10;
    private int x = 0;
    private int y = 0;
    private int dx = 2;
    private int dy = 2;
    
    public Ball(JPanel p) {
        box = p;
    }
    
    public void draw() {
        Graphics g = box.getGraphics();
        g.fillOval(x, y, XSIZE, YSIZE);
        g.dispose();
    }
    
    public void move() {
        // Xoa hinh cu bang cach ve de len
        Graphics g = box.getGraphics();
        g.setXORMode(Color.CYAN);
        g.fillOval(x, y, XSIZE, YSIZE);

        x += dx;
        y += dy;

        Dimension d = box.getSize();

        // Kiem tra co dung cac canh
        if (x < 0) {
            x = 0;
            dx = -dx;
        }

        if (x + XSIZE >= d.getWidth()) {
            x = d.width - XSIZE;
            dx = -dx;
        }

        if (y < 0) {
            y = 0;
            dy = -dy;
        }

        if (y + YSIZE >= d.getHeight()) {
            y = d.height - YSIZE;
            dy = -dy;
        }

        g.fillOval(x, y, dx, XSIZE);
        g.dispose();
    }
    
    public void bounce() {
        draw();

        for (int i = 0; i < 1000; i++) {
            move();

            try {
                Thread.sleep(5);
            } catch (InterruptedException ex) {
                JOptionPane.showMessageDialog(
                    null,
                    ex.toString(),
                    "Thong bao loi",
                    JOptionPane.ERROR_MESSAGE
                );
            }
        }
    }
}
