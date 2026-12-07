
package atcoder.abc487;

import java.util.Scanner;

public class A {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();

        if(a * 254 > b * 100) {
            System.out.println("A");
        }
        else {
            System.out.println("B");
        }
    }
}