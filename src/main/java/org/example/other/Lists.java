package org.example.other;

import java.util.ArrayList;
import java.util.List;

public class Lists {
    static void main() {
        int count = 0;
        int x = 100;
        List<Integer> first = new ArrayList<>(List.of(0, 1, 2, 4, 7, 9, 11, 18, 22, 56, 100));
        IO.println(binarySearch(first, x));
    }

    public static boolean binarySearch(List<Integer> glist, int x){
        int count = 0;
        int min = 0;
        int max = glist.size();
        while (min < max-1){
            count = (min + max)/2;
            if(glist.get(count) == x) return true;
            if(glist.get(count) > x){
                max = count;
            }
            else min = count;
        }
        return false;
    }

    public static boolean contains(String s, char c){
        for(int i = 0; i < s.length(); i++)
            if(s.charAt(i) == c) return true;
        return false;
    }
}
