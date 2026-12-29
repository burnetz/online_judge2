
package atcoder.abc485;

import java.util.Arrays;
import java.util.Scanner;

public class B {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int m = sc.nextInt();

        int availableR[] = new int[n];
        int availableC[] = new int[m];

        for(int i = 0; i < n; i++) {
            String tmp = sc.next();

            for(int j = 0; j < m; j++) {
                char c = tmp.charAt(j);

                if(c == 'o') {
                    availableR[i]++;
                    availableC[j]++;
                }
            }
        }

        for(int i = 0; i < n; i++) {
            if(availableR[i] == 0) {
                System.out.println("Faucet " + (i + 1));
            }
        }

        for(int i = 0; i < m; i++) {
            if(availableC[i] == 0) {
                System.out.println("Drain " + (i + 1));
            }
        }
    }
}