
package atcoder.abc488;

import java.util.Scanner;

public class C {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        String s = sc.next();

        int oneCount = 0;
        int[] dp = new int[n + 1];
        for(int i = 0; i < n; i++) {
            dp[i + 1] = dp[i];

            if(s.charAt(i) == '1') {
                oneCount++;
                dp[i + 1]++;
            }
        }

        int result = n;
        for(int i = 0; i + oneCount <= n; i++) {
            int oneCountInside = dp[i + oneCount] - dp[i];

            result = Math.min(result, oneCount - oneCountInside);
        }

        System.out.println(result);
    }
}