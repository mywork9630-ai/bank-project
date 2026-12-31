package org.example.other;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;
import java.util.ArrayList;
import java.util.List;

public class Chess extends JPanel{

    boolean mousePressed;
    int mouseX;
    int mouseY;
    static int[][] board = new int[8][8];


    static void main() {
        fillNewBoard(board);
        JFrame frame = new JFrame("Drawing");
        frame.add(new Chess());
        frame.setSize(785, 808);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }

    public Chess() {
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
        frame(g);
    }

    public void frame(Graphics g){
    }

    public static void fillNewBoard(int[][] board) {
        for(int i = 0; i < 8; i++){
            for(int j = 0; j < 8; j++){
                if ((i + j) % 2 == 0) {
                    if (i < 3) board[j][i] = 1;
                    if (i > 4) board[j][i] = -1;
                }
            }
        }
    }

    public static void printBoard(int[][] board){
        for(int i = 0; i < 8; i++){
            for(int j = 0; j < 8; j++){
                if (board[j][i] < 0) IO.print("  "+board[j][i]);
                else IO.print("   "+board[j][i]);
            }
            IO.println();
        }
    }

    public static List<int[][]> getAllMoves(int[][] board,int x,int y){
        List<int[][]> res = new ArrayList<>();
        if(board[x][y] == 1 || board[x][y] == -1){
            res.addAll(checkerMoves(board, x, y));
            res.addAll(checkerCaptures(board, x, y));
        }
        if(board[x][y] == 2 || board[x][y] == -2){
            res.addAll(queenMoves(board, x, y));
            res.addAll(queenCaptures(board, x, y));
        }
        return res;
    }

    public static List<int[][]> checkerMoves(int[][] board,int x,int y){
        List<int[][]> res = new ArrayList<>();
        int s = board[x][y];
        if(x != 0 && board[x-1][y+s] == 0){
            int[][] board2 = copyArray(board);
            board2[x-1][y+s] = s;
            board2[x][y] = 0;
            res.add(board2);
        }
        if(x < 7 && board[x+1][y+s] == 0){
            int[][] board3 = copyArray(board);
            board3[x+1][y+s] = s;
            board3[x][y] = 0;
            res.add(board3);
        }
        return res;
    }

    public static List<int[][]> checkerCaptures(int[][] board, int x, int y){
        List<int[][]> res = new ArrayList<>();
        int s = board[x][y];
        if(y+s*2 < 8 &&y+s*2 >= 0 && x > 1 && opposite(board[x-1][y+s], s) && board[x-2][y+s*2] == 0){
            int[][] board2 = copyArray(board);
            board2[x-2][y+s*2] = s;
            board2[x][y] = 0;
            board2[x-1][y+s] = 0;
            res.add(board2);
        }
        if(y+s*2 < 8 &&y+s*2 >= 0 && x < 6 && opposite(board[x+1][y+s], s) && board[x+2][y+s*2] == 0){
            int[][] board3 = copyArray(board);
            board3[x+2][y+s*2] = s;
            board3[x+1][y+s] = 0;
            board3[x][y] = 0;
            res.add(board3);
        }
        return res;
    }

    public static List<int[][]> queenCaptures(int[][] board, int x, int y){
        List<int[][]> res = new ArrayList<>();
        directCaptures(res, x, y, -1, -1, board);
        directCaptures(res, x, y, -1, 1, board);
        directCaptures(res, x, y, 1, -1, board);
        directCaptures(res, x, y, 1, 1, board);
        return res;
    }

    public static List<int[][]> queenMoves(int[][] board, int x, int y){
        List<int[][]> res = new ArrayList<>();
        direct(res, x, y, -1, -1, board);
        direct(res, x, y, -1, 1, board);
        direct(res, x, y, 1, -1, board);
        direct(res, x, y, 1, 1, board);
        return res;
    }

    public static void direct(List<int[][]> res, int x, int y, int dX,int dY, int[][] board){
        int s = board[x][y];
        int x1 = x + dX;
        int y1 = y + dY;
        while(x1 < 8 && x1 >= 0 && y1 < 8 && y1 >= 0){
            if(board[x1][y1] == 0){
                int[][] board2 = copyArray(board);
                board2[x1][y1] = s;
                board2[x][y] = 0;
                res.add(board2);
            }
            x1 += dX;
            y1 += dY;
        }
    }

    public static void directCaptures(List<int[][]> res, int x, int y, int dX,int dY, int[][] board){
        int oppositeX = -1;
        int oppositeY = -1;
        boolean mO = false;
        int s = board[x][y];
        int x1 = x + dX;
        int y1 = y + dY;
        while(x1 < 8 && x1 >= 0 && y1 < 8 && y1 >= 0 && !kent(board[x1][y1], s)){
            if(board[x1][y1] == 0 && mO){
                int[][] board2 = copyArray(board);
                board2[x1][y1] = s;
                board2[oppositeX][oppositeY] = 0;
                board2[x][y] = 0;
                res.add(board2);
            }
            if(opposite(board[x1][y1], s)){
                if(!mO){
                    mO = true;
                    oppositeX = x1;
                    oppositeY = y1;
                }
                else break;
            }
            x1 += dX;
            y1 += dY;
        }
    }

    public static boolean kent(int a, int b){
        if((a > 0 && b > 0 )||( a < 0 && b < 0))return true;
        return false;
    }

    public static boolean opposite(int a, int b){
        if((a > 0 && b < 0 )||( a < 0 && b > 0))return true;
        return false;
    }

    public static int[][] copyArray(int[][] arr){
        int[][] res = new int[8][8];
        for(int i = 0; i < arr.length; i++){
            for(int j = 0; j < 8; j++){
                res[i][j] = arr[i][j];
            }
        }
        return res;
    }

}
