
package atcoder.abc484;

import java.util.Arrays;
import java.util.Scanner;

public class B {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int k = sc.nextInt();
        int[] a = Arrays.stream(new int[k]).map(e -> sc.nextInt()).toArray();
        int min = Arrays.stream(a).min().getAsInt();
        boolean has9 = Arrays.stream(a).anyMatch(e -> e == 9);

        if(!has9) {
            System.out.println(-1);
        }
        else {
            System.out.println(min);
        }
    }
}