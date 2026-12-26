/*
 * ============================================================
 * [必做] 0322. Coin Change
 * 难度：Medium
 * 链接：https://leetcode.com/problems/coin-change/
 * 模块：13 动态规划一
 * 题型标签：完全背包 · 零钱
 * ============================================================
 *
 * 做题前先写 3 行（写在下面，不要只放在脑子里）：
 * 1) 暴力：递归枚举每种硬币用多少枚，指数级
 * 2) 优化：完全背包；dp[i] = 凑出金额 i 的最少硬币数，dp[i] = min(dp[i-coin] + 1)
 * 3) 复杂度：时间 O(amount * n) / 空间 O(amount)
 *
 * 不变量：dp[i] 表示凑出金额 i 的最少硬币数；INF = amount + 1（合法答案最多 amount 枚）。
 * 边界/坑：amount=0 返回 0；凑不出返回 -1；dp[i-coin] 为 INF 时加 1 不会误判成更优。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m13_dynamic_programming_1;

import java.util.Arrays;

public class Q04_LeetCode_0322_Coin_Change {

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public int coinChange(int[] coins, int amount) {
            if (amount < 0) {
                return -1;
            }
            if (amount == 0) {
                return 0;
            }
            // 合法答案最多 amount 枚（全用 1），所以 amount+1 可安全表示“不可达”
            int inf = amount + 1;
            int[] dp = new int[amount + 1];
            Arrays.fill(dp, inf);
            dp[0] = 0;
            for (int i = 1; i <= amount; i++) {
                for (int coin : coins) {
                    if (coin > 0 && coin <= i) {
                        dp[i] = Math.min(dp[i], dp[i - coin] + 1);
                    }
                }
            }
            return dp[amount] == inf ? -1 : dp[amount];
        }
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        check("示例1 [1,2,5], 11", s.coinChange(new int[]{1, 2, 5}, 11), 3);
        check("示例2 [2], 3", s.coinChange(new int[]{2}, 3), -1);
        check("示例3 [186,419,83,408], 6249",
                s.coinChange(new int[]{186, 419, 83, 408}, 6249), 20);
        check("amount=0 且有硬币", s.coinChange(new int[]{1, 2, 5}, 0), 0);
        check("amount=0 且无硬币", s.coinChange(new int[]{}, 0), 0);
        check("无法凑出 [3,7], 5", s.coinChange(new int[]{3, 7}, 5), -1);
        check("[2,5,10], 0", s.coinChange(new int[]{2, 5, 10}, 0), 0);
        check("[1], 10000 最大金额", s.coinChange(new int[]{1}, 10000), 10000);
        check("[2], 10000 最大金额", s.coinChange(new int[]{2}, 10000), 5000);

        // 暴力解法：只跑小规模用例（amount=6249/10000 时递归枚举不可行）
        BruteForce brute = new BruteForce();
        check("[暴力] 示例1 [1,2,5], 11", brute.coinChange(new int[]{1, 2, 5}, 11), 3);
        check("[暴力] 示例2 [2], 3", brute.coinChange(new int[]{2}, 3), -1);
        check("[暴力] amount=0 且有硬币", brute.coinChange(new int[]{1, 2, 5}, 0), 0);
        check("[暴力] amount=0 且无硬币", brute.coinChange(new int[]{}, 0), 0);
        check("[暴力] 无法凑出 [3,7], 5", brute.coinChange(new int[]{3, 7}, 5), -1);
        check("[暴力] [2,5,10], 0", brute.coinChange(new int[]{2, 5, 10}, 0), 0);
        printSummary();
    }

    // 暴力解法：递归枚举每种硬币用 0..k 枚，取硬币数最少且能凑出 amount 的方案。
    // 时间指数级 / 空间 O(n)（递归栈）。
    static class BruteForce {
        private static final int INF = Integer.MAX_VALUE / 2;

        public int coinChange(int[] coins, int amount) {
            if (amount < 0) {
                return -1;
            }
            int res = dfs(coins, 0, amount);
            return res >= INF ? -1 : res;
        }

        private int dfs(int[] coins, int idx, int remaining) {
            if (remaining == 0) {
                return 0;
            }
            if (idx == coins.length) {
                return INF;
            }
            int coin = coins[idx];
            if (coin <= 0) {
                return dfs(coins, idx + 1, remaining);
            }
            int best = INF;
            for (int use = 0; (long) use * coin <= remaining; use++) {
                int rest = dfs(coins, idx + 1, remaining - use * coin);
                if (rest < INF) {
                    best = Math.min(best, use + rest);
                }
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
