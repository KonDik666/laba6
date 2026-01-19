package Task5;

import static Task5.Task5.check;
import static Task5.Task5.sumOfSquares;

public class Main {
    static void main(String[] args) {
        int n = 5;

        long resultByMethod = sumOfSquares(n);
        long resultByFormula = check(n);

        System.out.println("Сумма квадратов (через цикл): " + resultByMethod);
        System.out.println("Сумма квадратов (по формуле): " + resultByFormula);
    }

}
