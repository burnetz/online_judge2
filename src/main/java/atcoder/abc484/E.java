
package atcoder.abc484;

import java.util.*;

public class E {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        long l = sc.nextLong();
        long r = sc.nextLong();

        long[] a = Arrays.stream(new long[n]).map(e -> sc.nextLong()).toArray();

        //累積和
        long[] sum = new long[n + 1];

        for(int i = 0; i < n; i++) {
            sum[i + 1] = sum[i] + a[i];
        }

        PriorityQueue<Long> que = new PriorityQueue<>();
        for(int i = 0; i < sum.length; i++) {
            que.add(sum[i]);
        }

        //累積和として登場した数字を小さい順に格納する。
        //上限・下限は広いがパターン自体は高々nしかない。
        Vector<Long> vec = new Vector<>();
        while (!que.isEmpty()) {
            long tmp = que.remove();
            if(vec.isEmpty() || vec.get(vec.size() - 1) != tmp) {
                vec.add(tmp);
            }
        }

        //ある合計値からVector内でのインデックスを逆引きするためのマップ
        //無くても毎回バイナリサーチすれば多分行ける。
        Map<Long, Integer> map = new HashMap<>();
        for(int i = 0; i < vec.size(); i++) {
            map.put(vec.get(i), i);
        }

        //「ある数以下のsum[i]が何回出てきたか」などを何度も問い合わせるためセグメント木を使って高速化する。
        //取りうる値の幅が広いため上記の方法で圧縮する必要があった。
        rsqraqSegmentTree = new RSQRAQSegmentTree(vec.size(), 0);
        int zeroKey = map.get(0L);
        rsqraqSegmentTree.add(zeroKey, zeroKey + 1, 1);

        //(-∞, L), (R, ∞)のパターン数を求めて後で除く方が簡単。
        long lowerResult = 0;
        long higherResult = 0;
        for(int i = 1; i <= n; i++) {
            int higherIndex = Collections.binarySearch(vec, sum[i] - l + 1);
            if(higherIndex < 0) {
                higherIndex++;
                higherIndex *= -1;
            }

            lowerResult += rsqraqSegmentTree.sum(higherIndex, vec.size());
            int lowerIndex = Collections.binarySearch(vec, sum[i] - r - 1);
            if(lowerIndex < 0) {
                lowerIndex++;
                lowerIndex *= -1;
                lowerIndex--;
            }
            higherResult += rsqraqSegmentTree.sum(0, lowerIndex + 1);

            int sumIndex = map.get(sum[i]);

            //セグメント木の内容は随時更新する必要がある。
            rsqraqSegmentTree.add(sumIndex, sumIndex + 1, 1);
        }

        long result = (long)n * (n + 1) / 2 - lowerResult - higherResult;
        System.out.println(result);

    }

    static RSQRAQSegmentTree rsqraqSegmentTree;
}

class RSQRAQSegmentTree {
    private long segment[];
    private long lazy[];
    private boolean lazyFlag[];
    private static final int ROOT_NODE = 1;
    private int ub;
    private long initial;

    RSQRAQSegmentTree(int n) {
        this(n, 2147483647);
    }
    RSQRAQSegmentTree(int n, int initial) {
        ub = upperBound(n + 1);
        segment = new long[ub * 2];
        lazy = new long[ub * 2];
        this.initial = initial;
        Arrays.fill(segment, initial);
        Arrays.fill(lazy, 0);
        lazyFlag = new boolean[ub * 2];
    }
    private int upperBound(int n) {
        int ub = 1;

        while(ub < n) {
            ub *= 2;
        }
        return ub;
    }

    boolean is_overlap(int start1, int end1, int start2, int end2) {
        return end1 > start2 && end2 > start1;
    }

    boolean is_contain(int start1, int end1, int start2, int end2) {
        return start2 <= start1 && end1 <= end2;
    }

    void add(int start, int end, int val) {
        add(start, end, val, ROOT_NODE, 0, ub);
    }

    private void lazyEvaluate(int node, int l, int r) {
        if(lazyFlag[node]) {
            segment[node] += lazy[node];
            if(r - l > 1) {
                lazy[node*2] += lazy[node] / 2;
                lazy[node*2+1] += lazy[node] / 2;
                lazyFlag[node*2] = lazyFlag[node*2+1] = true;
            }
            lazy[node] = 0;
            lazyFlag[node] = false;
        }
    }

    private void add(int start, int end, int val, int node, int targetStart, int targetEnd) {
        lazyEvaluate(node, targetStart, targetEnd);
        if(is_contain(targetStart, targetEnd, start, end)) {
            // do something
            lazy[node] += val * (targetEnd - targetStart);
            lazyFlag[node] = true;
            lazyEvaluate(node, targetStart, targetEnd);
        } else if (is_overlap(start, end, targetStart, targetEnd)) {
            int lStart = targetStart;
            int lEnd = (targetStart + targetEnd)/2;
            int rStart = (targetStart + targetEnd)/2;
            int rEnd = targetEnd;
            add(start, end, val, node*2, lStart, lEnd);
            add(start, end, val, node*2+1, rStart, rEnd);
            segment[node] = segment[node*2] + segment[node*2 + 1];
        }
        // if not overlap, do nothing
        return;
    }

    long sum(int start, int end) {
        return sum(start, end, ROOT_NODE, 0, ub);
    }

    private long sum(int start, int end, int node, int targetStart, int targetEnd) {
        lazyEvaluate(node, targetStart, targetEnd);
        if(is_contain(targetStart, targetEnd, start, end)) {
            return segment[node];
        } else if (is_overlap(start, end, targetStart, targetEnd)) {
            int lStart = targetStart;
            int lEnd = (targetStart + targetEnd)/2;
            int rStart = (targetStart + targetEnd)/2;
            int rEnd = targetEnd;
            long result;
            long resultL = sum(start, end, node * 2, lStart, lEnd);
            long resultR = sum(start, end, node * 2 + 1, rStart, rEnd);

            result = resultL + resultR;
            return result;
        }
        // if not overlap, do nothing
        return 0;
    }

    void printSegment() {
        System.out.println("SEGMENT : ");
        for(int i = 1; i < segment.length; i++) {
            System.out.println("id : " + i + " value " + segment[i]);
        }
    }

    void printLazy() {
        System.out.println("LAZY : ");
        for(int i = 1; i < lazy.length; i++) {
            System.out.println("id : " + i + " value " + lazy[i]);
        }
    }
}