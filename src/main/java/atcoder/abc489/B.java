
package atcoder.abc489;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class B {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int m = sc.nextInt();

        Set<String> set = new HashSet<>();
        for(int i = 0; i < m; i++) {
            int a = sc.nextInt();
            int b = sc.nextInt();

            if(a > b) {
                int tmp = a;
                a = b;
                b = tmp;
            }

            set.add(a + " " + b);
        }

        System.out.println(set.size());
    }
}