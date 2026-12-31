package org.example.other;
import java.awt.*;

public class Ball {
    static int xMax = 760;
    static int xMin = 10;
    static int yMax = 760;
    static int yMin = 10;
    int x = 390;
    int y = 404;
    int vX = 6;
    int vY = 4;
    int r = 20;
    Color color = Color.black;

    public Ball(){}

    public Ball(int x, int y, int vX, int vY, int r, Color color){
        this.x = x;
        this.y = y;
        this.vX = vX;
        this.vY = vY;
        this.r = r;
        this.color = color;
    }

    public void setRandom(){
        Color[] arr = {Color.orange, Color.yellow, Color.blue, Color.pink, Color.green};
        int r = (int) (Math.random() * arr.length);
        color = arr[r];
    }

    public void move(){
        x += vX;
        y += vY;
        if(x >= xMax-r || x <= xMin+r) {
            vX = -vX;
            setRandom();
        }
        if(y >= yMax-r || y <= yMin+r) {
            vY = -vY;
            setRandom();
        }
    }

    public void drawBall(Graphics g){
        g.setColor(color);
        g.fillOval(x-r, y-r, r*2, r*2);
    }
}
