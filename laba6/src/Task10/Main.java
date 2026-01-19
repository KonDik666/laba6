package Task10;

import static Task10.Task10.findMinMax;

public class Main {
    public static void main(String[] args) {
        int[] result = findMinMax(1, 5, 3, 9, -2, 7);
        System.out.println("Min: " + result[0] + ", Max: " + result[1]);
    }
}
