package Task7;

import static Task7.Task7.charToCodes;

public class Main {
    static void main(String[] args) {
        char[] charArray = {'a', 'b', 'c', '1', '!', ' '};
        int[] result = charToCodes(charArray);
        for (int code : result) {
            System.out.print(code + " ");
        }
    }
}
