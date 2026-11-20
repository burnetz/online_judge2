
package atcoder.abc484;

import java.util.Arrays;
import java.util.Scanner;

public class D {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] a = Arrays.stream(new int[n]).map(e -> sc.nextInt()).toArray();
        int[] count = new int[n + 1];
        long result = 1;

        for(int i = 0; i < n; i++) {
            //a[i]と同じ数字の隣に挿入すると重複が発生するので出現回数を記録しておく。
            count[a[i]]++;

            //a[i]とa[i-1]が等しいときはa[i]をどこに挿入しても新しいものは生まれない。
            if(i == 0 || a[i - 1] != a[i]) {
                result += i - (count[a[i]] - 1);
            }
        }

        System.out.println(result);
    }
}