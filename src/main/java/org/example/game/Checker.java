package org.example.game;

import java.awt.*;

public class Checker {

    boolean isBlack;
    int x;
    int y;
    boolean isQueen;
    static int cellSize = 96;
    static int r = 35;

    public Checker(boolean isBlack, boolean isQueen, int x, int y){
        this.isBlack = isBlack;
        this.isQueen = isQueen;
        this.x = x;
        this.y = y;
    }

    public void draw(Graphics g){
            if(isBlack)g.setColor(Color.yellow);
            else g.setColor(Color.blue);
            fillOval(x * cellSize+cellSize/2, y * cellSize+cellSize/2, r*2, r*2, g);
    }

    public boolean checkCollision(int mouseX, int mouseY){
        int dX = x * cellSize+cellSize/2 - mouseX;
        int dY = y * cellSize+cellSize/2 - mouseY;
        if(dX*dX + dY*dY > r*r){
            return false;
        }
        return true;
    }

    void fillOval(int x, int y, int width, int height, Graphics g) {
        g.fillOval(x - width/2, y - height/2, width, height);
    }

    public void drawHalo(Graphics g){
        g.setColor(Color.white);
        g.drawOval(x * cellSize, y * cellSize, cellSize, cellSize);
    }
}
