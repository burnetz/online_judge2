
package atcoder.abc476;

import java.util.Scanner;

public class B {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        String s = sc.next();
        String t = sc.next();

        for(int i = 0; i < n; i++) {
            if(s.charAt(i) != t.charAt(i) && t.charAt(i) != '*') {
                System.out.println("No");
                return;
            }
        }

        System.out.println("Yes");
    }
}