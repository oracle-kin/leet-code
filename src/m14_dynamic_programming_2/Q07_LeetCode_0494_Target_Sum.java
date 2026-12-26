/*
 * ============================================================
 * [必做] 0494. Target Sum
 * 难度：Medium
 * 链接：https://leetcode.com/problems/target-sum/
 * 模块：14 动态规划二
 * 题型标签：0-1 背包 · 目标和
 * ============================================================
 *
 * 做题前先写 3 行（写在下面，不要只放在脑子里）：
 * 1) 暴力：dfs 每个数前加 +/-，2^n
 * 2) 优化：设加号集合和为 P、减号集合和为 N：P+N=sum，P-N=target → P=(sum+target)/2，转为 0-1 子集和计数（倒序一维）
 * 3) 复杂度：时间 O(n * P) / 空间 O(P)，P=(sum+target)/2
 *
 * 不变量：dp[j] = 选出若干数使其和为 j 的方案数；倒序保证每个数只用一次。
 * 边界/坑：|target|>sum 或 sum+target 为奇数返回 0；num=0 时倒序 dp[j]+=dp[j] 自动翻倍（+0/-0 两种）。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m14_dynamic_programming_2;

public class Q07_LeetCode_0494_Target_Sum {

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public int findTargetSumWays(int[] nums, int target) {
            long sum = 0;
            for (int x : nums) {
                sum += x;
            }
            // |target| 超过总和，或 (sum+target) 不是偶数：无解
            if (Math.abs((long) target) > sum || ((sum + target) & 1L) != 0) {
                return 0;
            }
            int p = (int) ((sum + target) / 2);
            int[] dp = new int[p + 1];
            dp[0] = 1;
            for (int x : nums) {
                // 倒序：0-1 背包；x=0 时 dp[j] += dp[j] 会正确翻倍
                for (int j = p; j >= x; j--) {
                    dp[j] += dp[j - x];
                }
            }
            return dp[p];
        }
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        check("示例1 [1,1,1,1,1], 3", s.findTargetSumWays(new int[]{1, 1, 1, 1, 1}, 3), 5);
        check("示例2 [1], 1", s.findTargetSumWays(new int[]{1}, 1), 1);
        check("[1], 2 超出总和", s.findTargetSumWays(new int[]{1}, 2), 0);
        check("[1], -1", s.findTargetSumWays(new int[]{1}, -1), 1);
        check("全零 [0,0,0,0], 0", s.findTargetSumWays(new int[]{0, 0, 0, 0}, 0), 16);
        check("[0], 1", s.findTargetSumWays(new int[]{0}, 1), 0);
        check("[1,1], 0", s.findTargetSumWays(new int[]{1, 1}, 0), 2);
        check("[1,2,3], 0", s.findTargetSumWays(new int[]{1, 2, 3}, 0), 2);
        check("[1,2,3,4,5], 3", s.findTargetSumWays(new int[]{1, 2, 3, 4, 5}, 3), 3);
        check("[5,5], 0", s.findTargetSumWays(new int[]{5, 5}, 0), 2);
        check("奇数差异 [2,2], 1", s.findTargetSumWays(new int[]{2, 2}, 1), 0);
        check("20 个 1, 0", s.findTargetSumWays(repeat(20, 1), 0), 184756);
        check("20 个 1000, 20000 边界", s.findTargetSumWays(repeat(20, 1000), 20000), 1);

        // 暴力解法：同一批用例再跑一遍
        BruteForce brute = new BruteForce();
        check("[暴力] 示例1 [1,1,1,1,1], 3", brute.findTargetSumWays(new int[]{1, 1, 1, 1, 1}, 3), 5);
        check("[暴力] 示例2 [1], 1", brute.findTargetSumWays(new int[]{1}, 1), 1);
        check("[暴力] [1], 2 超出总和", brute.findTargetSumWays(new int[]{1}, 2), 0);
        check("[暴力] [1], -1", brute.findTargetSumWays(new int[]{1}, -1), 1);
        check("[暴力] 全零 [0,0,0,0], 0", brute.findTargetSumWays(new int[]{0, 0, 0, 0}, 0), 16);
        check("[暴力] [0], 1", brute.findTargetSumWays(new int[]{0}, 1), 0);
        check("[暴力] [1,1], 0", brute.findTargetSumWays(new int[]{1, 1}, 0), 2);
        check("[暴力] [1,2,3], 0", brute.findTargetSumWays(new int[]{1, 2, 3}, 0), 2);
        check("[暴力] [1,2,3,4,5], 3", brute.findTargetSumWays(new int[]{1, 2, 3, 4, 5}, 3), 3);
        check("[暴力] [5,5], 0", brute.findTargetSumWays(new int[]{5, 5}, 0), 2);
        check("[暴力] 奇数差异 [2,2], 1", brute.findTargetSumWays(new int[]{2, 2}, 1), 0);
        check("[暴力] 20 个 1, 0", brute.findTargetSumWays(repeat(20, 1), 0), 184756);
        check("[暴力] 20 个 1000, 20000 边界", brute.findTargetSumWays(repeat(20, 1000), 20000), 1);
        printSummary();
    }

    // 暴力解法：dfs 枚举每个数前加 + 或 -，统计和等于 target 的方案数。
    // 时间 O(2^n) / 空间 O(n)（递归栈）。
    static class BruteForce {
        public int findTargetSumWays(int[] nums, int target) {
            return dfs(nums, 0, 0L, target);
        }

        private int dfs(int[] nums, int idx, long sum, int target) {
            if (idx == nums.length) {
                return sum == target ? 1 : 0;
            }
            return dfs(nums, idx + 1, sum + nums[idx], target)
                    + dfs(nums, idx + 1, sum - nums[idx], target);
        }
    }

    private static int[] repeat(int n, int value) {
        int[] a = new int[n];
        java.util.Arrays.fill(a, value);
        return a;
    }

    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, int actual, int expected) {
        boolean ok = actual == expected;
        if (ok) {
            passed++;
        } else {
            failed++;
        }
        System.out.println((ok ? "PASS" : "FAIL") + " | " + name + " | actual=" + actual
                + (ok ? "" : " expected=" + expected));
    }

    private static void printSummary() {
        System.out.println("SUMMARY: " + (failed == 0 ? "ALL PASS" : failed + " FAILED")
                + " (" + passed + "/" + (passed + failed) + ")");
        if (failed > 0) {
            System.exit(1);
        }
    }
}
