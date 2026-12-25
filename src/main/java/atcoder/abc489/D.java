
package atcoder.abc489;

import java.util.Arrays;
import java.util.Scanner;
import java.util.Vector;

public class D {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] a = Arrays.stream(new int[n]).map(e -> sc.nextInt() - 1).toArray();

        edges = new Vector[n];
        for(int i = 0; i < n; i++) {
            edges[i] = new Vector<>();
        }

        for(int i = 0; i < n; i++) {
            edges[a[i]].add(i);
        }

        get = new boolean[n];
        visited = new boolean[n];
        checked = new boolean[n];

        for(int i = 0; i < n; i++) {
            if(!checked[i]) {
                Arrays.fill(visited, false);
                dfs(i);
            }
        }

        int count = 0;
        for(int i = 0; i < n; i++) {
            if(get[i]) {
                count++;
            }
        }

        System.out.println(count);
    }

    static Vector<Integer>[] edges;
    static boolean[] get;
    //こちらはmain内で毎回リセットする
    static boolean[] visited;
    //こちらはリセットしない
    static boolean[] checked;
    static int cycleStart;

    //自分に向かう辺が常に1本しかないので、どの頂点にとっても最初に見つけたサイクルが最大のサイクルとなる。
    static boolean dfs(int current) {
        visited[current] = true;
        checked[current] = true;

        boolean cycleDetected = false;

        for(int i = 0; i < edges[current].size(); i++) {
            int next = edges[current].get(i);

            if(visited[next]) {
                cycleDetected = true;
                cycleStart = next;
                break;
            }
            else if(!checked[next]){
                cycleDetected = dfs(next);

                if(cycleDetected) {
                    break;
                }
            }
        }

        if(cycleDetected) {
            get[current] = true;
            if(current == cycleStart) {
                return false;
            }
            else {
                return true;
            }
        }

        return false;
    }
}
