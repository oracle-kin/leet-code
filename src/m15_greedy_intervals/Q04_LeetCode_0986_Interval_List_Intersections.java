/*
 * ============================================================
 * [必做] 0986. Interval List Intersections
 * 难度：Medium
 * 链接：https://leetcode.com/problems/interval-list-intersections/
 * 模块：15 贪心与区间
 * 题型标签：区间 · 双指针 · 交集
 * ============================================================
 *
 * 做题前先写 3 行（写在下面，不要只放在脑子里）：
 * 1) 暴力：枚举两个列表的所有区间对求交集，O(m*n)。
 * 2) 优化：两列表均按起点有序且内部不相交；双指针每次求
 *    [max(start1, start2), min(end1, end2)]，若合法则加入；end 更小的指针后移。
 * 3) 复杂度：时间 O(m+n) / 空间 O(1) 额外（不计结果数组）
 *
 * 不变量：i、j 指向尚未处理完"可能还有交集"的区间；结束更早的区间不可能再与对方后续区间相交。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m15_greedy_intervals;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Q04_LeetCode_0986_Interval_List_Intersections {

    public static void main(String[] args) {
        Solution solution = new Solution();
        int passed = 0, failed = 0;

        // 题面示例 1
        if (check(solution.intervalIntersection(
                        new int[][]{{0, 2}, {5, 10}, {13, 23}, {24, 25}},
                        new int[][]{{1, 5}, {8, 12}, {15, 24}, {25, 26}}),
                new int[][]{{1, 2}, {5, 5}, {8, 10}, {15, 23}, {24, 24}, {25, 25}},
                "题面示例 1")) passed++; else failed++;

        // 题面示例 2
        if (check(solution.intervalIntersection(
                        new int[][]{{1, 3}, {5, 9}}, new int[][]{{2, 4}, {6, 8}}),
                new int[][]{{2, 3}, {6, 8}}, "题面示例 2")) passed++; else failed++;

        // 边界：无交集、端点相接、空列表
        if (check(solution.intervalIntersection(
                        new int[][]{{1, 2}}, new int[][]{{5, 6}}),
                new int[][]{}, "无交集")) passed++; else failed++;
        if (check(solution.intervalIntersection(
                        new int[][]{{1, 3}}, new int[][]{{3, 5}}),
                new int[][]{{3, 3}}, "端点相接")) passed++; else failed++;
        if (check(solution.intervalIntersection(
                        new int[][]{}, new int[][]{{1, 2}, {3, 4}}),
                new int[][]{}, "firstList 为空")) passed++; else failed++;
        if (check(solution.intervalIntersection(
                        new int[][]{{1, 2}}, new int[][]{}),
                new int[][]{}, "secondList 为空")) passed++; else failed++;
        if (check(solution.intervalIntersection(
                        new int[][]{}, new int[][]{}),
                new int[][]{}, "两个都为空")) passed++; else failed++;
        if (check(solution.intervalIntersection(
                        new int[][]{{Integer.MIN_VALUE, 0}}, new int[][]{{0, Integer.MAX_VALUE}}),
                new int[][]{{0, 0}}, "int 极值端点相接")) passed++; else failed++;

        // 暴力解法：同一批用例再跑一遍
        BruteForce brute = new BruteForce();
        if (check(brute.intervalIntersection(
                        new int[][]{{0, 2}, {5, 10}, {13, 23}, {24, 25}},
                        new int[][]{{1, 5}, {8, 12}, {15, 24}, {25, 26}}),
                new int[][]{{1, 2}, {5, 5}, {8, 10}, {15, 23}, {24, 24}, {25, 25}},
                "[暴力] 题面示例 1")) passed++;
        else failed++;
        if (check(brute.intervalIntersection(
                        new int[][]{{1, 3}, {5, 9}}, new int[][]{{2, 4}, {6, 8}}),
                new int[][]{{2, 3}, {6, 8}}, "[暴力] 题面示例 2")) passed++;
        else failed++;
        if (check(brute.intervalIntersection(
                        new int[][]{{1, 2}}, new int[][]{{5, 6}}),
                new int[][]{}, "[暴力] 无交集")) passed++;
        else failed++;
        if (check(brute.intervalIntersection(
                        new int[][]{{1, 3}}, new int[][]{{3, 5}}),
                new int[][]{{3, 3}}, "[暴力] 端点相接")) passed++;
        else failed++;
        if (check(brute.intervalIntersection(
                        new int[][]{}, new int[][]{{1, 2}, {3, 4}}),
                new int[][]{}, "[暴力] firstList 为空")) passed++;
        else failed++;
        if (check(brute.intervalIntersection(
                        new int[][]{{1, 2}}, new int[][]{}),
                new int[][]{}, "[暴力] secondList 为空")) passed++;
        else failed++;
        if (check(brute.intervalIntersection(
                        new int[][]{}, new int[][]{}),
                new int[][]{}, "[暴力] 两个都为空")) passed++;
        else failed++;
        if (check(brute.intervalIntersection(
                        new int[][]{{Integer.MIN_VALUE, 0}}, new int[][]{{0, Integer.MAX_VALUE}}),
                new int[][]{{0, 0}}, "[暴力] int 极值端点相接")) passed++;
        else failed++;

        System.out.println(failed == 0 ? "ALL PASS (" + passed + "/" + passed + ")"
                : "FAILED: " + failed + " / " + (passed + failed) + " cases");
    }

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public int[][] intervalIntersection(int[][] firstList, int[][] secondList) {
            List<int[]> res = new ArrayList<>();
            int i = 0, j = 0;
            while (i < firstList.length && j < secondList.length) {
                int lo = Math.max(firstList[i][0], secondList[j][0]);
                int hi = Math.min(firstList[i][1], secondList[j][1]);
                // 端点相接（lo == hi）也算交集
                if (lo <= hi) {
                    res.add(new int[]{lo, hi});
                }
                // 结束更早的区间以后不可能再产生交集
                if (firstList[i][1] < secondList[j][1]) {
                    i++;
                } else {
                    j++;
                }
            }
            return res.toArray(new int[0][]);
        }
    }

    // 暴力解法：枚举 firstList 与 secondList 的所有区间对，逐一求交集。
    // 时间 O(m*n) / 空间 O(1) 额外（不计结果数组）。
    static class BruteForce {
        public int[][] intervalIntersection(int[][] firstList, int[][] secondList) {
            List<int[]> res = new ArrayList<>();
            for (int i = 0; i < firstList.length; i++) {
                for (int j = 0; j < secondList.length; j++) {
                    int lo = Math.max(firstList[i][0], secondList[j][0]);
                    int hi = Math.min(firstList[i][1], secondList[j][1]);
                    if (lo <= hi) {
                        res.add(new int[]{lo, hi});
                    }
                }
            }
            return res.toArray(new int[0][]);
        }
    }

    private static boolean check(int[][] actual, int[][] expected, String label) {
        boolean ok = Arrays.deepEquals(actual, expected);
        System.out.printf("%-26s actual=%s expected=%s %s%n",
                label, Arrays.deepToString(actual), Arrays.deepToString(expected), ok ? "PASS" : "FAIL");
        return ok;
    }
}
