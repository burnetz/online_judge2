
package atcoder.abc488;

import java.util.*;

public class D {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] p = Arrays.stream(new int[n]).map(e -> sc.nextInt() - 1).toArray();
        finished = new boolean[n];

        ArrayList<Integer>[] reverseEdges = new ArrayList[n];
        for(int i = 0; i < n; i++) {
            reverseEdges[i] = new ArrayList<>();
        }

        for(int i = 0; i < n; i++) {
            reverseEdges[p[i]].add(i);
        }

        int[] dist = new int[n];

        long result = 0;
        int count[] = new int[n];
        //FunctionalGraphなのでどの頂点からもやがて必ずサイクルに至る。
        //ただし同じサイクルだとしても入るタイミングによって出会えるかどうかが変わる。
        //それを判断するためにサイクル内のある頂点からの距離とサイクル自体の大きさが必要になる。
        for(int i = 0; i < n; i++) {
            if(finished[i]) {
                continue;
            }

            //FunctionalGraphではあるが、全てのサイクルを検出する必要があるため
            //「とりあえずn回辺を辿る」という方法では間に合わない。
            //既に見た頂点であれば直ちに探索を切り上げる。
            Set<Integer> set = new HashSet<>();
            int v = i;
            for(int j = 0; j < n; j++) {
                set.add(v);

                v = p[v];

                if(set.contains(v)) {
                    break;
                }
            }

            int start = v;

            //基準となる点から逆向きにBFSを行い
            //各頂点の距離の計算とサイクルの大きさの計算をセットで行う。
            //サイクル長がLだとして、BFSなので距離L'>Lの頂点到達よりも先にサイクル長が確定する。
            //そのためmod計算には支障無し。
            Queue<Integer> que = new ArrayDeque<>();
            que.add(v);
            finished[v] = true;
            int cycleLen = Integer.MAX_VALUE;
            while(!que.isEmpty()) {
                Integer tmpV = que.remove();
                count[dist[tmpV] % cycleLen]++;

                Iterator<Integer> it = reverseEdges[tmpV].iterator();
                while(it.hasNext()) {
                    int next = it.next();

                    //サイクル長確定
                    if(next == start) {
                        cycleLen = dist[tmpV] + 1;

                    }
                    else if(!finished[next]) {
                        que.add(next);
                        dist[next] = dist[tmpV] + 1;
                        finished[next] = true;
                    }
                }
            }

            for(int j = 0; j < cycleLen; j++) {
                result += (long)count[j] * (count[j] - 1) / 2;
                count[j] = 0;
            }

        }

        System.out.println(result);

    }

    static boolean[] finished;


}
