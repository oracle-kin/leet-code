/*
 * ============================================================
 * [必做] 0122. Best Time to Buy and Sell Stock II
 * 难度：Medium
 * 链接：https://leetcode.com/problems/best-time-to-buy-and-sell-stock-ii/
 * 模块：13 动态规划一
 * 题型标签：贪心 · 状态机 · 多次交易
 * ============================================================
 *
 * 做题前先写 3 行（写在下面，不要只放在脑子里）：
 * 1) 暴力：dfs/状态机枚举每天买或卖，指数级
 * 2) 优化：不限交易次数，把所有相邻上涨段利润相加（等价于只要明天涨就持有）
 * 3) 复杂度：时间 O(n) / 空间 O(1)
 *
 * 不变量：累加的每段正 diff 对应“低点买、次日卖”；任意跨多天上涨的利润 = 每日涨幅之和。
 * 边界/坑：空数组/单元素返回 0；单调下跌返回 0；允许同一天卖出后立刻买入，故可吃满所有上涨段。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m13_dynamic_programming_1;

public class Q05_LeetCode_0122_Best_Time_to_Buy_and_Sell_Stock_II {

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public int maxProfit(int[] prices) {
            if (prices == null) {
                return 0;
            }
            int profit = 0;
            for (int i = 1; i < prices.length; i++) {
                // 只要今天比昨天高，就把这段涨幅落袋
                if (prices[i] > prices[i - 1]) {
                    profit += prices[i] - prices[i - 1];
                }
            }
            return profit;
        }
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        check("示例1 震荡 [7,1,5,3,6,4]", s.maxProfit(new int[]{7, 1, 5, 3, 6, 4}), 7);
        check("示例2 单调上涨 [1,2,3,4,5]", s.maxProfit(new int[]{1, 2, 3, 4, 5}), 4);
        check("示例3 单调下跌 [7,6,4,3,1]", s.maxProfit(new int[]{7, 6, 4, 3, 1}), 0);
        check("空数组", s.maxProfit(new int[]{}), 0);
        check("单元素 [1]", s.maxProfit(new int[]{1}), 0);
        check("全零 [0,0,0]", s.maxProfit(new int[]{0, 0, 0}), 0);
        check("多次波段 [1,5,1,5]", s.maxProfit(new int[]{1, 5, 1, 5}), 8);
        check("中间下跌 [2,1,2,0,1]", s.maxProfit(new int[]{2, 1, 2, 0, 1}), 2);
        check("大价格 [0,10000,0,10000]", s.maxProfit(new int[]{0, 10000, 0, 10000}), 20000);

        // 暴力解法：同一批用例再跑一遍
        BruteForce brute = new BruteForce();
        check("[暴力] 示例1 震荡 [7,1,5,3,6,4]", brute.maxProfit(new int[]{7, 1, 5, 3, 6, 4}), 7);
        check("[暴力] 示例2 单调上涨 [1,2,3,4,5]", brute.maxProfit(new int[]{1, 2, 3, 4, 5}), 4);
        check("[暴力] 示例3 单调下跌 [7,6,4,3,1]", brute.maxProfit(new int[]{7, 6, 4, 3, 1}), 0);
        check("[暴力] 空数组", brute.maxProfit(new int[]{}), 0);
        check("[暴力] 单元素 [1]", brute.maxProfit(new int[]{1}), 0);
        check("[暴力] 全零 [0,0,0]", brute.maxProfit(new int[]{0, 0, 0}), 0);
        check("[暴力] 多次波段 [1,5,1,5]", brute.maxProfit(new int[]{1, 5, 1, 5}), 8);
        check("[暴力] 中间下跌 [2,1,2,0,1]", brute.maxProfit(new int[]{2, 1, 2, 0, 1}), 2);
        check("[暴力] 大价格 [0,10000,0,10000]", brute.maxProfit(new int[]{0, 10000, 0, 10000}), 20000);
        printSummary();
    }

    // 暴力解法：DFS 枚举每天买/卖/不操作的选择，取最大利润。
    // 时间 O(2^n) / 空间 O(n)（递归栈）。
    static class BruteForce {
        public int maxProfit(int[] prices) {
            if (prices == null || prices.length == 0) {
                return 0;
            }
            return dfs(prices, 0, false, 0);
        }

        private int dfs(int[] prices, int day, boolean holding, int profit) {
            if (day == prices.length) {
                return profit;
            }
            // 今天不操作
            int best = dfs(prices, day + 1, holding, profit);
            if (holding) {
                // 今天卖出
                best = Math.max(best, dfs(prices, day + 1, false, profit + prices[day]));
            } else {
                // 今天买入
                best = Math.max(best, dfs(prices, day + 1, true, profit - prices[day]));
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
