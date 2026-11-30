
package atcoder.abc486;

import java.util.Iterator;
import java.util.Scanner;
import java.util.SortedSet;
import java.util.TreeSet;

public class B {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int m = sc.nextInt();

        SortedSet<Integer> set = new TreeSet<>();

        for(int i = 0; i < n; i++) {
            set.add(sc.nextInt());
        }

        for(int i = 0; i < m; i++) {
            int x = sc.nextInt();
            int y = sc.nextInt();

            set.remove(x);
            set.add(y);
        }

        Iterator<Integer> it = set.iterator();
        while(it.hasNext()) {
            int next = it.next();

            System.out.print(next + " ");
        }
    }
}