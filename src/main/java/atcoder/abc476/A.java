
package atcoder.abc476;

import java.util.Scanner;

public class A {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String str = sc.next();

        if(str.charAt(str.length() - 1) == 'e') {
            System.out.println(str + 'r');
        }
        else {
            System.out.println(str + "er");
        }
    }
}