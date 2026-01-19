package Task9;

import static Task9.Task9.swapPairs;

public class Main {
    static void main(String[] args) {
        char[] charArray = {'a', 'b', 'c', 'd', 'e', 'f'};
        swapPairs(charArray);
        for (char c : charArray) {
            System.out.print(c + " ");
        }
    }
}
