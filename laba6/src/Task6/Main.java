package Task6;

public class Main {
    static void main(String[] args) {
        Task6 tsk = new Task6();

        int[] mass = new int[5];
        mass = new int[]{1, 3, 5, 7, 9};

        int num = 2;

        int [] result = tsk.massNumbers(mass, num);


        for (int i = 0; i < result.length; i++) {
            System.out.println(result[i] + " ");
        }



    }
}
