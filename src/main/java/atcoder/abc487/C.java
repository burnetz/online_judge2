
package atcoder.abc487;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

public class C {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[][] matrix = new int[n][n];

        for(int i = 0; i < n; i++) {
            for(int j = 0; j < n; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }

        Deque<Tile> que = new ArrayDeque<>();
        que.add(new Tile(0, 0, matrix[0][0], 1));
        boolean[][] visited = new boolean[n][n];
        visited[0][0] = true;

        int[] dx = {0, 1, 0, -1};
        int[] dy = {-1, 0, 1, 0};
        //条件にだけ気をつければ普通のBFSで行ける。
        //偶数番目か奇数番目かはタイムスタンプ以前に座標で確定しているので
        //あるマスに偶数番目で行けなくて奇数番目に行ける可能性等は考慮しなくてよい。
        while(!que.isEmpty()) {
            Tile tmpTile = que.removeFirst();

            if(tmpTile.x() == n - 1 && tmpTile.y() == n - 1) {
                System.out.println(tmpTile.time());
                return;
            }

            for(int i = 0; i < 4; i++) {
                int tmpX = tmpTile.x() + dx[i];
                int tmpY = tmpTile.y() + dy[i];

                if(inRange(tmpX, tmpY, n, n) && !visited[tmpY][tmpX]) {
                    boolean isOk = false;
                    int positionSum = (tmpTile.x() + tmpTile.y()) % 2;
                    if(positionSum == 0 && tmpTile.hardness() > matrix[tmpY][tmpX]) {
                        isOk = true;
                    }
                    if(positionSum == 1 && tmpTile.hardness() < matrix[tmpY][tmpX]) {
                        isOk = true;
                    }
                    if(isOk) {
                        que.add(new Tile(tmpX, tmpY, matrix[tmpY][tmpX], tmpTile.time() + 1));
                        visited[tmpY][tmpX] = true;
                    }
                }
            }
        }

        System.out.println(-1);


    }

    static boolean inRange(int x, int y, int h, int w) {
        return x >= 0 && x < w && y >= 0 && y < h;
    }
}

record Tile(int x, int y, int hardness, int time) {}