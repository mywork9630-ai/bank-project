package org.example.other;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;

public class Game extends JPanel {

    int cellSize = 96;
    Graphics g;
    int time = 0;
    int xMax = 760;
    int xMin = 10;
    int yMax = 760;
    int yMin = 10;
    int x = 390;
    int y = 710;
    int rectWidth = 100;
    int rectLength = 40;
    int xSpeed = 6;
    int mouseX;
    int mouseY;
    boolean mousePressed;
    Ball ball1 = new Ball();
    Ball ball2 = new Ball(200, 200, 2, 3, 40, Color.black);

    static void main() {
        JFrame frame = new JFrame("Drawing");
        frame.add(new Game());
        frame.setSize(785, 808);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }

    public Game() {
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
               time++;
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
        this.g = g;
        g.drawRect(xMin, yMin, xMax-xMin, yMax-yMin);
        chessBoard(g);
    }

    public void frame1(Graphics g){
        if(mousePressed){
            x += sg(mouseX - x) * xSpeed;
        }
        if(ball1.y+ball1.r+rectLength/2 >= y && ball1.x <= x+rectWidth/2 && ball1.x >= x-rectWidth/2){
            ball1.vY= -ball1.vY;
        }
        fillRect(x, y, rectWidth, rectLength);
        ball1.move();
        ball1.drawBall(g);
    }

    public void frame(Graphics g){
        ball1.move();
        ball1.drawBall(g);
        ball2.move();
        ball2.drawBall(g);
    }

    public void chessBoard(Graphics g){
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                if ((i + j) % 2 == 1) g.setColor(Color.white);
                else g.setColor(Color.black);
                g.fillRect(cellSize * i, cellSize * j, cellSize, cellSize);
                if(i <= 2) {
                    if ((i + j) % 2 == 0) {
                        g.setColor(Color.blue);
                        fillOval(cellSize/2 + cellSize * i, cellSize/2 + cellSize * j, 70, 70);
                    }
                }
                if(i >= 5) {
                    if ((i + j) % 2 == 0) {
                        g.setColor(Color.yellow);
                        fillOval(cellSize/2 + cellSize * i, cellSize/2 + cellSize * j, 70, 70);
                    }
                }
            }
        }
    }

    void drawOval(int x, int y, int width, int height) {
        g.drawOval(x - width/2, y - height/2, width, height);
    }

    void fillOval(int x, int y, int width, int height) {
        g.fillOval(x - width/2, y - height/2, width, height);
    }

    void drawRect(int x, int y, int width, int height) {
        g.drawRect(x - width/2, y - height/2, width, height);
    }

    void fillRect(int x, int y, int width, int height) {
        g.fillRect(x - width/2, y - height/2, width, height);
    }

    void fillTriangle(int[] arr) {
        g.fillPolygon(new int[]{arr[0], arr[1], arr[2]},
            new int[]{arr[3],arr[4], arr[5]},3);
    }

    int sg(int a){
        if(a < 0) return -1;
        if(a == 0) return 0;
        return 1;
    }

}
