/*
 * ============================================================
 * [必做] 0238. Product of Array Except Self
 * 难度：Medium
 * 链接：https://leetcode.com/problems/product-of-array-except-self/
 * 模块：17 高频混合
 * 题型标签：前缀/后缀 · 除自身
 * ============================================================
 *
 * 做题前先写 3 行：
 * 1) 暴力：对每个下标 i 重新遍历其余元素求积 → O(n²)；或用除法但遇 0 需特判，且题目不建议除法。
 * 2) 优化：答案 = 左前缀积 * 右后缀积；先把左前缀积写入输出数组，再从右往左用滚动后缀积相乘。
 * 3) 复杂度：时间 O(n) / 空间 O(1)（输出数组不计入额外空间）。
 *
 * 不变量：第一趟后 res[i] = nums[0] * ... * nums[i-1]；
 *        第二趟从右往左时 suffix = nums[i+1] * ... * nums[n-1]，乘完得到除自身外全部乘积。
 * 坑：不能用「总乘积 / nums[i]」，遇到 0 会错；res[0] 初始应为 1；有 0 时结果按前缀/后缀自然处理。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m17_high_frequency_mixed;

import java.util.Arrays;

public class Q01_LeetCode_0238_Product_of_Array_Except_Self {

    public static void main(String[] args) {
        Solution solution = new Solution();

        // 题面示例
        check(solution.productExceptSelf(new int[]{1, 2, 3, 4}),
                new int[]{24, 12, 8, 6}, "示例 [1,2,3,4]");
        check(solution.productExceptSelf(new int[]{-1, 1, 0, -3, 3}),
                new int[]{0, 0, 9, 0, 0}, "示例 含一个 0");

        // 边界：多个 0、负数、长度 2、长度 1
        check(solution.productExceptSelf(new int[]{0, 0}), new int[]{0, 0}, "两个 0");
        check(solution.productExceptSelf(new int[]{0, 0, 5}), new int[]{0, 0, 0}, "多个 0 + 非零");
        check(solution.productExceptSelf(new int[]{2, 3}), new int[]{3, 2}, "长度 2");
        check(solution.productExceptSelf(new int[]{5}), new int[]{1}, "长度 1");
        check(solution.productExceptSelf(new int[]{5, -3, 2}), new int[]{-6, 10, -15}, "含负数");
        check(solution.productExceptSelf(new int[]{-2, 0, -5, 0}), new int[]{0, 0, 0, 0}, "两个 0 与负数");
        check(solution.productExceptSelf(new int[]{1, 1, 1, 1}), new int[]{1, 1, 1, 1}, "全 1");

        // 暴力解法：同一批用例再跑一遍
        BruteForce brute = new BruteForce();
        check(brute.productExceptSelf(new int[]{1, 2, 3, 4}),
                new int[]{24, 12, 8, 6}, "[暴力] 示例 [1,2,3,4]");
        check(brute.productExceptSelf(new int[]{-1, 1, 0, -3, 3}),
                new int[]{0, 0, 9, 0, 0}, "[暴力] 示例 含一个 0");
        check(brute.productExceptSelf(new int[]{0, 0}), new int[]{0, 0}, "[暴力] 两个 0");
        check(brute.productExceptSelf(new int[]{0, 0, 5}), new int[]{0, 0, 0}, "[暴力] 多个 0 + 非零");
        check(brute.productExceptSelf(new int[]{2, 3}), new int[]{3, 2}, "[暴力] 长度 2");
        check(brute.productExceptSelf(new int[]{5}), new int[]{1}, "[暴力] 长度 1");
        check(brute.productExceptSelf(new int[]{5, -3, 2}), new int[]{-6, 10, -15}, "[暴力] 含负数");
        check(brute.productExceptSelf(new int[]{-2, 0, -5, 0}), new int[]{0, 0, 0, 0}, "[暴力] 两个 0 与负数");
        check(brute.productExceptSelf(new int[]{1, 1, 1, 1}), new int[]{1, 1, 1, 1}, "[暴力] 全 1");

        summary();
    }

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public int[] productExceptSelf(int[] nums) {
            int n = nums.length;
            int[] res = new int[n];

            // 第一趟：res[i] 存 nums[0..i-1] 的前缀积
            res[0] = 1;
            for (int i = 1; i < n; i++) {
                res[i] = res[i - 1] * nums[i - 1];
            }

            // 第二趟：从右往左滚动维护后缀积，与当前位置的前缀积相乘
            int suffix = 1;
            for (int i = n - 1; i >= 0; i--) {
                res[i] *= suffix;
                suffix *= nums[i];
            }
            return res;
        }
    }

    private static int passed = 0;
    private static int failed = 0;

    // 暴力解法：对每个下标 i 重新遍历其余元素求积。
    // 时间 O(n²) / 空间 O(1)（除输出数组）。
    static class BruteForce {
        public int[] productExceptSelf(int[] nums) {
            int n = nums.length;
            int[] res = new int[n];
            for (int i = 0; i < n; i++) {
                int product = 1;
                for (int j = 0; j < n; j++) {
                    if (j != i) {
                        product *= nums[j];
                    }
                }
                res[i] = product;
            }
            return res;
        }
    }

    private static void check(int[] actual, int[] expected, String label) {
        boolean ok = Arrays.equals(actual, expected);
        if (ok) passed++; else failed++;
        System.out.printf("%-28s actual=%-24s expected=%-24s %s%n",
                label, Arrays.toString(actual), Arrays.toString(expected), ok ? "PASS" : "FAIL");
    }

    private static void summary() {
        System.out.println(failed == 0 ? "ALL PASS (" + passed + " cases)"
                : "FAILURES: " + failed + " failed / " + (passed + failed) + " cases");
    }
}
