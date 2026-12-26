/*
 * ============================================================
 * [必做] 0435. Non-overlapping Intervals
 * 难度：Medium
 * 链接：https://leetcode.com/problems/non-overlapping-intervals/
 * 模块：15 贪心与区间
 * 题型标签：区间 · 最多不重叠
 * ============================================================
 *
 * 做题前先写 3 行（写在下面，不要只放在脑子里）：
 * 1) 暴力：枚举保留哪些区间并检查两两不重叠，取保留最多/删除最少；指数级。
 * 2) 优化：按右端点升序排序，贪心保留结束最早的区间；后续区间起点 >= 上次保留的右端点
 *    则保留，否则删除（它结束更晚或一样晚，不优于当前选择）。
 * 3) 复杂度：时间 O(n log n) / 空间 O(1) 额外（不计排序栈）
 *
 * 不变量：lastEnd 是已保留区间的最大右端点（等于最后一个保留区间的右端点）；
 * 每次遇到起点 >= lastEnd 就保留，能留出最大的后续空间。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m15_greedy_intervals;

import java.util.Arrays;

public class Q05_LeetCode_0435_Non_overlapping_Intervals {

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public int eraseOverlapIntervals(int[][] intervals) {
            if (intervals == null || intervals.length <= 1) {
                return 0;
            }
            // 按右端点升序；相等时按左端点无影响
            Arrays.sort(intervals, (a, b) -> Integer.compare(a[1], b[1]));
            int removed = 0;
            int lastEnd = intervals[0][1]; // 第一个区间（结束最早）一定保留
            for (int i = 1; i < intervals.length; i++) {
                // 起点 >= 上一个保留区间的右端点：不重叠（端点相接可共存）
                if (intervals[i][0] >= lastEnd) {
                    lastEnd = intervals[i][1];
                } else {
                    removed++;
                }
            }
            return removed;
        }
    }

    public static void main(String[] args) {
        Solution solution = new Solution();
        int passed = 0, failed = 0;

        // 题面示例
        int r1 = solution.eraseOverlapIntervals(new int[][]{{1, 2}, {2, 3}, {3, 4}, {1, 3}});
        passed += r1 == 1 ? 1 : 0; failed += r1 == 1 ? 0 : 1;
        System.out.printf("%-44s actual=%-3d expected=%-3d %s%n",
                "[[1,2],[2,3],[3,4],[1,3]]", r1, 1, r1 == 1 ? "PASS" : "FAIL");

        int r2 = solution.eraseOverlapIntervals(new int[][]{{1, 2}, {1, 2}, {1, 2}});
        passed += r2 == 2 ? 1 : 0; failed += r2 == 2 ? 0 : 1;
        System.out.printf("%-44s actual=%-3d expected=%-3d %s%n",
                "[[1,2],[1,2],[1,2]]", r2, 2, r2 == 2 ? "PASS" : "FAIL");

        int r3 = solution.eraseOverlapIntervals(new int[][]{{1, 2}, {2, 3}});
        passed += r3 == 0 ? 1 : 0; failed += r3 == 0 ? 0 : 1;
        System.out.printf("%-44s actual=%-3d expected=%-3d %s%n",
                "[[1,2],[2,3]] 端点相接", r3, 0, r3 == 0 ? "PASS" : "FAIL");

        // 边界：单区间、空数组、全重叠、极值
        int r4 = solution.eraseOverlapIntervals(new int[][]{{1, 2}});
        passed += r4 == 0 ? 1 : 0; failed += r4 == 0 ? 0 : 1;
        System.out.printf("%-44s actual=%-3d expected=%-3d %s%n",
                "[[1,2]] 单区间", r4, 0, r4 == 0 ? "PASS" : "FAIL");

        int r5 = solution.eraseOverlapIntervals(new int[][]{});
        passed += r5 == 0 ? 1 : 0; failed += r5 == 0 ? 0 : 1;
        System.out.printf("%-44s actual=%-3d expected=%-3d %s%n",
                "[] 空数组", r5, 0, r5 == 0 ? "PASS" : "FAIL");

        int r6 = solution.eraseOverlapIntervals(new int[][]{{1, 10}, {2, 3}, {4, 5}, {6, 7}});
        passed += r6 == 1 ? 1 : 0; failed += r6 == 1 ? 0 : 1;
        System.out.printf("%-44s actual=%-3d expected=%-3d %s%n",
                "[[1,10],[2,3],[4,5],[6,7]]", r6, 1, r6 == 1 ? "PASS" : "FAIL");

        int r7 = solution.eraseOverlapIntervals(new int[][]{
                {Integer.MIN_VALUE, Integer.MAX_VALUE}, {Integer.MIN_VALUE, Integer.MAX_VALUE}});
        passed += r7 == 1 ? 1 : 0; failed += r7 == 1 ? 0 : 1;
        System.out.printf("%-44s actual=%-3d expected=%-3d %s%n",
                "两个 int 极值区间重叠", r7, 1, r7 == 1 ? "PASS" : "FAIL");

        int r8 = solution.eraseOverlapIntervals(new int[][]{
                {Integer.MIN_VALUE, 0}, {0, Integer.MAX_VALUE}});
        passed += r8 == 0 ? 1 : 0; failed += r8 == 0 ? 0 : 1;
        System.out.printf("%-44s actual=%-3d expected=%-3d %s%n",
                "int 极值区间端点相接", r8, 0, r8 == 0 ? "PASS" : "FAIL");

        // 暴力解法：同一批用例再跑一遍
        BruteForce brute = new BruteForce();

        int b1 = brute.eraseOverlapIntervals(new int[][]{{1, 2}, {2, 3}, {3, 4}, {1, 3}});
        passed += b1 == 1 ? 1 : 0;
        failed += b1 == 1 ? 0 : 1;
        System.out.printf("%-44s actual=%-3d expected=%-3d %s%n",
                "[暴力] [[1,2],[2,3],[3,4],[1,3]]", b1, 1, b1 == 1 ? "PASS" : "FAIL");

        int b2 = brute.eraseOverlapIntervals(new int[][]{{1, 2}, {1, 2}, {1, 2}});
        passed += b2 == 2 ? 1 : 0;
        failed += b2 == 2 ? 0 : 1;
        System.out.printf("%-44s actual=%-3d expected=%-3d %s%n",
                "[暴力] [[1,2],[1,2],[1,2]]", b2, 2, b2 == 2 ? "PASS" : "FAIL");

        int b3 = brute.eraseOverlapIntervals(new int[][]{{1, 2}, {2, 3}});
        passed += b3 == 0 ? 1 : 0;
        failed += b3 == 0 ? 0 : 1;
        System.out.printf("%-44s actual=%-3d expected=%-3d %s%n",
                "[暴力] [[1,2],[2,3]] 端点相接", b3, 0, b3 == 0 ? "PASS" : "FAIL");

        int b4 = brute.eraseOverlapIntervals(new int[][]{{1, 2}});
        passed += b4 == 0 ? 1 : 0;
        failed += b4 == 0 ? 0 : 1;
        System.out.printf("%-44s actual=%-3d expected=%-3d %s%n",
                "[暴力] [[1,2]] 单区间", b4, 0, b4 == 0 ? "PASS" : "FAIL");

        int b5 = brute.eraseOverlapIntervals(new int[][]{});
        passed += b5 == 0 ? 1 : 0;
        failed += b5 == 0 ? 0 : 1;
        System.out.printf("%-44s actual=%-3d expected=%-3d %s%n",
                "[暴力] [] 空数组", b5, 0, b5 == 0 ? "PASS" : "FAIL");

        int b6 = brute.eraseOverlapIntervals(new int[][]{{1, 10}, {2, 3}, {4, 5}, {6, 7}});
        passed += b6 == 1 ? 1 : 0;
        failed += b6 == 1 ? 0 : 1;
        System.out.printf("%-44s actual=%-3d expected=%-3d %s%n",
                "[暴力] [[1,10],[2,3],[4,5],[6,7]]", b6, 1, b6 == 1 ? "PASS" : "FAIL");

        int b7 = brute.eraseOverlapIntervals(new int[][]{
                {Integer.MIN_VALUE, Integer.MAX_VALUE}, {Integer.MIN_VALUE, Integer.MAX_VALUE}});
        passed += b7 == 1 ? 1 : 0;
        failed += b7 == 1 ? 0 : 1;
        System.out.printf("%-44s actual=%-3d expected=%-3d %s%n",
                "[暴力] 两个 int 极值区间重叠", b7, 1, b7 == 1 ? "PASS" : "FAIL");

        int b8 = brute.eraseOverlapIntervals(new int[][]{
                {Integer.MIN_VALUE, 0}, {0, Integer.MAX_VALUE}});
        passed += b8 == 0 ? 1 : 0;
        failed += b8 == 0 ? 0 : 1;
        System.out.printf("%-44s actual=%-3d expected=%-3d %s%n",
                "[暴力] int 极值区间端点相接", b8, 0, b8 == 0 ? "PASS" : "FAIL");

        System.out.println(failed == 0 ? "ALL PASS (" + passed + "/" + passed + ")"
                : "FAILED: " + failed + " / " + (passed + failed) + " cases");
    }

    // 暴力解法：枚举保留区间的所有子集（位掩码），检查子集内区间两两不重叠，保留最多者。
    // 时间 O(2^n * n^2) / 空间 O(1)（不计输入）。
    static class BruteForce {
        public int eraseOverlapIntervals(int[][] intervals) {
            if (intervals == null || intervals.length <= 1) {
                return 0;
            }
            int n = intervals.length;
            int maxKept = 0;
            for (int mask = 0; mask < (1 << n); mask++) {
                int kept = Integer.bitCount(mask);
                if (kept <= maxKept) {
                    continue;
                }
                if (isNonOverlapping(intervals, mask)) {
                    maxKept = kept;
                }
            }
            return n - maxKept;
        }

        private boolean isNonOverlapping(int[][] intervals, int mask) {
            for (int i = 0; i < intervals.length; i++) {
                if ((mask & (1 << i)) == 0) {
                    continue;
                }
                for (int j = i + 1; j < intervals.length; j++) {
                    if ((mask & (1 << j)) == 0) {
                        continue;
                    }
                    // 闭区间：端点相接不算重叠，可共存
                    if (!(intervals[i][1] <= intervals[j][0] || intervals[j][1] <= intervals[i][0])) {
                        return false;
                    }
                }
            }
            return true;
        }
    }
}
