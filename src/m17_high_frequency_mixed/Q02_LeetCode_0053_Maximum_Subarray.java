/*
 * ============================================================
 * [必做] 0053. Maximum Subarray
 * 难度：Medium
 * 链接：https://leetcode.com/problems/maximum-subarray/
 * 模块：17 高频混合
 * 题型标签：Kadane · 最大子数组
 * ============================================================
 *
 * 做题前先写 3 行：
 * 1) 暴力：枚举左右端点，用前缀和/累加求每段和 → O(n²)。
 * 2) 优化：Kadane：以 nums[i] 结尾的最大子数组和 = max(nums[i], 前一项结尾的最大和 + nums[i])；
 *          全程记录最大值。若前面贡献为负，不如从当前元素重新开始。
 * 3) 复杂度：时间 O(n) / 空间 O(1)。
 *
 * 不变量：cur 始终等于「以当前元素结尾」的最大子数组和；best 是已扫描前缀的全局最大和。
 * 坑：全负数时答案是最小的那个负数，不能用 best=0 初始化；单元素直接是其本身。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m17_high_frequency_mixed;

public class Q02_LeetCode_0053_Maximum_Subarray {

    public static void main(String[] args) {
        Solution solution = new Solution();

        // 题面示例
        check(solution.maxSubArray(new int[]{-2, 1, -3, 4, -1, 2, 1, -5, 4}), 6, "示例 [..,4,-1,2,1,..]");
        check(solution.maxSubArray(new int[]{1}), 1, "示例 单元素 [1]");
        check(solution.maxSubArray(new int[]{5, 4, -1, 7, 8}), 23, "示例 [5,4,-1,7,8]");

        // 边界：全负数、全 0、单负数、答案跨越中间负段
        check(solution.maxSubArray(new int[]{-3, -1, -2}), -1, "全负数取最大 -1");
        check(solution.maxSubArray(new int[]{-2, -1}), -1, "全负数 [-2,-1]");
        check(solution.maxSubArray(new int[]{-5}), -5, "单负数 [-5]");
        check(solution.maxSubArray(new int[]{0}), 0, "单 0");
        check(solution.maxSubArray(new int[]{-1, 0, -2}), 0, "含 0 全负数");
        check(solution.maxSubArray(new int[]{2, -1, 2}), 3, "跨越中间负值");
        check(solution.maxSubArray(new int[]{-2, 3, -1, 2, -5}), 4, "局部最优 [3,-1,2]");
        check(solution.maxSubArray(new int[]{Integer.MIN_VALUE / 2, -1}), -1, "大负数与 -1 取 -1");

        // 暴力解法：同一批用例再跑一遍
        BruteForce brute = new BruteForce();
        check(brute.maxSubArray(new int[]{-2, 1, -3, 4, -1, 2, 1, -5, 4}), 6, "[暴力] 示例 [..,4,-1,2,1,..]");
        check(brute.maxSubArray(new int[]{1}), 1, "[暴力] 示例 单元素 [1]");
        check(brute.maxSubArray(new int[]{5, 4, -1, 7, 8}), 23, "[暴力] 示例 [5,4,-1,7,8]");
        check(brute.maxSubArray(new int[]{-3, -1, -2}), -1, "[暴力] 全负数取最大 -1");
        check(brute.maxSubArray(new int[]{-2, -1}), -1, "[暴力] 全负数 [-2,-1]");
        check(brute.maxSubArray(new int[]{-5}), -5, "[暴力] 单负数 [-5]");
        check(brute.maxSubArray(new int[]{0}), 0, "[暴力] 单 0");
        check(brute.maxSubArray(new int[]{-1, 0, -2}), 0, "[暴力] 含 0 全负数");
        check(brute.maxSubArray(new int[]{2, -1, 2}), 3, "[暴力] 跨越中间负值");
        check(brute.maxSubArray(new int[]{-2, 3, -1, 2, -5}), 4, "[暴力] 局部最优 [3,-1,2]");
        check(brute.maxSubArray(new int[]{Integer.MIN_VALUE / 2, -1}), -1, "[暴力] 大负数与 -1 取 -1");

        summary();
    }

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public int maxSubArray(int[] nums) {
            // 从第一个元素开始，避免全负数时错误返回 0
            int cur = nums[0];
            int best = nums[0];
            for (int i = 1; i < nums.length; i++) {
                // 要么接在前面最优后缀后，要么从当前元素重新开始
                cur = Math.max(nums[i], cur + nums[i]);
                best = Math.max(best, cur);
            }
            return best;
        }
    }

    private static int passed = 0;
    private static int failed = 0;

    // 暴力解法：枚举所有左右端点，累加求每段子数组和并取最大。
    // 时间 O(n²) / 空间 O(1)。
    static class BruteForce {
        public int maxSubArray(int[] nums) {
            int best = Integer.MIN_VALUE;
            for (int i = 0; i < nums.length; i++) {
                int sum = 0;
                for (int j = i; j < nums.length; j++) {
                    sum += nums[j];
                    best = Math.max(best, sum);
                }
            }
            return best;
        }
    }

    private static void check(int actual, int expected, String label) {
        boolean ok = actual == expected;
        if (ok) passed++; else failed++;
        System.out.printf("%-36s actual=%-6d expected=%-6d %s%n",
                label, actual, expected, ok ? "PASS" : "FAIL");
    }

    private static void summary() {
        System.out.println(failed == 0 ? "ALL PASS (" + passed + " cases)"
                : "FAILURES: " + failed + " failed / " + (passed + failed) + " cases");
    }
}
