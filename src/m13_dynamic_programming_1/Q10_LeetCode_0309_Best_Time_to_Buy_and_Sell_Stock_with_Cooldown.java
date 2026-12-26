/*
 * ============================================================
 * [选做] 0309. Best Time to Buy and Sell Stock with Cooldown
 * 难度：Medium
 * 链接：https://leetcode.com/problems/best-time-to-buy-and-sell-stock-with-cooldown/
 * 模块：13 动态规划一
 * 题型标签：状态机 · 冷冻期
 * ============================================================
 *
 * 做题前先写 3 行（写在下面，不要只放在脑子里）：
 * 1) 暴力：dfs 枚举每天买/卖/持有，指数级
 * 2) 优化：三状态机滚动：hold 持股、sold 今天卖出、rest 空仓且已过冷冻期
 * 3) 复杂度：时间 O(n) / 空间 O(1)
 *
 * 不变量：hold = 当前持股的最大利润，sold = 今天刚卖出的最大利润，rest = 空仓且可买的最大利润。
 * 转移：newHold = max(hold, rest - price)；newSold = hold + price；newRest = max(rest, sold)。
 * 边界/坑：空数组/单元素返回 0；卖出后隔一天才能再买（所以买只能从 rest 转移）；最后取 max(sold, rest)。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m13_dynamic_programming_1;

public class Q10_LeetCode_0309_Best_Time_to_Buy_and_Sell_Stock_with_Cooldown {

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public int maxProfit(int[] prices) {
            if (prices == null || prices.length == 0) {
                return 0;
            }
            // 第 0 天：要么持股（-prices[0]），要么空仓（0）
            int hold = -prices[0];
            int sold = 0; // 今天刚卖出
            int rest = 0; // 空仓且可买（已过冷冻期）
            for (int i = 1; i < prices.length; i++) {
                int price = prices[i];
                int newHold = Math.max(hold, rest - price); // 继续持有，或从可买状态买入
                int newSold = hold + price;                 // 今天卖出
                int newRest = Math.max(rest, sold);         // 继续空仓，或冷冻期结束
                hold = newHold;
                sold = newSold;
                rest = newRest;
            }
            return Math.max(sold, rest);
        }
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        check("示例1 [1,2,3,0,2]", s.maxProfit(new int[]{1, 2, 3, 0, 2}), 3);
        check("示例2 [1]", s.maxProfit(new int[]{1}), 0);
        check("空数组", s.maxProfit(new int[]{}), 0);
        check("单次交易 [2,1,4]", s.maxProfit(new int[]{2, 1, 4}), 3);
        check("两连涨 [1,2]", s.maxProfit(new int[]{1, 2}), 1);
        check("连续上涨 [2,3,4]", s.maxProfit(new int[]{2, 3, 4}), 2);
        check("需要冷冻 [6,1,3,2,4,7]", s.maxProfit(new int[]{6, 1, 3, 2, 4, 7}), 6);
        check("含零 [0,0,1]", s.maxProfit(new int[]{0, 0, 1}), 1);
        check("冷冻限制 [1,10000,1,10000]", s.maxProfit(new int[]{1, 10000, 1, 10000}), 9999);

        // 暴力解法：同一批用例再跑一遍
        BruteForce brute = new BruteForce();
        check("[暴力] 示例1 [1,2,3,0,2]", brute.maxProfit(new int[]{1, 2, 3, 0, 2}), 3);
        check("[暴力] 示例2 [1]", brute.maxProfit(new int[]{1}), 0);
        check("[暴力] 空数组", brute.maxProfit(new int[]{}), 0);
        check("[暴力] 单次交易 [2,1,4]", brute.maxProfit(new int[]{2, 1, 4}), 3);
        check("[暴力] 两连涨 [1,2]", brute.maxProfit(new int[]{1, 2}), 1);
        check("[暴力] 连续上涨 [2,3,4]", brute.maxProfit(new int[]{2, 3, 4}), 2);
        check("[暴力] 需要冷冻 [6,1,3,2,4,7]", brute.maxProfit(new int[]{6, 1, 3, 2, 4, 7}), 6);
        check("[暴力] 含零 [0,0,1]", brute.maxProfit(new int[]{0, 0, 1}), 1);
        check("[暴力] 冷冻限制 [1,10000,1,10000]", brute.maxProfit(new int[]{1, 10000, 1, 10000}), 9999);
        printSummary();
    }

    // 暴力解法：DFS 枚举每天持有/买入/卖出/冷冻的选择，取最大利润。
    // 时间 O(2^n) / 空间 O(n)（递归栈）。
    static class BruteForce {
        public int maxProfit(int[] prices) {
            if (prices == null || prices.length == 0) {
                return 0;
            }
            return dfs(prices, 0, false, false, 0);
        }

        private int dfs(int[] prices, int day, boolean holding, boolean cooldown, int profit) {
            if (day == prices.length) {
                return profit;
            }
            if (cooldown) {
                // 冷冻期：今天只能继续空仓
                return dfs(prices, day + 1, false, false, profit);
            }
            // 今天不操作
            int best = dfs(prices, day + 1, holding, false, profit);
            if (holding) {
                // 今天卖出，明天进入冷冻期
                best = Math.max(best, dfs(prices, day + 1, false, true, profit + prices[day]));
            } else {
                // 今天买入
                best = Math.max(best, dfs(prices, day + 1, true, false, profit - prices[day]));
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
