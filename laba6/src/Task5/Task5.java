package Task5;

public class Task5 {
    public static long sumOfSquares(int n) {

        long sum = 0;
        for (int i = 1; i <= n; i++) {
            sum += (long) i * i;
        }
        return sum;
    }

    public static long check(int n) {
        return (long) n * (n + 1) * (2L * n + 1) / 6;
    }

}
