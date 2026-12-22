
package atcoder.abc488;

import java.util.Scanner;

public class A {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.next();
        String t = sc.next();
        String u = sc.next();

        if(s.contains(u.substring(0, 1)) && t.contains(u.substring(1, 2))) {
            System.out.println("Yes");
        }
        else {
            System.out.println("No");
        }
    }
}