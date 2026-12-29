
package atcoder.abc488;

import java.util.Arrays;
import java.util.Scanner;

public class B {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.next();
        char[] cArray = s.toCharArray();
        Arrays.sort(cArray);

        for(int i = 0; i < cArray.length; i++) {
            if(i == 0 || cArray[i] != cArray[i - 1]) {
                System.out.print(cArray[i]);
            }
        }
    }
}