
package atcoder.abc490;

import java.util.Arrays;
import java.util.Scanner;

public class C {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int w = sc.nextInt();
        char[][] matrix = new char[2][];
        for(int i = 0; i < 2; i++) {
            matrix[i] = sc.next().toCharArray();
        }

        int dp[][] = new int[w + 1][3];
        for(int i = 0; i <= w; i++) {
            Arrays.fill(dp[i], -1_000_000_000);
        }
        dp[0][0] = 0;

        //列ごとに見れば置き方は3パターンしかないので分岐で網羅できる。
        for(int i = 0; i < w; i++) {
            dp[i + 1][0] = Math.max(dp[i][0], Math.max(dp[i][1], dp[i][2]));

            if(matrix[0][i] == '.') {
                dp[i + 1][1] = Math.max(dp[i][0], dp[i][2]) + 1;
            }
            if(matrix[1][i] == '.') {
                dp[i + 1][2] = Math.max(dp[i][0], dp[i][1]) + 1;
            }
        }

        System.out.println(Math.max(dp[w][0], Math.max(dp[w][1], dp[w][2])));
    }
}