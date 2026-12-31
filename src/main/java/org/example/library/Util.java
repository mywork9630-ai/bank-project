package org.example.library;

import java.util.Scanner;

public class Util {
    static Scanner scanner = new Scanner(System.in);

    public static int scanInt(String request){
        IO.println(request);
        return scanner.nextInt();
    }

    public static String scanStr(String request){
        IO.println(request);
        return scanner.next();
    }

}
