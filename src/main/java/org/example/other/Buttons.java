package org.example.other;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;

public class Buttons extends JPanel{
    int mouseX;
    int mouseY;
    boolean mousePressed;
    int x = 200;
    int y = 200;
    int rectWidth = 300;
    int rectHeight = 150;
    Color color = Color.black;
    int dX;
    int dY;
    boolean isCaptured;
    boolean wasPressed;

    static void main() {
        JFrame frame = new JFrame("Drawing");
        frame.add(new Buttons());
        frame.setSize(785, 808);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }

    public Buttons() {
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseReleased(MouseEvent e){
                mousePressed = false;
            }
            @Override
            public void mousePressed(MouseEvent e) {
                mousePressed = true;
            }
        });
        addMouseMotionListener(new MouseMotionAdapter() {
            @Override
            public void mouseDragged(MouseEvent e){
                mouseX = e.getX();
                mouseY = e.getY();
            }
            @Override
            public void mouseMoved(MouseEvent e) {
                mouseX = e.getX();
                mouseY = e.getY();
            }
        });
        Thread thread = new Thread(() -> {
            while(true){
                repaint();
                try { Thread.sleep(16); }
                catch (Exception e) {}
            }
        });
        thread.start();
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        if(mouseX > x - rectWidth/2 && mouseX < x + rectWidth/2 && mouseY > y - rectHeight/2
                && mouseY < y + rectHeight/2){
            color = Color.blue;
        }
        else color = Color.yellow;

        if(mouseX > x - rectWidth/2 && mouseX < x + rectWidth/2 && mouseY > y - rectHeight/2
                && mouseY < y + rectHeight/2 && mousePressed && !wasPressed){
            dX = x - mouseX;
            dY = y - mouseY;
            isCaptured = true;
        }
        if(isCaptured && mousePressed){
            x = dX + mouseX;
            y = dY + mouseY;
        }
        if(isCaptured && !mousePressed){
            isCaptured = false;
        }
        wasPressed = mousePressed;
        g.setColor(color);
        fillRect(x, y, rectWidth, rectHeight, g);
    }

    void fillRect(int x, int y, int width, int height, Graphics g) {
        g.fillRect(x - width/2, y - height/2, width, height);
    }

    void fillOval(int x, int y, int width, int height, Graphics g) {
        g.fillOval(x - width/2, y - height/2, width, height);
    }

}
