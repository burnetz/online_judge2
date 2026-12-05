package atcoder.arc211;

import java.util.Arrays;
import java.util.Scanner;
import java.util.Vector;

public class B {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int x = sc.nextInt();
        int y = sc.nextInt();
        int z = sc.nextInt();

        Vector<Integer>[] vectors = new Vector[3];
        for(int i = 0; i < 3; i++) {
            vectors[i] = new Vector<>();
        }

        //下記のように構成すれば最大値は高々1で済む。
        //特に、x=yのときは0だけでOK
        for(int i = 0; i < y - x; i++) {
            vectors[0].add(1);
            vectors[2].add(1);
        }
        for(int i = 0; i < x; i++) {
            vectors[0].add(0);
            vectors[1].add(0);
            vectors[2].add(0);
        }
        for(int i = 0; i < z - x; i++) {
            vectors[1].add(0);
            vectors[2].add(0);
        }

        for(int i = 0; i < 3; i++) {
            System.out.print(vectors[i].size() + " ");

            for(int j = 0; j < vectors[i].size(); j++) {
                System.out.print(vectors[i].get(j) + " ");
            }
            System.out.println();
        }

    }
}
