

package atcoder.abc483;

import java.util.Arrays;
import java.util.Scanner;

public class D {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] a = Arrays.stream(new int[n]).map(e -> sc.nextInt()).toArray();
        //一切反転させずに移動した場合の各時点での座標
        long[] sum = new long[n + 1];
        for(int i = 0; i < n; i++) {
            sum[i + 1] = sum[i] + a[i];
        }

        long INF = 1_000_000_000_000L;
        //任意の区間での最小値と最大値は常にO(log(N))で得られるようにする。
        RMaxQRUQSegmentTree maxQRUQSegmentTree = new RMaxQRUQSegmentTree(n + 1, 0);
        RMinQRUQSegmentTree minQRUQSegmentTree = new RMinQRUQSegmentTree(n + 1, INF);
        for(int i = 0; i <= n; i++) {
            maxQRUQSegmentTree.update(i, i + 1, sum[i]);
            minQRUQSegmentTree.update(i, i + 1, sum[i]);
        }

        //一切反転させなかった場合の解
        long result = maxQRUQSegmentTree.findMax(0, n + 1) - minQRUQSegmentTree.findMin(0, n + 1) + 1;

        //a[i]を反転させた場合、それ以降の区間が-a[i]*2だけ影響を受ける。
        //iより前の区間は影響を受けない。
        //前半と後半の2つの区間を結合させたものが各iにおける答え。
        for(int i = 0; i < n; i++) {
            int diff = -a[i] * 2;

            long leftMax = maxQRUQSegmentTree.findMax(0, i + 1);
            long leftMin = minQRUQSegmentTree.findMin(0, i + 1);
            long rightMax = maxQRUQSegmentTree.findMax(i + 1, n + 1) + diff;
            long rightMin = minQRUQSegmentTree.findMin(i + 1, n + 1) + diff;

            long totalMax = Math.max(leftMax, rightMax);
            long totalMin = Math.min(leftMin, rightMin);

            long tmpResult = totalMax - totalMin + 1;

            result = Math.max(result, tmpResult);

        }

        System.out.println(result);
    }
}

class RMaxQRUQSegmentTree {
    private long segment[];
    private long lazy[];
    private boolean lazyFlag[];
    private static final int ROOT_NODE = 1;
    private int ub;
    private long initial;
    private int timeStamp = 0;

    RMaxQRUQSegmentTree(int n) {
        this(n, 2147483647);
    }
    RMaxQRUQSegmentTree(int n, long initial) {
        ub = upperBound(n + 1);
        segment = new long[ub * 2];
        lazy = new long[ub * 2];
        this.initial = initial;
        Arrays.fill(segment, initial);
        Arrays.fill(lazy, initial);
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

    void update(int start, int end, long val) {
        update(start, end, val, ROOT_NODE, 0, ub);
    }

    private void lazyEvaluate(int node, int l, int r) {
        if(lazyFlag[node]) {
            segment[node] = lazy[node];
            if(r - l > 1) {
                lazy[node*2] = lazy[node*2+1] = lazy[node];
                lazyFlag[node*2] = lazyFlag[node*2+1] = true;
            }
            lazyFlag[node] = false;
        }
    }

    private void update(int start, int end, long val, int node, int targetStart, int targetEnd) {
        lazyEvaluate(node, targetStart, targetEnd);
        if(is_contain(targetStart, targetEnd, start, end)) {
            // do something
            lazy[node] = val;
            lazyFlag[node] = true;
            lazyEvaluate(node, targetStart, targetEnd);
        } else if (is_overlap(start, end, targetStart, targetEnd)) {
            int lStart = targetStart;
            int lEnd = (targetStart + targetEnd)/2;
            int rStart = (targetStart + targetEnd)/2;
            int rEnd = targetEnd;
            update(start, end, val, node*2, lStart, lEnd);
            update(start, end, val, node*2+1, rStart, rEnd);
            segment[node] = Math.max(segment[node*2], segment[node*2 + 1]);
        }
        // if not overlap, do nothing
        return;
    }

    long findMax(int start, int end) {
        return findMax(start, end, ROOT_NODE, 0, ub);
    }

    private long findMax(int start, int end, int node, int targetStart, int targetEnd) {
        lazyEvaluate(node, targetStart, targetEnd);
        if(is_contain(targetStart, targetEnd, start, end)) {
            return segment[node];
        } else if (is_overlap(start, end, targetStart, targetEnd)) {
            int lStart = targetStart;
            int lEnd = (targetStart + targetEnd)/2;
            int rStart = (targetStart + targetEnd)/2;
            int rEnd = targetEnd;
            long result = initial;
            long resultL = findMax(start, end, node * 2, lStart, lEnd);
            long resultR = Math.max(result, findMax(start, end, node * 2 + 1, rStart, rEnd));

            result = Math.max(resultL, resultR);
            return result;
        }
        // if not overlap, do nothing
        return initial;
    }

    void printSegment() {
        for(int i = 0; i < segment.length; i++) {
            System.out.println("id : " + i + " value " + segment[i]);
        }
    }


}

class RMinQRUQSegmentTree {
    private long segment[];
    private long lazy[];
    private boolean lazyFlag[];
    private static final int ROOT_NODE = 1;
    private int ub;
    private long initial;
    private int timeStamp = 0;

    RMinQRUQSegmentTree(int n) {
        this(n, 2147483647);
    }
    RMinQRUQSegmentTree(int n, long initial) {
        ub = upperBound(n + 1);
        segment = new long[ub * 2];
        lazy = new long[ub * 2];
        this.initial = initial;
        Arrays.fill(segment, initial);
        Arrays.fill(lazy, initial);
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

    void update(int start, int end, long val) {
        update(start, end, val, ROOT_NODE, 0, ub);
    }

    private void lazyEvaluate(int node, int l, int r) {
        if(lazyFlag[node]) {
            segment[node] = lazy[node];
            if(r - l > 1) {
                lazy[node*2] = lazy[node*2+1] = lazy[node];
                lazyFlag[node*2] = lazyFlag[node*2+1] = true;
            }
            lazyFlag[node] = false;
        }
    }

    private void update(int start, int end, long val, int node, int targetStart, int targetEnd) {
        lazyEvaluate(node, targetStart, targetEnd);
        if(is_contain(targetStart, targetEnd, start, end)) {
            // do something
            lazy[node] = val;
            lazyFlag[node] = true;
            lazyEvaluate(node, targetStart, targetEnd);
        } else if (is_overlap(start, end, targetStart, targetEnd)) {
            int lStart = targetStart;
            int lEnd = (targetStart + targetEnd)/2;
            int rStart = (targetStart + targetEnd)/2;
            int rEnd = targetEnd;
            update(start, end, val, node*2, lStart, lEnd);
            update(start, end, val, node*2+1, rStart, rEnd);
            segment[node] = Math.min(segment[node*2], segment[node*2 + 1]);
        }
        // if not overlap, do nothing
        return;
    }

    long findMin(int start, int end) {
        return findMin(start, end, ROOT_NODE, 0, ub);
    }

    private long findMin(int start, int end, int node, int targetStart, int targetEnd) {
        lazyEvaluate(node, targetStart, targetEnd);
        if(is_contain(targetStart, targetEnd, start, end)) {
            return segment[node];
        } else if (is_overlap(start, end, targetStart, targetEnd)) {
            int lStart = targetStart;
            int lEnd = (targetStart + targetEnd)/2;
            int rStart = (targetStart + targetEnd)/2;
            int rEnd = targetEnd;
            long result = initial;
            long resultL = findMin(start, end, node * 2, lStart, lEnd);
            long resultR = Math.min(result, findMin(start, end, node * 2 + 1, rStart, rEnd));

            result = Math.min(resultL, resultR);
            return result;
        }
        // if not overlap, do nothing
        return initial;
    }

    void printSegment() {
        for(int i = 0; i < segment.length; i++) {
            System.out.println("id : " + i + " value " + segment[i]);
        }
    }


}