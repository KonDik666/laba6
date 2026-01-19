package Task10;

public class Task10 {
    public static int[] findMinMax(int... numbers) {
        int min = numbers[0];
        int max = numbers[0];
        for (int num : numbers) {
            if (num < min) min = num;
            if (num > max) max = num;
        }
        return new int[] {min, max};
    }
}
