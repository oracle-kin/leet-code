/*
 * ============================================================
 * [必做] 0300. Longest Increasing Subsequence
 * 难度：Medium
 * 链接：https://leetcode.com/problems/longest-increasing-subsequence/
 * 模块：13 动态规划一
 * 题型标签：LIS · DP/二分
 * ============================================================
 *
 * 做题前先写 3 行（写在下面，不要只放在脑子里）：
 * 1) 暴力：枚举所有子序列比较，O(2^n)；或对每个 i 向前找 dp，O(n^2)
 * 2) 优化：贪心 + 二分维护 tails：tails[k] 是长度 k+1 的递增子序列的最小结尾；用 lower_bound 更新
 * 3) 复杂度：时间 O(n log n) / 空间 O(n)
 *
 * 不变量：tails[0..size) 严格递增，记录各长度 LIS 的最小可能结尾；替换只让未来更易接上，不改变长度。
 * 边界/坑：空数组返回 0；严格递增用 lower_bound（第一个 >= x），非递减才用 upper_bound；重复元素不增加长度。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m13_dynamic_programming_1;

public class Q07_LeetCode_0300_Longest_Increasing_Subsequence {

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public int lengthOfLIS(int[] nums) {
            if (nums == null || nums.length == 0) {
                return 0;
            }
            int[] tails = new int[nums.length];
            int size = 0;
            for (int x : nums) {
                // 二分找第一个 >= x 的位置（lower_bound），保证严格递增
                int left = 0;
                int right = size;
                while (left < right) {
                    int mid = left + (right - left) / 2;
                    if (tails[mid] < x) {
                        left = mid + 1;
                    } else {
                        right = mid;
                    }
                }
                tails[left] = x;
                if (left == size) {
                    size++;
                }
            }
            return size;
        }
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        check("示例1 [10,9,2,5,3,7,101,18]",
                s.lengthOfLIS(new int[]{10, 9, 2, 5, 3, 7, 101, 18}), 4);
        check("示例2 [0,1,0,3,2,3]", s.lengthOfLIS(new int[]{0, 1, 0, 3, 2, 3}), 4);
        check("全相同 [7,7,7,7]", s.lengthOfLIS(new int[]{7, 7, 7, 7}), 1);
        check("空数组", s.lengthOfLIS(new int[]{}), 0);
        check("单元素 [1]", s.lengthOfLIS(new int[]{1}), 1);
        check("全负递增 [-5,-3,-1,0]", s.lengthOfLIS(new int[]{-5, -3, -1, 0}), 4);
        check("严格递减 [5,4,3,2,1]", s.lengthOfLIS(new int[]{5, 4, 3, 2, 1}), 1);
        check("经典 [1,3,6,7,9,4,10,5,6]",
                s.lengthOfLIS(new int[]{1, 3, 6, 7, 9, 4, 10, 5, 6}), 6);
        int[] inc = new int[2500];
        for (int i = 0; i < inc.length; i++) {
            inc[i] = i - 1000;
        }
        check("2500 严格递增边界", s.lengthOfLIS(inc), 2500);

        // 暴力解法：同一批用例再跑一遍
        BruteForce brute = new BruteForce();
        check("[暴力] 示例1 [10,9,2,5,3,7,101,18]",
                brute.lengthOfLIS(new int[]{10, 9, 2, 5, 3, 7, 101, 18}), 4);
        check("[暴力] 示例2 [0,1,0,3,2,3]", brute.lengthOfLIS(new int[]{0, 1, 0, 3, 2, 3}), 4);
        check("[暴力] 全相同 [7,7,7,7]", brute.lengthOfLIS(new int[]{7, 7, 7, 7}), 1);
        check("[暴力] 空数组", brute.lengthOfLIS(new int[]{}), 0);
        check("[暴力] 单元素 [1]", brute.lengthOfLIS(new int[]{1}), 1);
        check("[暴力] 全负递增 [-5,-3,-1,0]", brute.lengthOfLIS(new int[]{-5, -3, -1, 0}), 4);
        check("[暴力] 严格递减 [5,4,3,2,1]", brute.lengthOfLIS(new int[]{5, 4, 3, 2, 1}), 1);
        check("[暴力] 经典 [1,3,6,7,9,4,10,5,6]",
                brute.lengthOfLIS(new int[]{1, 3, 6, 7, 9, 4, 10, 5, 6}), 6);
        int[] incBrute = new int[2500];
        for (int i = 0; i < incBrute.length; i++) {
            incBrute[i] = i - 1000;
        }
        check("[暴力] 2500 严格递增边界", brute.lengthOfLIS(incBrute), 2500);
        printSummary();
    }

    // 暴力解法：O(n²) DP，对每个 i 向前扫描所有 j < i 找可接上的最长递增子序列。
    // 说明：枚举所有子序列 O(2^n) 在 n=2500 用例下不可行，故用头部描述中的 O(n²) 暴力 DP。
    // 时间 O(n²) / 空间 O(n)。
    static class BruteForce {
        public int lengthOfLIS(int[] nums) {
            if (nums == null || nums.length == 0) {
                return 0;
            }
            int n = nums.length;
            int[] dp = new int[n];
            int best = 1;
            for (int i = 0; i < n; i++) {
                dp[i] = 1;
                for (int j = 0; j < i; j++) {
                    if (nums[j] < nums[i]) {
                        dp[i] = Math.max(dp[i], dp[j] + 1);
                    }
                }
                best = Math.max(best, dp[i]);
            }
            return best;
        }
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
