
package atcoder.abc474;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Scanner;

public class E {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();
        for(int i = 0; i < t; i++) {
            solve(sc);
        }

    }

    static void solve(Scanner sc) {
        int n = sc.nextInt();

        Pair[] pairs = new Pair[n];
        for(int i = 0; i < n; i++) {
            pairs[i] = new Pair(sc.nextInt(), sc.nextInt());
        }

        //n=1のときは定価で買うしかない。ややこしくなるのでここで処理。
        if(n == 1) {
            System.out.println(pairs[0].a());
            return;
        }

        //クーポンを使った際のお得度合いでソート。後ろの方がよりお得。
        Arrays.sort(pairs, Comparator.comparingInt(e -> e.a() - e.b()));

        //もしクーポン取得目的で何かを買うなら最安の商品しか有りえない。
        int cheapIndex = 0;
        for(int i = 0; i < n; i++) {
            if(pairs[i].a() < pairs[cheapIndex].a()) {
                cheapIndex = i;
            }
        }

        long cheapPrice = pairs[cheapIndex].a();

        //クーポンのための追加購入を行わないパターン。
        //半分を定価で、半分を値引き価格で買うことになる。
        //nが奇数の場合は定価での購入が1つ増える
        long result1 = 0;
        for(int i = 0; i < (n + 1) / 2; i++) {
            result1 += pairs[i].a();
        }
        for(int i = (n + 1) / 2; i < n; i++) {
            result1 += pairs[i].b();
        }

        //ここから先はクーポン目当ての追加購入を行うパターン。
        //まずは最安の商品を取り除いた商品リストを作る
        Pair[] pairs2 = new Pair[n - 1];
        int tail = 0;
        //ついでに追加クーポンのコストを除いた合計金額を計算しておく。
        //クーポンのコストを含めると最後のループ内の計算が本当にめんどくさくなる。
        //初期化の段階では全て値引き価格で買うことを想定する。
        long result2 = 0;
        for(int i = 0; i < n ; i++) {
            if(i == cheapIndex) {
                continue;
            }
            pairs2[tail] = pairs[i];
            result2 += pairs2[tail].b();
            tail++;
        }

        long result = Math.min(result1, result2 + cheapPrice * (n - 1));
        //1つずつ定価で買う商品を増やしていく
        for(int i = 0; i < n - 1; i++) {
            int proper = i + 1;
            int discount = n - 1 - proper;
            int needToBuy = discount - proper;
            //定価購入分のクーポンで賄えるならこの先は考えない。
            //ちょうど0の場合、最安の商品を1つも買わなくなるのでアウト。
            if(needToBuy <= 0) {
                break;
            }

            result2 += pairs2[i].a() - pairs2[i].b();
            result = Math.min(result, result2 + cheapPrice * needToBuy);
        }


        System.out.println(result);

    }
}

record Pair (int a, int b) {}