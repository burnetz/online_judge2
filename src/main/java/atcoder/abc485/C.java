
package atcoder.abc485;

import java.util.Arrays;
import java.util.Scanner;

public class C {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] colors = Arrays.stream(new int[n]).map(e -> sc.nextInt()).toArray();

        int INF = 1_000_000_000;
        int[] distL = new int[n];
        distL[0] = INF;
        for(int i = 1; i < n; i++) {
            if(colors[i - 1] == colors[i]) {
                distL[i] = distL[i - 1] + 1;
            }
            else {
                distL[i] = 1;
            }
        }

        int[] distR = new int[n];
        distR[n - 1] = INF;
        for(int i = n - 2; i >= 0; i--) {
            if(colors[i + 1] == colors[i]) {
                distR[i] = distR[i + 1] + 1;
            }
            else {
                distR[i] = 1;
            }
        }

        for(int i = 0; i < n; i++) {
            System.out.print(Math.min(distL[i], distR[i]) + " ");
        }
        System.out.println();
    }
}