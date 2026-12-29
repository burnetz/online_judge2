
package atcoder.abc486;

import java.util.Scanner;

public class C {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int k = sc.nextInt();
        String s = sc.next();

        boolean[] on = new boolean[n];

        int result = 0;
        for(int i = 0; i < n; i++) {
            int count = 0;
            for(int j = i; j < n; j += k) {
                if(s.charAt(j) == '.') {
                    break;
                }
                else if (on[j]) {
                    break;
                }
                else {
                    on[j] = true;
                    count++;
                }
            }

            if(count > 0) {
                result++;
            }
        }

        System.out.println(result);
    }
}