
package atcoder.abc479;

import java.util.ArrayList;
import java.util.Scanner;
import java.util.Vector;

public class E {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        Node[] nodes = new Node[n];
        for(int i = 0; i < n; i++) {
            nodes[i] = new Node();
        }
        visited = new boolean[n];

        ArrayList<Edge>[] edges = new ArrayList[n];
        for(int i = 0; i < n; i++) {
            edges[i] = new ArrayList<>();
        }

        for(int i = 0; i < n - 1; i++) {
            int a = sc.nextInt() - 1;
            int b = sc.nextInt() - 1;

            edges[a].add(new Edge(i + 1, b));
            edges[b].add(new Edge(i + 1, a));
        }

        //ノード0を根と決め打ちして木を構成する。
        structTree(0, nodes, edges, n);

        //各ノードにストックされたポイントを子ノードに配分する
        distribute(nodes[0]);

        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < n ; i++) {
            sb.append(nodes[i].point).append(" ");
        }
        System.out.println(sb);
    }

    static boolean[] visited;

    static void structTree(int currentIndex, Node[] nodes, ArrayList<Edge>[] edges, int n) {
        visited[currentIndex] = true;

        for(int i = 0; i < edges[currentIndex].size(); i++) {
            Edge tmpEdge = edges[currentIndex].get(i);
            if(!visited[tmpEdge.to]) {
                nodes[currentIndex].children.add(nodes[tmpEdge.to]);
                structTree(tmpEdge.to, nodes, edges, n);
                nodes[currentIndex].subTreeSize += nodes[tmpEdge.to].subTreeSize;

                //子ノード以下のグループとそれ以外で要素数を比較する。
                //子ノード以下の方が要素数が多いなら該当のノード全てに辺のIDを加算する必要がある。
                //但しここでは子ノードのストックのみを加算し、孫以降への分配は別のところで行う。
                if(nodes[tmpEdge.to].subTreeSize > n / 2) {
                    nodes[tmpEdge.to].stock += tmpEdge.id;
                }
                //こちらは自分が属するグループの方が要素数が多い場合。
                //根ノードのストックに加算した上で、子ノードのストックには符号を反転させたものを加算することで
                //特定のサブツリーにだけ分配しないという操作を実現できる。
                else {
                    nodes[0].stock += tmpEdge.id;
                    nodes[tmpEdge.to].stock -= tmpEdge.id;
                }
            }
        }
    }

    static void distribute(Node current) {;
        current.point = current.stock;

        for(int i = 0; i < current.children.size(); i++) {
            Node next = current.children.get(i);
            next.stock += current.stock;
            distribute(next);
        }
    }
}



class Edge {
    int id;
    int to;

    Edge(int id, int to) {
        this.id = id;
        this.to = to;
    }
}

class Node {
    Vector<Node> children = new Vector<>();
    int subTreeSize = 1;
    long point;
    long stock;
}