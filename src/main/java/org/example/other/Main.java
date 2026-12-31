package org.example.other;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    static void main(){
        float temperature;
        boolean isFreezing;
        char temperatureLevel;
        //if(isFreezing){temperatureLevel}
    }

    static int converter(int hours, int minutes, int seconds){
        if(hours > 0){
            hours *= 60;
            hours *= 60;
        }
        if(minutes > 0) minutes *= 60;
        if(seconds > 0) IO.println(hours+minutes+seconds+" seconds");
        return hours+minutes+seconds;
    }

    static float average(float[] arr){
        float counter = 0;
        for(int i = 0; i < arr.length; i++){
            counter += arr[i];
        }
        counter /= arr.length;
        return counter;
    }

    static int[] uniqueElements(int[] arr){
        int[] res = new int[0];
        for(int i = 0; i < arr.length; i++){
            if(!isPresent(res, arr[i])){
                res = addElement(res, arr[i], 0);
            }
        }
        return res;
    }

    static boolean isPresent(int[] arr, int element){
        for(int i = 0; i < arr.length; i++){
            if(arr[i] == element) return true;
        }
        return false;
    }

    static int[] addElement(int[] arr, int element, int index) {
        //5 9 3 7 0 2, 4, 2
        //5 9 4 3 7 0 2
        int[] res = new int[arr.length +1];
        for(int i = 0;i < res.length;i++){
            if(i < index) res[i] = arr[i];
            if(i == index) res[i] = element;
            if(i > index) res[i] = arr[i-1];
        }
        return res;
    }
    static int[] deleteElementByIndex(int[] arr, int index) {
        //5 9 3 7 0 2, 2
        //5 9 7 0 2
        int[] res = new int[arr.length-1];
        for(int i = 0;i < res.length;i++){
            if(i < index) res[i] = arr[i];
            else res[i] = arr[i + 1];
        }
        return res;
    }

    static int max(int[] arr) {
        int count = arr[0];
        for(int i = 0; i < arr.length; i++){
            if(count < arr[i]) count = arr[i];
        }
        return count;
    }

    static int[] maxSort(int[] arr){
        int save = 0;
        int iMax = 0;
        int[] res = new int[arr.length];
        for(int i = 0; i < res.length; i++){
            save = max(arr);
            res[res.length - 1 - i] = save;
            iMax = findIndex(arr,save);
            arr = deleteElementByIndex(arr,iMax);
        }
        return res;
    }

    static int[] bubbleSort(int[] arr){
        int save;
        for(int i = 0; i < arr.length; i++){
            for(int j = 0; j < arr.length - 1 - i; j++){
                if(arr[j] > arr[j+1]){
                    save = arr[j+1];
                    arr[j+1] = arr[j];
                    arr[j] = save;
                }
            }
        }
        return arr;
    }

    static int findIndex(int[] arr, int element){
        for(int i = 0; i < arr.length; i++){
            if(arr[i] == element) return i;
        }
        return -1;
    }

    static int[] combineArrays(int[] a, int[] b){
        //5 9 3 7, 0 2 1
        //5 9 3 7 0 2 1
        int[] res = new int[a.length + b.length];
        for(int i = 0; i  < res.length;i++){
            if(i < a.length) res[i] =  a[i];
            else res[i] = b[i-a.length];
        }
        return res;
    }
    static int[] shiftCopyArray(int[] arr, int shift){
        //5 9 3 7 0 2, 2
        //0 0 5 9 3 7 0 2
        int[] res = new int[arr.length+shift];
        for(int i = 0;i < arr.length;i++){
            res[i+shift] = arr[i];
        }
        return res;
    }

    static int[] shiftCopyCutArray(int[] arr, int shift){
        //5 9 3 7 0 2, 2
        //0 0 5 9 3 7
        int[] res = new int[arr.length];
        for(int i = 0; i < arr.length-shift; i++){
            res[i+shift] = arr[i];
        }
        return res;
    }

    static void printArray(int[] arr){
        for(int i = 0;i < arr.length;i++){
            IO.println(arr[i]);
        }
    }



    static int[] changeArray(int[] array, int a, int b) {
        int[] res = new int[b-a];
        for (int i = a; i < b; i++){
            res[i-a] = array[i];
        }
        return res;
    }

    static int aArray(int[] array) {
        int counter;
        int m = 1;
        do {
            counter = 0;
            for (int i = 0; i < array.length; i++) {
                if(array[i] > m) counter--;
                if(array[i] < m) counter++;
            }
            if (counter < 0) m++;
            if (counter > 0) m--;
        } while(counter != 0);

        return m;

    }
    static float mult(float a, float b){
        float res = a * b;
        return res;
    }
    static int factorial(int a){
        int num = 1;
        for(int i = 1; i <= a;i++){
            num = num * i;
        }
        return num;
    }
    static int[] fib(int a, int b, int num){
        int[] arr = new int[num];
        arr[0] = a;
        arr[1] = b;
        for(int i = 2;i < num;i++){
            arr[i] = arr[i - 1] + arr[i - 2];
        }
        return arr;
    }

    static int abs(int num){
        if(num >= 0) return num;
        else return -num;
    }

    static int max(int a, int b){
        if(a > b) return a;
        else return b;
    }

    static int min(int a, int b){
        if(a < b) return a;
        else return b;
    }

    static void save() {
        int max = 0;
        int iMax = 0;
        int min = 0;
        int iMin = 0;
        int[] arr = {14, 9, -6, 0, 20, -4, 0, 8};
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
                iMax = i;
            }
            if (arr[i] < min) {
                min = arr[i];
                iMin = i;
            }
        }
        IO.println(max + "-максимальне;" + iMax +
                "-індекс максимального;" + min + "-мінімальне;"
                + iMin + "-індекс мінімального;");
    }
}

