/*
 * ============================================================
 * [必做] 0452. Minimum Number of Arrows to Burst Balloons
 * 难度：Medium
 * 链接：https://leetcode.com/problems/minimum-number-of-arrows-to-burst-balloons/
 * 模块：15 贪心与区间
 * 题型标签：区间 · 最少箭
 * ============================================================
 *
 * 做题前先写 3 行（写在下面，不要只放在脑子里）：
 * 1) 暴力：枚举所有气球端点为候选箭位置，穷举最少点数覆盖全部区间；指数级。
 * 2) 优化：按右端点升序，贪心在最早结束气球的右端点射箭；所有左端点 <= 该箭位置的气球
 *    一并被戳破（左右端点均包含），遇到左端点 > 当前箭位置时再补一箭。
 * 3) 复杂度：时间 O(n log n) / 空间 O(1) 额外（不计排序栈）
 *
 * 坑：端点可为 ±2^31-1，比较必须用 long，不能写 start - prevEnd > 0，否则溢出。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m15_greedy_intervals;

import java.util.Arrays;

public class Q06_LeetCode_0452_Minimum_Number_of_Arrows_to_Burst_Balloons {

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public int findMinArrowShots(int[][] points) {
            if (points == null || points.length == 0) {
                return 0;
            }
            // 按右端点升序；Integer.compare 不会溢出
            Arrays.sort(points, (a, b) -> Integer.compare(a[1], b[1]));
            int arrows = 1;
            long arrowPos = points[0][1]; // 第一支箭射在最早结束气球的右端点
            for (int i = 1; i < points.length; i++) {
                // 用 long 比较，避免 int 极值相减溢出；左端点 <= 箭位置即被戳破
                if ((long) points[i][0] > arrowPos) {
                    arrows++;
                    arrowPos = points[i][1];
                }
            }
            return arrows;
        }
    }

    public static void main(String[] args) {
        Solution solution = new Solution();
        int passed = 0, failed = 0;

        // 题面示例
        int r1 = solution.findMinArrowShots(new int[][]{{10, 16}, {2, 8}, {1, 6}, {7, 12}});
        passed += r1 == 2 ? 1 : 0; failed += r1 == 2 ? 0 : 1;
        System.out.printf("%-52s actual=%-3d expected=%-3d %s%n",
                "[[10,16],[2,8],[1,6],[7,12]]", r1, 2, r1 == 2 ? "PASS" : "FAIL");

        int r2 = solution.findMinArrowShots(new int[][]{{1, 2}, {3, 4}, {5, 6}});
        passed += r2 == 3 ? 1 : 0; failed += r2 == 3 ? 0 : 1;
        System.out.printf("%-52s actual=%-3d expected=%-3d %s%n",
                "[[1,2],[3,4],[5,6]]", r2, 3, r2 == 3 ? "PASS" : "FAIL");

        // 边界：端点相接共用一箭、单气球、空数组
        int r3 = solution.findMinArrowShots(new int[][]{{1, 2}, {2, 3}, {3, 4}, {4, 5}});
        passed += r3 == 2 ? 1 : 0; failed += r3 == 2 ? 0 : 1;
        System.out.printf("%-52s actual=%-3d expected=%-3d %s%n",
                "[[1,2],[2,3],[3,4],[4,5]] 端点相接", r3, 2, r3 == 2 ? "PASS" : "FAIL");

        int r4 = solution.findMinArrowShots(new int[][]{{1, 2}});
        passed += r4 == 1 ? 1 : 0; failed += r4 == 1 ? 0 : 1;
        System.out.printf("%-52s actual=%-3d expected=%-3d %s%n",
                "[[1,2]] 单气球", r4, 1, r4 == 1 ? "PASS" : "FAIL");

        int r5 = solution.findMinArrowShots(new int[][]{});
        passed += r5 == 0 ? 1 : 0; failed += r5 == 0 ? 0 : 1;
        System.out.printf("%-52s actual=%-3d expected=%-3d %s%n",
                "[] 空数组", r5, 0, r5 == 0 ? "PASS" : "FAIL");

        int r6 = solution.findMinArrowShots(new int[][]{{5, 5}, {5, 5}});
        passed += r6 == 1 ? 1 : 0; failed += r6 == 1 ? 0 : 1;
        System.out.printf("%-52s actual=%-3d expected=%-3d %s%n",
                "[[5,5],[5,5]] 同点", r6, 1, r6 == 1 ? "PASS" : "FAIL");

        // int 极值：避免减法溢出的关键用例
        int r7 = solution.findMinArrowShots(new int[][]{
                {Integer.MIN_VALUE, Integer.MAX_VALUE}, {Integer.MAX_VALUE, Integer.MAX_VALUE}});
        passed += r7 == 1 ? 1 : 0; failed += r7 == 1 ? 0 : 1;
        System.out.printf("%-52s actual=%-3d expected=%-3d %s%n",
                "int 极值重叠 [MIN,MAX] & [MAX,MAX]", r7, 1, r7 == 1 ? "PASS" : "FAIL");

        int r8 = solution.findMinArrowShots(new int[][]{
                {Integer.MIN_VALUE, Integer.MIN_VALUE}, {Integer.MAX_VALUE, Integer.MAX_VALUE}});
        passed += r8 == 2 ? 1 : 0; failed += r8 == 2 ? 0 : 1;
        System.out.printf("%-52s actual=%-3d expected=%-3d %s%n",
                "int 极值分离远端", r8, 2, r8 == 2 ? "PASS" : "FAIL");

        int r9 = solution.findMinArrowShots(new int[][]{
                {Integer.MIN_VALUE, -1}, {-1, Integer.MAX_VALUE}});
        passed += r9 == 1 ? 1 : 0; failed += r9 == 1 ? 0 : 1;
        System.out.printf("%-52s actual=%-3d expected=%-3d %s%n",
                "int 极值端点 -1 相接", r9, 1, r9 == 1 ? "PASS" : "FAIL");

        int r10 = solution.findMinArrowShots(new int[][]{
                {Integer.MIN_VALUE, 0}, {1, Integer.MAX_VALUE}});
        passed += r10 == 2 ? 1 : 0; failed += r10 == 2 ? 0 : 1;
        System.out.printf("%-52s actual=%-3d expected=%-3d %s%n",
                "int 极值区间 [MIN,0] & [1,MAX]", r10, 2, r10 == 2 ? "PASS" : "FAIL");

        // 暴力解法：同一批用例再跑一遍
        BruteForce brute = new BruteForce();

        int b1 = brute.findMinArrowShots(new int[][]{{10, 16}, {2, 8}, {1, 6}, {7, 12}});
        passed += b1 == 2 ? 1 : 0;
        failed += b1 == 2 ? 0 : 1;
        System.out.printf("%-52s actual=%-3d expected=%-3d %s%n",
                "[暴力] [[10,16],[2,8],[1,6],[7,12]]", b1, 2, b1 == 2 ? "PASS" : "FAIL");

        int b2 = brute.findMinArrowShots(new int[][]{{1, 2}, {3, 4}, {5, 6}});
        passed += b2 == 3 ? 1 : 0;
        failed += b2 == 3 ? 0 : 1;
        System.out.printf("%-52s actual=%-3d expected=%-3d %s%n",
                "[暴力] [[1,2],[3,4],[5,6]]", b2, 3, b2 == 3 ? "PASS" : "FAIL");

        int b3 = brute.findMinArrowShots(new int[][]{{1, 2}, {2, 3}, {3, 4}, {4, 5}});
        passed += b3 == 2 ? 1 : 0;
        failed += b3 == 2 ? 0 : 1;
        System.out.printf("%-52s actual=%-3d expected=%-3d %s%n",
                "[暴力] [[1,2],[2,3],[3,4],[4,5]] 端点相接", b3, 2, b3 == 2 ? "PASS" : "FAIL");

        int b4 = brute.findMinArrowShots(new int[][]{{1, 2}});
        passed += b4 == 1 ? 1 : 0;
        failed += b4 == 1 ? 0 : 1;
        System.out.printf("%-52s actual=%-3d expected=%-3d %s%n",
                "[暴力] [[1,2]] 单气球", b4, 1, b4 == 1 ? "PASS" : "FAIL");

        int b5 = brute.findMinArrowShots(new int[][]{});
        passed += b5 == 0 ? 1 : 0;
        failed += b5 == 0 ? 0 : 1;
        System.out.printf("%-52s actual=%-3d expected=%-3d %s%n",
                "[暴力] [] 空数组", b5, 0, b5 == 0 ? "PASS" : "FAIL");

        int b6 = brute.findMinArrowShots(new int[][]{{5, 5}, {5, 5}});
        passed += b6 == 1 ? 1 : 0;
        failed += b6 == 1 ? 0 : 1;
        System.out.printf("%-52s actual=%-3d expected=%-3d %s%n",
                "[暴力] [[5,5],[5,5]] 同点", b6, 1, b6 == 1 ? "PASS" : "FAIL");

        int b7 = brute.findMinArrowShots(new int[][]{
                {Integer.MIN_VALUE, Integer.MAX_VALUE}, {Integer.MAX_VALUE, Integer.MAX_VALUE}});
        passed += b7 == 1 ? 1 : 0;
        failed += b7 == 1 ? 0 : 1;
        System.out.printf("%-52s actual=%-3d expected=%-3d %s%n",
                "[暴力] int 极值重叠 [MIN,MAX] & [MAX,MAX]", b7, 1, b7 == 1 ? "PASS" : "FAIL");

        int b8 = brute.findMinArrowShots(new int[][]{
                {Integer.MIN_VALUE, Integer.MIN_VALUE}, {Integer.MAX_VALUE, Integer.MAX_VALUE}});
        passed += b8 == 2 ? 1 : 0;
        failed += b8 == 2 ? 0 : 1;
        System.out.printf("%-52s actual=%-3d expected=%-3d %s%n",
                "[暴力] int 极值分离远端", b8, 2, b8 == 2 ? "PASS" : "FAIL");

        int b9 = brute.findMinArrowShots(new int[][]{
                {Integer.MIN_VALUE, -1}, {-1, Integer.MAX_VALUE}});
        passed += b9 == 1 ? 1 : 0;
        failed += b9 == 1 ? 0 : 1;
        System.out.printf("%-52s actual=%-3d expected=%-3d %s%n",
                "[暴力] int 极值端点 -1 相接", b9, 1, b9 == 1 ? "PASS" : "FAIL");

        int b10 = brute.findMinArrowShots(new int[][]{
                {Integer.MIN_VALUE, 0}, {1, Integer.MAX_VALUE}});
        passed += b10 == 2 ? 1 : 0;
        failed += b10 == 2 ? 0 : 1;
        System.out.printf("%-52s actual=%-3d expected=%-3d %s%n",
                "[暴力] int 极值区间 [MIN,0] & [1,MAX]", b10, 2, b10 == 2 ? "PASS" : "FAIL");

        System.out.println(failed == 0 ? "ALL PASS (" + passed + "/" + passed + ")"
                : "FAILED: " + failed + " / " + (passed + failed) + " cases");
    }

    // 暴力解法：枚举所有气球端点作为候选箭位置，穷举覆盖全部气球的最少箭数。
    // 时间 O(2^(2n) * n) / 空间 O(n)。
    static class BruteForce {
        public int findMinArrowShots(int[][] points) {
            if (points == null || points.length == 0) {
                return 0;
            }
            int n = points.length;
            int[] candidates = new int[2 * n];
            for (int i = 0; i < n; i++) {
                candidates[2 * i] = points[i][0];
                candidates[2 * i + 1] = points[i][1];
            }
            int best = n; // 每个气球单独一箭一定能覆盖
            for (int mask = 0; mask < (1 << (2 * n)); mask++) {
                int arrows = Integer.bitCount(mask);
                if (arrows >= best) {
                    continue;
                }
                boolean allCovered = true;
                for (int i = 0; i < n && allCovered; i++) {
                    boolean covered = false;
                    for (int k = 0; k < 2 * n; k++) {
                        if ((mask & (1 << k)) != 0
                                && (long) points[i][0] <= candidates[k]
                                && candidates[k] <= (long) points[i][1]) {
                            covered = true;
                            break;
                        }
                    }
                    allCovered = covered;
                }
                if (allCovered) {
                    best = arrows;
                }
            }
            return best;
        }
    }
}
