/*
 * ============================================================
 * [必做] 0518. Coin Change II
 * 难度：Medium
 * 链接：https://leetcode.com/problems/coin-change-ii/
 * 模块：14 动态规划二
 * 题型标签：完全背包 · 组合数
 * ============================================================
 *
 * 做题前先写 3 行（写在下面，不要只放在脑子里）：
 * 1) 暴力：dfs 枚举每种硬币用多少枚，指数级
 * 2) 优化：完全背包求组合数；硬币在外层、金额在内层正序，保证每种组合只按硬币顺序计一次
 * 3) 复杂度：时间 O(amount * n) / 空间 O(amount)
 *
 * 不变量：dp[j] = 用已处理过的硬币凑出金额 j 的组合数；正序遍历允许同一硬币重复使用。
 * 边界/坑：amount=0 返回 1（空组合）；无硬币且 amount>0 返回 0；硬币在外层避免排列重复计数。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m14_dynamic_programming_2;

public class Q06_LeetCode_0518_Coin_Change_II {

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public int change(int amount, int[] coins) {
            if (amount < 0) {
                return 0;
            }
            int[] dp = new int[amount + 1];
            dp[0] = 1; // 凑出 0 只有“什么都不选”这一种组合
            if (coins == null) {
                return dp[amount];
            }
            for (int coin : coins) {
                if (coin <= 0) {
                    continue;
                }
                // 硬币外层 + 金额正序：同一硬币可重复使用，但不产生顺序不同的重复组合
                for (int j = coin; j <= amount; j++) {
                    dp[j] += dp[j - coin];
                }
            }
            return dp[amount];
        }
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        check("示例1 amount=5, [1,2,5]", s.change(5, new int[]{1, 2, 5}), 4);
        check("示例2 amount=3, [2]", s.change(3, new int[]{2}), 0);
        check("示例3 amount=10, [10]", s.change(10, new int[]{10}), 1);
        check("amount=0 空硬币", s.change(0, new int[]{}), 1);
        check("amount=0 有硬币", s.change(0, new int[]{1, 2}), 1);
        check("amount=5 空硬币", s.change(5, new int[]{}), 0);
        check("amount=10 [1,2,5]", s.change(10, new int[]{1, 2, 5}), 10);
        check("amount=100 [1,2,5]", s.change(100, new int[]{1, 2, 5}), 541);
        check("amount=5000 [1,2] 边界", s.change(5000, new int[]{1, 2}), 2501);

        // 暴力解法：只跑小规模用例（amount=5000 时枚举不可行）
        BruteForce brute = new BruteForce();
        check("[暴力] 示例1 amount=5, [1,2,5]", brute.change(5, new int[]{1, 2, 5}), 4);
        check("[暴力] 示例2 amount=3, [2]", brute.change(3, new int[]{2}), 0);
        check("[暴力] 示例3 amount=10, [10]", brute.change(10, new int[]{10}), 1);
        check("[暴力] amount=0 空硬币", brute.change(0, new int[]{}), 1);
        check("[暴力] amount=0 有硬币", brute.change(0, new int[]{1, 2}), 1);
        check("[暴力] amount=5 空硬币", brute.change(5, new int[]{}), 0);
        check("[暴力] amount=10 [1,2,5]", brute.change(10, new int[]{1, 2, 5}), 10);
        check("[暴力] amount=100 [1,2,5]", brute.change(100, new int[]{1, 2, 5}), 541);
        printSummary();
    }

    // 暴力解法：递归枚举每种硬币使用的枚数。时间指数级 / 空间 O(n)（递归栈）。
    static class BruteForce {
        public int change(int amount, int[] coins) {
            if (amount < 0) {
                return 0;
            }
            if (amount == 0) {
                return 1;
            }
            if (coins == null || coins.length == 0) {
                return 0;
            }
            return dfs(coins, 0, amount);
        }

        private int dfs(int[] coins, int idx, int remaining) {
            if (remaining == 0) {
                return 1;
            }
            if (idx == coins.length) {
                return 0;
            }
            int coin = coins[idx];
            if (coin <= 0) {
                return dfs(coins, idx + 1, remaining);
            }
            int ways = 0;
            for (int use = 0; use * coin <= remaining; use++) {
                ways += dfs(coins, idx + 1, remaining - use * coin);
            }
            return ways;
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
