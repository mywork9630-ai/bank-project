package org.example.other;

public class Dashulia {
    static void main() {
        int[] peta = new int[]{2, 3, 12, 15, 20};
        IO.println(isSorted(peta));
    }

    static boolean isSorted(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++){
            if (arr[i] > arr[i +1]) {
                return false;
            }
        }
        return true;
    }

    static void printArray(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            IO.println(arr[i]);
        }
    }











    static void main2() {
        int[] vasa = new int[8];
        int[] sasa = new int[]{7, 8, 5, 13, 4, 9, 1, 3};
        int[] gasa = new int[]{3, 11, 8, 0, 4, 1, 5, 7};
        for(int i = 0; i < sasa.length; i++) {
            if(sasa[i] % 2 != 0) {
                sasa[i] = 0;
            }
            else {
                sasa[i] = gasa[i];
            }
        }
        for(int i = 0; i < sasa.length; i++) {
            IO.println(sasa[i]);
        }

    }
}
