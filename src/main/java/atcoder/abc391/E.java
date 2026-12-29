package atcoder.abc391;

import java.util.PriorityQueue;
import java.util.Scanner;

public class E {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        String str = sc.next();
        int[] a = new int[(int)Math.pow(3, n)];
        for(int i = 0; i < str.length(); i++) {
            a[i] = str.charAt(i) - '0';
        }

        int winner = decideWinner(0, a.length, a);

        int cost = calcCost(0, a.length, winner == 0 ? 1 : 0, a);

        System.out.println(cost);
    }

    //配列内を参照する回数は高々3^N回なのでDFSで十分間に合う。
    static int decideWinner (int start, int end, int[] a) {
        if(end - start == 1) {
            return a[start];
        }

        int sectionLen = (end - start) / 3;
        int zeroCount = 0;
        int oneCount = 0;
        for(int i = 0; i < 3; i++) {
            int tmp = decideWinner(start + sectionLen * i, start + sectionLen * (i + 1), a);

            if(tmp == 0) {
                zeroCount++;
            }
            else {
                oneCount++;
            }
        }

        return zeroCount > oneCount ? 0 : 1;

    }

    static int calcCost (int start, int end, int winner, int[] a) {
        if(end - start == 1) {
            if(a[start] == winner) {
                return 0;
            }
            else {
                return 1;
            }
        }

        int sectionLen = (end - start) / 3;
        //winnerを勝たせるためのコストが最も安い2グループを選ぶ。
        //コスト0（元々winnerが勝つ）も含む。
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for(int i = 0; i < 3; i++) {
            pq.add(calcCost(start + sectionLen * i, start + sectionLen * (i + 1), winner, a));
        }

        return pq.remove() + pq.remove();

    }


}