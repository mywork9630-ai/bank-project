package org.example.other;

import java.awt.*;

public class Button {
    int x = 100;
    int y = 100;
    int rectWidth = 200;
    int rectHeight = 100;
    Color color = Color.black;
    Color color1 = Color.red;

    public boolean checkMouseCollision(int mouseX, int mouseY){
        if(mouseX > x - rectWidth/2 && mouseX < x + rectWidth/2 && mouseY > y - rectHeight/2
                && mouseY < y + rectHeight/2){
            return true;
        }
        return false;
    }

    public void drawButton(int mouseX, int mouseY, Graphics g){
        if(checkMouseCollision(mouseX, mouseY)) g.setColor(color1);
        else g.setColor(color);
        g.fillRect(x, y, rectWidth, rectHeight);
    }
}
