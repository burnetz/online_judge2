
package atcoder.abc487;

import java.util.Scanner;

public class B {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double a = sc.nextInt();
        int b = sc.nextInt();

        if(b >= a * 2) {
            System.out.println(-1);
        }
        else {
            int count = 0;
            double sum = 0;
            while(true) {
                sum += a;
                count++;

                if(sum >= b) {
                    System.out.println(count);
                    return;
                }

                a /= 2;
            }
        }
    }
}