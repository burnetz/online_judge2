
package atcoder.abc489;

import java.util.Arrays;
import java.util.Scanner;

public class C {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int q = sc.nextInt();

        //いずれの会議室も必ず1回だけ会議が行われる。
        //開始時間と終了時間を紐づける必要も無く完全に独立して扱える。
        double[] start = new double[n];
        double[] end = new double[n];

        for(int i = 0; i < n; i++) {
            start[i] = sc.nextInt();
            end[i] = sc.nextInt();
        }

        Arrays.sort(start);
        Arrays.sort(end);

        for(int i = 0; i < q; i++) {
            int s = sc.nextInt();
            int e = sc.nextInt();

            //問い合わせ期間前に既に終了する会議の数
            int index1 = Arrays.binarySearch(end, s + 0.5);
            index1++;
            index1 *= -1;

            //問い合わせ期間後に開始する会議の数
            int index2 = Arrays.binarySearch(start, e - 0.5);
            index2++;
            index2 *= -1;

            System.out.println(n - index2 + index1);

        }

    }
}