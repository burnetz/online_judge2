
package atcoder.abc490;

import java.util.Arrays;
import java.util.Scanner;

public class B {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] a = Arrays.stream(new int[n]).map(e -> sc.nextInt()).toArray();
        int[] b = Arrays.stream(new int[n]).map(e -> sc.nextInt()).toArray();

        int result = 0;
        for(int i = 0; i < n; i++) {
            int tmpResult = 0;
            for(int j = 0; j < n; j++) {
                if(a[(i + j) % n] == b[j]) {
                    tmpResult++;
                }
            }

            result = Math.max(tmpResult, result);
        }

        System.out.println(result);
    }
}