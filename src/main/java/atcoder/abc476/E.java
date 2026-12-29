
package atcoder.abc476;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class E {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int m = sc.nextInt();

        //区間内の最大値と最小値を求めるためのセグメントツリーがあるとやりやすい。
        RMaxQRUQSegmentTree maxQRUQSegmentTree = new RMaxQRUQSegmentTree(n,0);
        RMinQRUQSegmentTree minQRUQSegmentTree = new RMinQRUQSegmentTree(n);
        Map<Integer, Integer> map = new HashMap<>();

        for(int i = 0; i < n; i++) {
            int tmp = sc.nextInt();
            maxQRUQSegmentTree.update(i, i + 1, tmp);
            minQRUQSegmentTree.update(i, i + 1, tmp);
            map.put(tmp, i);
        }

        for(int i = 0; i < m; i++) {
            int l = sc.nextInt() - 1;
            int r = sc.nextInt();

            int maxValue = maxQRUQSegmentTree.findMax(l, r);
            int maxIndex = map.get(maxValue);
            int minValue = minQRUQSegmentTree.findMin(l, r);
            int minIndex = map.get(minValue);

            maxQRUQSegmentTree.update(maxIndex, maxIndex + 1, minValue);
            maxQRUQSegmentTree.update(minIndex, minIndex + 1, maxValue);
            minQRUQSegmentTree.update(maxIndex, maxIndex + 1, minValue);
            minQRUQSegmentTree.update(minIndex, minIndex + 1, maxValue);

            map.put(minValue, maxIndex);
            map.put(maxValue, minIndex);
        }

        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < n; i++) {
            sb.append(minQRUQSegmentTree.findMin(i, i + 1) + " ");
        }
        System.out.println(sb);
    }
}

class RMaxQRUQSegmentTree {
    private int segment[];
    private int lazy[];
    private boolean lazyFlag[];
    private static final int ROOT_NODE = 1;
    private int ub;
    private int initial;
    private int timeStamp = 0;

    RMaxQRUQSegmentTree(int n) {
        this(n, 2147483647);
    }
    RMaxQRUQSegmentTree(int n, int initial) {
        ub = upperBound(n + 1);
        segment = new int[ub * 2];
        lazy = new int[ub * 2];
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

    void update(int start, int end, int val) {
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

    private void update(int start, int end, int val, int node, int targetStart, int targetEnd) {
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

    int findMax(int start, int end) {
        return findMax(start, end, ROOT_NODE, 0, ub);
    }

    private int findMax(int start, int end, int node, int targetStart, int targetEnd) {
        lazyEvaluate(node, targetStart, targetEnd);
        if(is_contain(targetStart, targetEnd, start, end)) {
            return segment[node];
        } else if (is_overlap(start, end, targetStart, targetEnd)) {
            int lStart = targetStart;
            int lEnd = (targetStart + targetEnd)/2;
            int rStart = (targetStart + targetEnd)/2;
            int rEnd = targetEnd;
            int result = initial;
            int resultL = findMax(start, end, node * 2, lStart, lEnd);
            int resultR = Math.max(result, findMax(start, end, node * 2 + 1, rStart, rEnd));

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
    private int segment[];
    private int lazy[];
    private boolean lazyFlag[];
    private static final int ROOT_NODE = 1;
    private int ub;
    private int initial;
    private int timeStamp = 0;

    RMinQRUQSegmentTree(int n) {
        this(n, 2147483647);
    }
    RMinQRUQSegmentTree(int n, int initial) {
        ub = upperBound(n + 1);
        segment = new int[ub * 2];
        lazy = new int[ub * 2];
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

    void update(int start, int end, int val) {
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

    private void update(int start, int end, int val, int node, int targetStart, int targetEnd) {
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

    int findMin(int start, int end) {
        return findMin(start, end, ROOT_NODE, 0, ub);
    }

    private int findMin(int start, int end, int node, int targetStart, int targetEnd) {
        lazyEvaluate(node, targetStart, targetEnd);
        if(is_contain(targetStart, targetEnd, start, end)) {
            return segment[node];
        } else if (is_overlap(start, end, targetStart, targetEnd)) {
            int lStart = targetStart;
            int lEnd = (targetStart + targetEnd)/2;
            int rStart = (targetStart + targetEnd)/2;
            int rEnd = targetEnd;
            int result = initial;
            int resultL = findMin(start, end, node * 2, lStart, lEnd);
            int resultR = Math.min(result, findMin(start, end, node * 2 + 1, rStart, rEnd));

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