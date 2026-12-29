package atcoder.abc455;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class E {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        String s = sc.next();

        int[] countA = new int[n + 1];
        int[] countB = new int[n + 1];
        int[] countC = new int[n + 1];

        for(int i = 0; i < n; i++) {
            countA[i + 1] = countA[i];
            countB[i + 1] = countB[i];
            countC[i + 1] = countC[i];

            switch (s.charAt(i)) {
                case 'A' -> countA[i + 1]++;
                case 'B' -> countB[i + 1]++;
                case 'C' -> countC[i + 1]++;
            }
        }

        //mapXYは「XとYの登場回数の差」をキーとし、その出現回数をカウントする
        Map<Integer, Integer> mapAB = new HashMap<>();
        Map<Integer, Integer> mapBC = new HashMap<>();
        Map<Integer, Integer> mapCA = new HashMap<>();
        mapAB.put(0, 1);
        mapBC.put(0, 1);
        mapCA.put(0, 1);

        //「AとBの出現回数の差」と「BとCの出現回数の差」を合わせたキーのために文字列を採用。
        Map<String, Integer> mapABC = new HashMap<>();
        mapABC.put("0,0", 1);

        long resultAB = 0;
        long resultBC = 0;
        long resultCA = 0;
        long resultABC = 0;
        for(int i = 1; i <= n; i++) {
            int diffAB = countA[i] - countB[i];
            int diffBC = countB[i] - countC[i];
            int diffCA = countC[i] - countA[i];

            if(mapAB.containsKey(diffAB)) {
                resultAB += mapAB.get(diffAB);
            }
            if(mapBC.containsKey(diffBC)) {
                resultBC += mapBC.get(diffBC);
            }
            if(mapCA.containsKey(diffCA)) {
                resultCA += mapCA.get(diffCA);
            }

            String keyABC = (diffAB) + "," + (diffCA);
            if(mapABC.containsKey(keyABC)) {
                resultABC += mapABC.get(keyABC);
            }

            mapAB.merge(diffAB, 1, (e1, e2) -> e1 + 1);
            mapBC.merge(diffBC, 1, (e1, e2) -> e1 + 1);
            mapCA.merge(diffCA, 1, (e1, e2) -> e1 + 1);

            mapABC.merge(keyABC, 1, (e1, e2) -> e1 + 1);
        }

        long result = (long)n*(n + 1) / 2 - resultAB - resultBC - resultCA + resultABC * 2;

        System.out.println(result);
    }
}