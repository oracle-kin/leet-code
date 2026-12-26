/*
 * ============================================================
 * [选做] 0643. Maximum Average Subarray I
 * 难度：Easy
 * 链接：https://leetcode.com/problems/maximum-average-subarray-i/
 * 模块：04 滑动窗口
 * 题型标签：定长窗口 · 最大平均
 * ============================================================
 *
 * 做题前先写 3 行（写在下面，不要只放在脑子里）：
 * 1) 暴力：枚举每个起点，求长度 k 子数组的和并取最大平均；
 *          时间 O(n·k) / 空间 O(1)。
 * 2) 优化：定长滑动窗口；先求前 k 个元素之和，之后每次加 nums[i] 减 nums[i-k]，
 *          维护最大窗口和，最后除以 k；时间 O(n) / 空间 O(1)。
 * 3) 复杂度：时间 O(n) / 空间 O(1)。
 *
 * 不变量：sum 始终是当前长度 k 窗口 [i - k + 1, i] 的元素和；best 是已扫描过的最大窗口和。
 * 坑：
 *  - 返回 double，必须 best / (double) k，不能整数相除；
 *  - best 初始化成第一个窗口和，数组全负时不能初始化成 0；
 *  - 用 long 存窗口和，避免大数相加溢出；
 *  - k == nums.length 时只有一个窗口。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m04_sliding_window;

public class Q07_LeetCode_0643_Maximum_Average_Subarray_I {

    public static void main(String[] args) {
        Solution solution = new Solution();

        // 题面示例
        check(solution.findMaxAverage(new int[] {1, 12, -5, -6, 50, 3}, 4), 12.75, "题面示例 1");
        check(solution.findMaxAverage(new int[] {5}, 1), 5.0, "题面示例 2");

        // 边界
        check(solution.findMaxAverage(new int[] {-1, -2, -3, -4}, 2), -1.5, "全负数");
        check(solution.findMaxAverage(new int[] {-10000, -10000}, 2), -10000.0, "极小值");
        check(solution.findMaxAverage(new int[] {0, 0, 0, 0}, 2), 0.0, "全 0");
        check(solution.findMaxAverage(new int[] {1, 2, 3, 4, 5}, 3), 4.0, "递增取末尾");
        check(solution.findMaxAverage(new int[] {1, 2, 3, 4, 5}, 5), 3.0, "k 等于长度");
        check(solution.findMaxAverage(new int[] {4, 0, 0, 3, 3}, 2), 3.0, "末尾窗口最大");
        check(solution.findMaxAverage(new int[] {-1, 1, -1, 1}, 1), 1.0, "k=1");
        check(solution.findMaxAverage(new int[] {-5, -1, -2}, 1), -1.0, "k=1 全负");
        check(solution.findMaxAverage(new int[] {10000, -10000, 10000}, 2), 0.0, "正负抵消");
        check(solution.findMaxAverage(new int[] {1, 2, 3, 4}, 4), 2.5, "整串平均");
        check(solution.findMaxAverage(new int[] {3, 3, 3, 3}, 2), 3.0, "全相同");

        // 暴力解法：同一批用例再跑一遍
        BruteForce brute = new BruteForce();
        check(brute.findMaxAverage(new int[]{1, 12, -5, -6, 50, 3}, 4), 12.75, "[暴力] 题面示例 1");
        check(brute.findMaxAverage(new int[]{5}, 1), 5.0, "[暴力] 题面示例 2");
        check(brute.findMaxAverage(new int[]{-1, -2, -3, -4}, 2), -1.5, "[暴力] 全负数");
        check(brute.findMaxAverage(new int[]{-10000, -10000}, 2), -10000.0, "[暴力] 极小值");
        check(brute.findMaxAverage(new int[]{0, 0, 0, 0}, 2), 0.0, "[暴力] 全 0");
        check(brute.findMaxAverage(new int[]{1, 2, 3, 4, 5}, 3), 4.0, "[暴力] 递增取末尾");
        check(brute.findMaxAverage(new int[]{1, 2, 3, 4, 5}, 5), 3.0, "[暴力] k 等于长度");
        check(brute.findMaxAverage(new int[]{4, 0, 0, 3, 3}, 2), 3.0, "[暴力] 末尾窗口最大");
        check(brute.findMaxAverage(new int[]{-1, 1, -1, 1}, 1), 1.0, "[暴力] k=1");
        check(brute.findMaxAverage(new int[]{-5, -1, -2}, 1), -1.0, "[暴力] k=1 全负");
        check(brute.findMaxAverage(new int[]{10000, -10000, 10000}, 2), 0.0, "[暴力] 正负抵消");
        check(brute.findMaxAverage(new int[]{1, 2, 3, 4}, 4), 2.5, "[暴力] 整串平均");
        check(brute.findMaxAverage(new int[]{3, 3, 3, 3}, 2), 3.0, "[暴力] 全相同");

        summary();
    }

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public double findMaxAverage(int[] nums, int k) {
            if (nums == null || nums.length == 0 || k <= 0 || k > nums.length) {
                return 0.0;
            }
            long sum = 0;
            for (int i = 0; i < k; i++) {
                sum += nums[i];
            }
            long best = sum;

            for (int i = k; i < nums.length; i++) {
                sum += nums[i] - nums[i - k]; // 滑出 i-k，滑入 i
                best = Math.max(best, sum);
            }
            return best / (double) k;
        }
    }

    private static int passed = 0;
    private static int failed = 0;

    // 暴力解法：枚举每个起点，求长度 k 子数组的和并取最大平均。
    // 时间 O(n·k) / 空间 O(1)。
    static class BruteForce {
        public double findMaxAverage(int[] nums, int k) {
            if (nums == null || nums.length == 0 || k <= 0 || k > nums.length) {
                return 0.0;
            }
            long best = Long.MIN_VALUE;
            for (int start = 0; start + k <= nums.length; start++) {
                long sum = 0;
                for (int i = start; i < start + k; i++) {
                    sum += nums[i];
                }
                best = Math.max(best, sum);
            }
            return best / (double) k;
        }
    }

    private static void check(double actual, double expected, String label) {
        boolean ok = Math.abs(actual - expected) < 1e-5;
        System.out.printf("%-22s actual=%-12.5f expected=%-12.5f %s%n",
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
