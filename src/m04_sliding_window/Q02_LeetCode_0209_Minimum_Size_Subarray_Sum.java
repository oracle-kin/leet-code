/*
 * ============================================================
 * [必做] 0209. Minimum Size Subarray Sum
 * 难度：Medium
 * 链接：https://leetcode.com/problems/minimum-size-subarray-sum/
 * 模块：04 滑动窗口
 * 题型标签：变长窗口 · 最短和
 * ============================================================
 *
 * 做题前先写 3 行（写在下面，不要只放在脑子里）：
 * 1) 暴力：枚举左端点 left，向右累加直到窗口和 >= target，记录最短长度；
 *          时间 O(n²) / 空间 O(1)。
 * 2) 优化：元素均为正数，窗口和随右扩递增、随左缩递减；
 *          右指针扩张累加，一旦 sum >= target 就收缩左指针并更新最短长度；
 *          时间 O(n) / 空间 O(1)。
 * 3) 复杂度：时间 O(n)（每个元素最多进入/离开窗口一次）/ 空间 O(1)。
 *
 * 不变量：sum 始终等于窗口 [left, right] 的元素和；内层 while 每次收缩前都有 sum >= target。
 * 坑：
 *  - 收缩用 while 而不是 if：可能连续多个左端点都满足 sum >= target，需要取最短；
 *  - 找不到返回 0，不要返回 Integer.MAX_VALUE；
 *  - 题目保证 nums[i] > 0，这是滑动窗口单调性的前提；
 *  - 空数组直接返回 0；整个数组和都不够时返回 0。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m04_sliding_window;

public class Q02_LeetCode_0209_Minimum_Size_Subarray_Sum {

    public static void main(String[] args) {
        Solution solution = new Solution();

        // 题面示例
        check(solution.minSubarrayLen(7, new int[] {2, 3, 1, 2, 4, 3}), 2, "题面示例 1");
        check(solution.minSubarrayLen(4, new int[] {1, 4, 4}), 1, "题面示例 2");
        check(solution.minSubarrayLen(11, new int[] {1, 1, 1, 1, 1, 1, 1, 1}), 0, "题面示例 3");
        check(solution.minSubarrayLen(15, new int[] {5, 1, 3, 5, 10, 7, 4, 9, 2, 8}), 2, "题面示例 4");

        // 边界
        check(solution.minSubarrayLen(1, new int[] {1}), 1, "单元素命中");
        check(solution.minSubarrayLen(2, new int[] {1}), 0, "单元素不足");
        check(solution.minSubarrayLen(1, new int[] {}), 0, "空数组");
        check(solution.minSubarrayLen(15, new int[] {1, 2, 3, 4, 5}), 5, "整个数组");
        check(solution.minSubarrayLen(1, new int[] {1, 2, 3, 4, 5}), 1, "最短为 1");
        check(solution.minSubarrayLen(6, new int[] {1, 2, 3, 4, 5}), 2, "中间窗口更短");
        check(solution.minSubarrayLen(100, new int[] {1, 2, 3}), 0, "总和不足");
        check(solution.minSubarrayLen(5, new int[] {2, 2, 2, 2}), 3, "多个窗口取最短");
        check(solution.minSubarrayLen(11, new int[] {1, 2, 3, 4, 5}), 3, "子数组 3+4+5");

        // 暴力解法：同一批用例再跑一遍
        BruteForce brute = new BruteForce();
        check(brute.minSubarrayLen(7, new int[]{2, 3, 1, 2, 4, 3}), 2, "[暴力] 题面示例 1");
        check(brute.minSubarrayLen(4, new int[]{1, 4, 4}), 1, "[暴力] 题面示例 2");
        check(brute.minSubarrayLen(11, new int[]{1, 1, 1, 1, 1, 1, 1, 1}), 0, "[暴力] 题面示例 3");
        check(brute.minSubarrayLen(15, new int[]{5, 1, 3, 5, 10, 7, 4, 9, 2, 8}), 2, "[暴力] 题面示例 4");
        check(brute.minSubarrayLen(1, new int[]{1}), 1, "[暴力] 单元素命中");
        check(brute.minSubarrayLen(2, new int[]{1}), 0, "[暴力] 单元素不足");
        check(brute.minSubarrayLen(1, new int[]{}), 0, "[暴力] 空数组");
        check(brute.minSubarrayLen(15, new int[]{1, 2, 3, 4, 5}), 5, "[暴力] 整个数组");
        check(brute.minSubarrayLen(1, new int[]{1, 2, 3, 4, 5}), 1, "[暴力] 最短为 1");
        check(brute.minSubarrayLen(6, new int[]{1, 2, 3, 4, 5}), 2, "[暴力] 中间窗口更短");
        check(brute.minSubarrayLen(100, new int[]{1, 2, 3}), 0, "[暴力] 总和不足");
        check(brute.minSubarrayLen(5, new int[]{2, 2, 2, 2}), 3, "[暴力] 多个窗口取最短");
        check(brute.minSubarrayLen(11, new int[]{1, 2, 3, 4, 5}), 3, "[暴力] 子数组 3+4+5");

        summary();
    }

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public int minSubarrayLen(int target, int[] nums) {
            if (nums == null || nums.length == 0) {
                return 0;
            }
            int left = 0;
            int sum = 0;
            int best = Integer.MAX_VALUE;

            for (int right = 0; right < nums.length; right++) {
                sum += nums[right];
                // 和达标后尽量收缩左边界，尝试更短窗口
                while (sum >= target) {
                    best = Math.min(best, right - left + 1);
                    sum -= nums[left];
                    left++;
                }
            }
            return best == Integer.MAX_VALUE ? 0 : best;
        }
    }

    private static int passed = 0;
    private static int failed = 0;

    // 暴力解法：枚举每个左端点，向右累加直到窗口和 >= target，记录最短长度。
    // 时间 O(n²) / 空间 O(1)。
    static class BruteForce {
        public int minSubarrayLen(int target, int[] nums) {
            if (nums == null || nums.length == 0) {
                return 0;
            }
            int best = Integer.MAX_VALUE;
            for (int left = 0; left < nums.length; left++) {
                int sum = 0;
                for (int right = left; right < nums.length; right++) {
                    sum += nums[right];
                    if (sum >= target) {
                        best = Math.min(best, right - left + 1);
                        break;
                    }
                }
            }
            return best == Integer.MAX_VALUE ? 0 : best;
        }
    }

    private static void check(int actual, int expected, String label) {
        boolean ok = actual == expected;
        System.out.printf("%-24s actual=%-6d expected=%-6d %s%n",
                label, actual, expected, ok ? "PASS" : "FAIL");
        if (ok) {
            passed++;
        } else {
            failed++;
        }
    }

    private static void summary() {
        System.out.println(failed == 0
                ? "ALL PASS (" + passed + " cases)"
                : "FAILED " + failed + " / " + (passed + failed) + " cases");
    }
}
