/*
 * ============================================================
 * [必做] 0056. Merge Intervals
 * 难度：Medium
 * 链接：https://leetcode.com/problems/merge-intervals/
 * 模块：15 贪心与区间
 * 题型标签：区间 · 合并
 * ============================================================
 *
 * 做题前先写 3 行（写在下面，不要只放在脑子里）：
 * 1) 暴力：反复两两检查区间是否重叠并合并，直到没有变化；时间 O(n²)~O(n³)。
 * 2) 优化：按左端点升序排序，顺序扫描；当前区间左端点 <= 上一合并区间右端点则合并
 *    （右端点取 max），否则开启新区间。
 * 3) 复杂度：时间 O(n log n) / 空间 O(n)（结果数组；排序栈开销 O(log n)）
 *
 * 不变量：merged 中最后一个区间与后续任何未处理区间只可能在其右端延伸；排序后左端点单调。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m15_greedy_intervals;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Q03_LeetCode_0056_Merge_Intervals {

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public int[][] merge(int[][] intervals) {
            if (intervals == null || intervals.length == 0) {
                return new int[0][0];
            }
            // 按左端点升序；Integer.compare 避免极端值相减溢出
            Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
            List<int[]> merged = new ArrayList<>();
            int[] cur = {intervals[0][0], intervals[0][1]};
            for (int i = 1; i < intervals.length; i++) {
                int[] next = intervals[i];
                if (next[0] <= cur[1]) {
                    // 有重叠（含端点相接），只可能向右扩展
                    cur[1] = Math.max(cur[1], next[1]);
                } else {
                    merged.add(cur);
                    cur = new int[]{next[0], next[1]};
                }
            }
            merged.add(cur);
            return merged.toArray(new int[0][]);
        }
    }

    public static void main(String[] args) {
        Solution solution = new Solution();
        int passed = 0, failed = 0;

        // 题面示例
        if (check(solution.merge(new int[][]{{1, 3}, {2, 6}, {8, 10}, {15, 18}}),
                new int[][]{{1, 6}, {8, 10}, {15, 18}}, "[[1,3],[2,6],[8,10],[15,18]]")) passed++; else failed++;
        if (check(solution.merge(new int[][]{{1, 4}, {4, 5}}),
                new int[][]{{1, 5}}, "[[1,4],[4,5]] 端点相接")) passed++; else failed++;

        // 边界：乱序、单区间、空数组、包含关系、极值
        if (check(solution.merge(new int[][]{{1, 4}, {0, 2}, {3, 5}}),
                new int[][]{{0, 5}}, "[[1,4],[0,2],[3,5]] 乱序")) passed++; else failed++;
        if (check(solution.merge(new int[][]{{1, 2}}),
                new int[][]{{1, 2}}, "[[1,2]] 单区间")) passed++; else failed++;
        if (check(solution.merge(new int[][]{}),
                new int[][]{}, "[] 空数组")) passed++; else failed++;
        if (check(solution.merge(new int[][]{{1, 10}, {2, 3}, {4, 5}}),
                new int[][]{{1, 10}}, "[[1,10],[2,3],[4,5]] 包含")) passed++; else failed++;
        if (check(solution.merge(new int[][]{{Integer.MIN_VALUE, 0}, {1, Integer.MAX_VALUE}}),
                new int[][]{{Integer.MIN_VALUE, 0}, {1, Integer.MAX_VALUE}}, "int 极值不相交")) passed++; else failed++;
        if (check(solution.merge(new int[][]{{Integer.MIN_VALUE, Integer.MAX_VALUE}, {0, 0}}),
                new int[][]{{Integer.MIN_VALUE, Integer.MAX_VALUE}}, "int 极值包含")) passed++; else failed++;

        // 暴力解法：同一批用例再跑一遍
        BruteForce brute = new BruteForce();
        if (check(brute.merge(new int[][]{{1, 3}, {2, 6}, {8, 10}, {15, 18}}),
                new int[][]{{1, 6}, {8, 10}, {15, 18}}, "[暴力] [[1,3],[2,6],[8,10],[15,18]]")) passed++;
        else failed++;
        if (check(brute.merge(new int[][]{{1, 4}, {4, 5}}),
                new int[][]{{1, 5}}, "[暴力] [[1,4],[4,5]] 端点相接")) passed++;
        else failed++;
        if (check(brute.merge(new int[][]{{1, 4}, {0, 2}, {3, 5}}),
                new int[][]{{0, 5}}, "[暴力] [[1,4],[0,2],[3,5]] 乱序")) passed++;
        else failed++;
        if (check(brute.merge(new int[][]{{1, 2}}),
                new int[][]{{1, 2}}, "[暴力] [[1,2]] 单区间")) passed++;
        else failed++;
        if (check(brute.merge(new int[][]{}),
                new int[][]{}, "[暴力] [] 空数组")) passed++;
        else failed++;
        if (check(brute.merge(new int[][]{{1, 10}, {2, 3}, {4, 5}}),
                new int[][]{{1, 10}}, "[暴力] [[1,10],[2,3],[4,5]] 包含")) passed++;
        else failed++;
        if (check(brute.merge(new int[][]{{Integer.MIN_VALUE, 0}, {1, Integer.MAX_VALUE}}),
                new int[][]{{Integer.MIN_VALUE, 0}, {1, Integer.MAX_VALUE}}, "[暴力] int 极值不相交")) passed++;
        else failed++;
        if (check(brute.merge(new int[][]{{Integer.MIN_VALUE, Integer.MAX_VALUE}, {0, 0}}),
                new int[][]{{Integer.MIN_VALUE, Integer.MAX_VALUE}}, "[暴力] int 极值包含")) passed++;
        else failed++;

        System.out.println(failed == 0 ? "ALL PASS (" + passed + "/" + passed + ")"
                : "FAILED: " + failed + " / " + (passed + failed) + " cases");
    }

    // 暴力解法：反复两两扫描区间，把相交（含端点相接）的两个区间合并，直到一轮扫描没有任何合并。
    // 时间 O(n^3) 最坏 / 空间 O(n)。
    static class BruteForce {
        public int[][] merge(int[][] intervals) {
            if (intervals == null || intervals.length == 0) {
                return new int[0][0];
            }
            List<int[]> list = new ArrayList<>();
            for (int[] in : intervals) {
                list.add(new int[]{in[0], in[1]});
            }
            boolean changed = true;
            while (changed) {
                changed = false;
                for (int i = 0; i < list.size() && !changed; i++) {
                    for (int j = i + 1; j < list.size(); j++) {
                        int[] a = list.get(i);
                        int[] b = list.get(j);
                        // 闭区间相交（端点相接也算）
                        if (a[0] <= b[1] && b[0] <= a[1]) {
                            int[] merged = {Math.min(a[0], b[0]), Math.max(a[1], b[1])};
                            list.remove(j);
                            list.remove(i);
                            list.add(merged);
                            changed = true;
                            break;
                        }
                    }
                }
            }
            int[][] res = list.toArray(new int[0][]);
            Arrays.sort(res, (a, b) -> Integer.compare(a[0], b[0]));
            return res;
        }
    }

    private static boolean check(int[][] actual, int[][] expected, String label) {
        boolean ok = Arrays.deepEquals(actual, expected);
        System.out.printf("%-42s actual=%s expected=%s %s%n",
                label, Arrays.deepToString(actual), Arrays.deepToString(expected), ok ? "PASS" : "FAIL");
        return ok;
    }
}
