package org.example.game;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;
import java.util.ArrayList;
import java.util.List;

public class CheckerGame extends JPanel {

    int mouseX;
    int mouseY;
    boolean mousePressed;
    boolean wasMousePressed;
    static List<Checker> board = new ArrayList<>();
    int cellSize = 96;
    Checker captured;

    static void main() {
        fillBoard(board);
        JFrame frame = new JFrame("Drawing");
        frame.add(new CheckerGame());
        frame.setSize(785, 808);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }

    public CheckerGame() {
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
        drawBoard(g);
        drawCheckers(g);
        if (mousePressed && !wasMousePressed) {

            captured = null;
            for (Checker checker : board) {
                if (checker.checkCollision(mouseX, mouseY)) captured = checker;
            }
        }
        if(captured != null) captured.drawHalo(g);
        wasMousePressed = mousePressed;
    }

    public static void fillBoard(List<Checker> board){
        for(int i = 0; i < 8; i++) {
            for(int j = 0; j < 8; j++) {
                if((i + j) % 2 == 0 && i < 3) {
                    board.add(new Checker(false, false, j, i));
                }
                if((i + j) % 2 == 0 && i > 4) {
                    board.add(new Checker(true, false, j, i));
                }
            }
        }
    }

    public void drawCheckers(Graphics g){
        for(Checker element: board) {
            element.draw(g);
        }
    }

    public void drawBoard(Graphics g){
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                if ((i + j) % 2 == 1) g.setColor(Color.white);
                else g.setColor(Color.black);
                g.fillRect(cellSize * i, cellSize * j, cellSize, cellSize);
            }
        }
    }
}