package Task4;

public class Task4 {
    public static int doubleFactorial(int n){
        int result = 1;

        for (int i = n; i > 0; i -= 2) {
            result *= i;
        }

        return result;
    }

}
