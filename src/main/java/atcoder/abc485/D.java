
package atcoder.abc485;

import java.util.Scanner;

public class D {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] countA = new int[n + 1];
        int[] countB = new int[n + 1];
        int[] countC = new int[n + 1];

        String str = sc.next();

        //ABCの登場回数の累積和を求める。
        for(int i = 0; i < n; i++) {
            countA[i + 1] = countA[i];
            countB[i + 1] = countB[i];
            countC[i + 1] = countC[i];

            switch (str.charAt(i)) {
                case 'A' -> countA[i + 1]++;
                case 'B' -> countB[i + 1]++;
                case 'C' -> countC[i + 1]++;
            }
        }

        long result = 0;

        //区間2の始点は1つずつループで変える。
        for(int i = 0; i < n; i++) {
            if(countA[i] == 0 || countB[i] == 0 || countC[i] == 0) {
                continue;
            }

            int l = i;
            int r = n;

            //区間2がABCを1つずつ含むようなギリギリのインデックスを下げる
            while(r - l > 1) {
                int mid = (l + r) / 2;

                int a2 = countA[mid] - countA[i];
                int b2 = countB[mid] - countB[i];
                int c2 = countC[mid] - countC[i];

                if(a2 >= 1 && b2 >= 1 && c2 >= 1) {
                    r = mid;
                }
                else {
                    l = mid;
                }
            }

            int bottom = r;

            l = 0;
            r = n;
            //区間3がギリギリABCを持つようなインデックスを探す。
            //なお、本当はforループの中でやらなくても一度だけやれば良い。
            while(r - l > 1) {
                int mid = (l + r) / 2;

                int a3 = countA[n] - countA[mid];
                int b3 = countB[n] - countB[mid];
                int c3 = countC[n] - countC[mid];

                if(a3 >= 1 && b3 >= 1 && c3 >= 1) {
                    l = mid;
                }
                else {
                    r = mid;
                }
            }

            int top = l;

            if(top >= bottom) {
                result += top - bottom + 1;
            }
        }

        System.out.println(result);
    }
}