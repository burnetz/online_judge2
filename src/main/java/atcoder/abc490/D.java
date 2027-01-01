
package atcoder.abc490;

import java.util.ArrayDeque;
import java.util.Queue;
import java.util.Scanner;
import java.util.Vector;

public class D {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int m = sc.nextInt();
        int y = sc.nextInt();

        int[] prices = new int[8];
        for(int i = 0; i < 8; i++) {
            prices[i] = sc.nextInt();
        }

        Vector<Edge>[] edges = new Vector[n];

        for(int i = 0; i < n; i++) {
            edges[i] = new Vector();
        }

        for(int i = 0; i < m; i++) {
            int a = sc.nextInt() - 1;
            int b = sc.nextInt() - 1;
            int c = sc.nextInt() - 1;

            edges[a].add(new Edge(b, c));
            edges[b].add(new Edge(a, c));
        }

        int INF = 1_000_000_000;
        int result = INF;

        //シールの買い方は予算を無視しても256通り、頂点も辺も高々5000なので毎回BFSをやっても間に合う。
        for(int i = 0; i <= 255; i++) {
            boolean[] colorAvailable = new boolean[8];
            int mask = 1;
            int tmpSum = 0;
            for(int j = 0; j < 8; j++) {
                if((mask & i) != 0) {
                    colorAvailable[j] = true;
                    tmpSum += prices[j];
                }

                mask *= 2;
            }

            if(tmpSum > y) {
                continue;
            }

            int tmpResult = INF;
            Queue<State> que = new ArrayDeque<>();
            boolean[] visited = new boolean[n];
            visited[0] = true;
            que.add(new State(0, 0));
            while(!que.isEmpty()) {
                State tmp = que.remove();
                if(tmp.pos() == n - 1) {
                    tmpResult = tmp.cost();
                    break;
                }

                for(int j = 0; j < edges[tmp.pos()].size(); j++) {
                    Edge tmpEdge = edges[tmp.pos()].get(j);

                    if(!visited[tmpEdge.to()] && colorAvailable[tmpEdge.color()]) {
                        que.add(new State(tmpEdge.to(), tmp.cost() + 1));
                        visited[tmpEdge.to()] = true;
                    }

                }
            }

            result = Math.min(result, tmpResult);

        }

        if(result == INF) {
            System.out.println(-1);
        }
        else {
            System.out.println(result);
        }

    }

}

record Edge (int to, int color) {}
record State (int pos, int cost) {}