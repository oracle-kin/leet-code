/*
 * ============================================================
 * [必做] 0084. Largest Rectangle in Histogram
 * 难度：Hard
 * 链接：https://leetcode.com/problems/largest-rectangle-in-histogram/
 * 模块：18 经典hard
 * 题型标签：单调栈 · 柱状图
 * ============================================================
 *
 * 做题前先写 3 行（写在下面，不要只放在脑子里）：
 * 1) 暴力：枚举每个柱子作为矩形最小高度，向左右扩展到第一个更矮的柱子；
 *    时间 O(n²) / 空间 O(1)。
 * 2) 优化：单调递增栈存下标；遇到比栈顶矮的柱子时弹出栈顶，栈顶高度就是矩形高，
 *    左边界为弹栈后新栈顶 + 1，右边界为当前 i - 1；末尾用高度 0 哨兵清空栈。
 * 3) 复杂度：时间 O(n) / 空间 O(n)
 *
 * 不变量：栈内下标对应高度严格递增；栈顶元素左侧区间内没有比它更矮的柱子。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m18_classic_hard;

public class Q03_LeetCode_0084_Largest_Rectangle_in_Histogram {

    public static void main(String[] args) {
        Solution solution = new Solution();
        BruteForce brute = new BruteForce();
        int passed = 0, failed = 0;

        // 题面示例
        if (check(solution.largestRectangleArea(new int[]{2, 1, 5, 6, 2, 3}),
                10, "[2,1,5,6,2,3]")) passed++; else failed++;
        if (check(solution.largestRectangleArea(new int[]{2, 4}),
                4, "[2,4]")) passed++; else failed++;

        // 边界：空、全 0、单柱、等高、递增、递减、含 0
        if (check(solution.largestRectangleArea(new int[]{}), 0, "[] 空数组")) passed++; else failed++;
        if (check(solution.largestRectangleArea(new int[]{0}), 0, "[0] 单柱 0")) passed++; else failed++;
        if (check(solution.largestRectangleArea(new int[]{5}), 5, "[5] 单柱")) passed++; else failed++;
        if (check(solution.largestRectangleArea(new int[]{0, 0, 0}), 0, "[0,0,0] 全 0")) passed++; else failed++;
        if (check(solution.largestRectangleArea(new int[]{2, 2, 2}), 6, "[2,2,2] 等高")) passed++; else failed++;
        if (check(solution.largestRectangleArea(new int[]{1, 2, 3, 4, 5}),
                9, "[1,2,3,4,5] 递增")) passed++; else failed++;
        if (check(solution.largestRectangleArea(new int[]{5, 4, 3, 2, 1}),
                9, "[5,4,3,2,1] 递减")) passed++; else failed++;
        if (check(solution.largestRectangleArea(new int[]{6, 2, 5, 4, 5, 1, 6}),
                12, "[6,2,5,4,5,1,6] 含小柱")) passed++; else failed++;
        if (check(solution.largestRectangleArea(new int[]{2, 1, 2}),
                3, "[2,1,2] 中间夹 1")) passed++; else failed++;

        // 暴力解法：同一批用例再跑一遍
        if (check(brute.largestRectangleArea(new int[]{2, 1, 5, 6, 2, 3}),
                10, "[暴力] [2,1,5,6,2,3]")) passed++;
        else failed++;
        if (check(brute.largestRectangleArea(new int[]{2, 4}),
                4, "[暴力] [2,4]")) passed++;
        else failed++;
        if (check(brute.largestRectangleArea(new int[]{}), 0, "[暴力] [] 空数组")) passed++;
        else failed++;
        if (check(brute.largestRectangleArea(new int[]{0}), 0, "[暴力] [0] 单柱 0")) passed++;
        else failed++;
        if (check(brute.largestRectangleArea(new int[]{5}), 5, "[暴力] [5] 单柱")) passed++;
        else failed++;
        if (check(brute.largestRectangleArea(new int[]{0, 0, 0}), 0, "[暴力] [0,0,0] 全 0")) passed++;
        else failed++;
        if (check(brute.largestRectangleArea(new int[]{2, 2, 2}), 6, "[暴力] [2,2,2] 等高")) passed++;
        else failed++;
        if (check(brute.largestRectangleArea(new int[]{1, 2, 3, 4, 5}),
                9, "[暴力] [1,2,3,4,5] 递增")) passed++;
        else failed++;
        if (check(brute.largestRectangleArea(new int[]{5, 4, 3, 2, 1}),
                9, "[暴力] [5,4,3,2,1] 递减")) passed++;
        else failed++;
        if (check(brute.largestRectangleArea(new int[]{6, 2, 5, 4, 5, 1, 6}),
                12, "[暴力] [6,2,5,4,5,1,6] 含小柱")) passed++;
        else failed++;
        if (check(brute.largestRectangleArea(new int[]{2, 1, 2}),
                3, "[暴力] [2,1,2] 中间夹 1")) passed++;
        else failed++;

        System.out.println(failed == 0 ? "ALL PASS (" + passed + "/" + passed + ")"
                : "FAILED: " + failed + " / " + (passed + failed) + " cases");
    }

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public int largestRectangleArea(int[] heights) {
            int n = heights.length;
            if (n == 0) {
                return 0;
            }
            int[] stack = new int[n + 1]; // 存下标，手动栈避免 Integer 装箱
            int top = -1;
            int maxArea = 0;
            // i == n 时用 cur = 0 作为哨兵，弹出栈内所有正高度柱子
            for (int i = 0; i <= n; i++) {
                int cur = (i == n) ? 0 : heights[i];
                while (top >= 0 && heights[stack[top]] > cur) {
                    int h = heights[stack[top--]];
                    // 弹栈后栈顶是左侧第一个更矮柱子的下标
                    int left = (top < 0) ? 0 : stack[top] + 1;
                    maxArea = Math.max(maxArea, h * (i - left));
                }
                // 哨兵不压栈，防止后续访问 heights[n] 越界
                if (i < n) {
                    stack[++top] = i;
                }
            }
            return maxArea;
        }
    }

    // 暴力解法：枚举所有区间 [i, j]，区间内最小高度乘以宽度即为该区间最大矩形面积。
    // 时间 O(n²) / 空间 O(1)。
    static class BruteForce {
        public int largestRectangleArea(int[] heights) {
            if (heights == null || heights.length == 0) {
                return 0;
            }
            int maxArea = 0;
            for (int i = 0; i < heights.length; i++) {
                int minHeight = heights[i];
                for (int j = i; j < heights.length; j++) {
                    minHeight = Math.min(minHeight, heights[j]);
                    maxArea = Math.max(maxArea, minHeight * (j - i + 1));
                }
            }
            return maxArea;
        }
    }

    private static boolean check(int actual, int expected, String label) {
        boolean ok = actual == expected;
        System.out.printf("%-28s actual=%-3d expected=%-3d %s%n",
                label, actual, expected, ok ? "PASS" : "FAIL");
        return ok;
    }
}
