/*
 * ============================================================
 * [选做] 0973. K Closest Points to Origin
 * 难度：Medium
 * 链接：https://leetcode.com/problems/k-closest-points-to-origin/
 * 模块：10 堆与TopK
 * 题型标签：Top-K · 距离
 * ============================================================
 *
 * 做题前先写 3 行（写在下面，不要只放在脑子里）：
 * 1) 暴力：计算每个点到原点距离平方，按距离全排序后取前 k 个 → O(n log n)
 * 2) 优化：大小为 k 的大根堆（按距离），堆顶是当前选中的最远点；新点更近则替换堆顶 → O(n log k)
 * 3) 复杂度：时间 O(n log k) / 空间 O(k)
 *
 * 不变量：堆中保存当前距离最小的 k 个点，堆顶为其中距离最大的点。
 * 坑：距离用平方即可，不必开根号；用 long 计算避免坐标平方和溢出；结果顺序任意。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m10_heap_topk;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;

public class Q07_LeetCode_0973_K_Closest_Points_to_Origin {

    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) {
        Solution s = new Solution();
        check("example1 k=1", new int[][]{{1, 3}, {-2, 2}}, 1,
                s.kClosest(new int[][]{{1, 3}, {-2, 2}}, 1));
        check("example2 k=2", new int[][]{{3, 3}, {5, -1}, {-2, 4}}, 2,
                s.kClosest(new int[][]{{3, 3}, {5, -1}, {-2, 4}}, 2));
        check("k = n", new int[][]{{0, 0}, {1, 1}}, 2,
                s.kClosest(new int[][]{{0, 0}, {1, 1}}, 2));
        check("single point", new int[][]{{-5, 0}}, 1,
                s.kClosest(new int[][]{{-5, 0}}, 1));
        check("duplicate points", new int[][]{{1, 0}, {1, 0}, {-1, 0}}, 2,
                s.kClosest(new int[][]{{1, 0}, {1, 0}, {-1, 0}}, 2));
        check("large coordinates", new int[][]{{10000, 10000}, {-10000, -10000}, {1, 0}}, 1,
                s.kClosest(new int[][]{{10000, 10000}, {-10000, -10000}, {1, 0}}, 1));
        check("all tied distances", new int[][]{{1, 0}, {-1, 0}, {0, 1}, {0, -1}}, 2,
                s.kClosest(new int[][]{{1, 0}, {-1, 0}, {0, 1}, {0, -1}}, 2));

        // 暴力解法：同一批用例再跑一遍
        BruteForce brute = new BruteForce();
        check("[暴力] example1 k=1", new int[][]{{1, 3}, {-2, 2}}, 1,
                brute.kClosest(new int[][]{{1, 3}, {-2, 2}}, 1));
        check("[暴力] example2 k=2", new int[][]{{3, 3}, {5, -1}, {-2, 4}}, 2,
                brute.kClosest(new int[][]{{3, 3}, {5, -1}, {-2, 4}}, 2));
        check("[暴力] k = n", new int[][]{{0, 0}, {1, 1}}, 2,
                brute.kClosest(new int[][]{{0, 0}, {1, 1}}, 2));
        check("[暴力] single point", new int[][]{{-5, 0}}, 1,
                brute.kClosest(new int[][]{{-5, 0}}, 1));
        check("[暴力] duplicate points", new int[][]{{1, 0}, {1, 0}, {-1, 0}}, 2,
                brute.kClosest(new int[][]{{1, 0}, {1, 0}, {-1, 0}}, 2));
        check("[暴力] large coordinates", new int[][]{{10000, 10000}, {-10000, -10000}, {1, 0}}, 1,
                brute.kClosest(new int[][]{{10000, 10000}, {-10000, -10000}, {1, 0}}, 1));
        check("[暴力] all tied distances", new int[][]{{1, 0}, {-1, 0}, {0, 1}, {0, -1}}, 2,
                brute.kClosest(new int[][]{{1, 0}, {-1, 0}, {0, 1}, {0, -1}}, 2));

        System.out.println(failed == 0 ? "ALL PASS (" + passed + " cases)" : "FAILED " + failed + ", passed " + passed);
    }

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public int[][] kClosest(int[][] points, int k) {
            // 大根堆：距离大的在堆顶，便于淘汰当前最远点
            PriorityQueue<int[]> maxHeap = new PriorityQueue<>((a, b) ->
                    Long.compare(dist(b), dist(a)));
            for (int[] p : points) {
                maxHeap.offer(p);
                if (maxHeap.size() > k) {
                    maxHeap.poll();
                }
            }
            int[][] res = new int[k][];
            for (int i = 0; i < k; i++) {
                res[i] = maxHeap.poll();
            }
            return res;
        }

        private long dist(int[] p) {
            long x = p[0], y = p[1];
            return x * x + y * y;
        }
    }

    // 暴力解法：按距离平方全排序后取前 k 个点；时间 O(n log n) / 空间 O(n)
    static class BruteForce {
        public int[][] kClosest(int[][] points, int k) {
            int[][] sorted = points.clone();
            Arrays.sort(sorted, (a, b) -> Long.compare(dist(a), dist(b)));
            return Arrays.copyOf(sorted, k);
        }

        private long dist(int[] p) {
            long x = p[0], y = p[1];
            return x * x + y * y;
        }
    }

    // 归一化校验：结果顺序任意；要求选中的 k 个点均来自输入，且选中最大距离 <= 未选中最小距离
    private static void check(String name, int[][] points, int k, int[][] actual) {
        boolean ok = verify(points, k, actual);
        if (ok) passed++; else failed++;
        System.out.println((ok ? "PASS" : "FAIL") + " " + name + " actual=" + format(actual));
    }

    private static boolean verify(int[][] points, int k, int[][] actual) {
        if (actual == null || actual.length != k) {
            return false;
        }
        List<int[]> pool = new ArrayList<>();
        for (int[] p : points) {
            pool.add(new int[]{p[0], p[1]});
        }
        long maxSelected = Long.MIN_VALUE;
        for (int[] p : actual) {
            if (p == null || p.length != 2) {
                return false;
            }
            int idx = -1;
            for (int i = 0; i < pool.size(); i++) {
                if (pool.get(i)[0] == p[0] && pool.get(i)[1] == p[1]) {
                    idx = i;
                    break;
                }
            }
            if (idx < 0) {
                return false;
            }
            pool.remove(idx);
            maxSelected = Math.max(maxSelected, dist(p));
        }
        long minUnselected = Long.MAX_VALUE;
        for (int[] p : pool) {
            minUnselected = Math.min(minUnselected, dist(p));
        }
        return maxSelected <= minUnselected;
    }

    private static long dist(int[] p) {
        long x = p[0], y = p[1];
        return x * x + y * y;
    }

    private static String format(int[][] pts) {
        if (pts == null) {
            return "null";
        }
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < pts.length; i++) {
            if (i > 0) {
                sb.append(",");
            }
            sb.append(pts[i] == null ? "null" : "[" + pts[i][0] + "," + pts[i][1] + "]");
        }
        return sb.append("]").toString();
    }
}
