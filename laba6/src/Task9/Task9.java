package Task9;

public class Task9 {
    public static void swapPairs(char[] chars) {
        int n = chars.length;
        for (int i = 0; i < n / 2; i++) {
            char temp = chars[i];
            chars[i] = chars[n - i - 1];
            chars[n - i - 1] = temp;
        }
    }
}
