package Task6;

public class Task6 {
    public static int[] massNumbers(int[] numbers, int number){

        int[] newNumbers = new int[number];

        if(number>numbers.length){
            newNumbers = numbers;
        }
        else{
            for(int i=0; i<number; i++){
                newNumbers[i] = numbers[i];
            }
        }

        return newNumbers;
    }


}
