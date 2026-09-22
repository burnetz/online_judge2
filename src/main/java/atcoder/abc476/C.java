
package atcoder.abc476;

import java.util.*;

public class C {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] a = Arrays.stream(new int[n]).map(e -> sc.nextInt()).toArray();
        int[] buffer = new int[4];
        buffer[3] = a[0];
        buffer[2] = a[1];
        buffer[1] = -1;

        for(int i = 0; i < n - 2; i++) {
            buffer[0] = a[i + 2];

            Arrays.sort(buffer);

            System.out.println(buffer[1]);
        }
    }
}