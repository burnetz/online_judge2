
package atcoder.abc486;

import java.util.Scanner;

public class A {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        String s = sc.next();

        for(int i = 0; i < n; i++) {
            switch (s.charAt(i)) {
                case 'A' -> System.out.print("Alpha ");
                case 'B' -> System.out.print("Bravo ");
                case 'C' -> System.out.print("Charlie ");
            }
        }
    }
}