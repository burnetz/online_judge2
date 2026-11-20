
package atcoder.abc484;

import java.util.Arrays;
import java.util.Scanner;

public class C {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] a = Arrays.stream(new int[n]).map(e -> sc.nextInt()).toArray();
        int[] b = Arrays.stream(new int[n]).map(e -> sc.nextInt()).toArray();

        int firstIndex = n;
        for(int i = 0; i < n; i++) {
            if(a[i] != b[i]) {
                firstIndex = i;
                break;
            }
        }

        int lastIndex = n;
        for(int i = n - 1; i >= 0; i--) {
            if(a[i] == b[i]) {
                lastIndex = i;
            }
            else {
                break;
            }
        }

        if(firstIndex == n) {
            System.out.println("Yes");
            return;
        }

        //AとBの先頭と末尾から共通している部分を除いたもの
        int[] subA = Arrays.copyOfRange(a, firstIndex, lastIndex);
        int[] subB = Arrays.copyOfRange(b, firstIndex, lastIndex);

        //subAとsubBを一致させるには全体をどちらかに1ずつシフトするしかない。
        //途中だけずらすパターンは先頭と末尾を一致させられないので考えなくて良い。
        int offset = 1;
        boolean isSame = true;
        for(int i = 0; i < subA.length; i++) {
            if(subA[i] != subB[(i + offset) % subA.length]) {
                isSame = false;
            }
        }

        if(isSame) {
            System.out.println("Yes");
            return;
        }
        offset = subA.length - 1;
        isSame = true;
        for(int i = 0; i < subA.length; i++) {
            if(subA[i] != subB[(i + offset) % subA.length]) {
                isSame = false;
            }
        }

        if(isSame) {
            System.out.println("Yes");
            return;
        }

        System.out.println("No");

    }
}