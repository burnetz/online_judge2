
package atcoder.abc486;

import java.util.Arrays;
import java.util.Scanner;

public class D {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        //dp[i][j] : i番目のモンスターを倒すかスルーしてレベルjであるときの合計消費体力
        long[][] dp = new long[n + 1][6001];
        long INF = 1_000_000_000_000_000L;
        for(int i = 0; i <= n; i++) {
            Arrays.fill(dp[i], INF);
        }

        dp[0][1] = 0;

        for(int i = 1; i < n; i++) {
            int l = sc.nextInt();
            int p = sc.nextInt();

            for(int j = 0; j < dp[i].length; j++) {
                dp[i][j] = dp[i - 1][j];

                if(j > l) {
                    dp[i][j] = Math.min(dp[i][j], dp[i - 1][j - 1] + p);
                }
            }
        }

        long result = INF;
        int lastLevel = sc.nextInt();
        int lastPower = sc.nextInt();

        //ラストバトルはスルーするパターンを考えたくないので特別扱い
        for(int i = lastLevel ; i < dp[n].length; i++) {
            result = Math.min(result, dp[n - 1][i] + lastPower);
        }

        System.out.println(result == INF ? -1 : result);
    }
}