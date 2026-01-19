package Task3;

import java.util.Arrays;
import java.util.stream.IntStream;

public class Task3 {

    static void calculate(int...numbers){
        int max = Arrays.stream(numbers).max().getAsInt();
        int min = Arrays.stream(numbers).min().getAsInt();
        double avg = (double) Arrays.stream(numbers).sum() / numbers.length;

        System.out.println("Максимальное число " + max);
        System.out.println("Минимальное число " + min);
        System.out.println("Среднее число " + avg);

    }

}
