/*
 * ============================================================
 * [必做] 0121. Best Time to Buy and Sell Stock
 * 难度：Easy
 * 链接：https://leetcode.com/problems/best-time-to-buy-and-sell-stock/
 * 模块：01 数组与字符串
 * 题型标签：一次遍历 · 状态维护
 * ============================================================
 *
 * 做题前 3 行（答案已填，建议先自己写再对照）：
 * 1) 暴力：枚举买入日 i 与卖出日 j>i，取最大差 → O(n²)
 * 2) 优化：一次遍历维护历史最低价 minPrice；当天卖出利润 = price - minPrice → O(n)
 * 3) 复杂度：时间 O(n) / 空间 O(1)
 *
 * 不变量：minPrice 是 [0..i] 中的最低买入价。
 * 边界/坑：价格递减时利润为 0；单元素返回 0；只允许先买后卖。
 * 追问/变种：122（可多次交易）、123（最多两次）、309（冷冻期）、714（手续费）。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m01_arrays_strings;

import java.util.Arrays;

public class Q04_LeetCode_0121_Best_Time_to_Buy_and_Sell_Stock {

    public static void main(String[] args) {
        Solution s = new Solution();
        check(new int[]{7, 1, 5, 3, 6, 4}, 5, s.maxProfit(new int[]{7, 1, 5, 3, 6, 4}));
        check(new int[]{7, 6, 4, 3, 1}, 0, s.maxProfit(new int[]{7, 6, 4, 3, 1}));
        check(new int[]{1}, 0, s.maxProfit(new int[]{1}));
        check(new int[]{2, 4, 1}, 2, s.maxProfit(new int[]{2, 4, 1}));
        check(new int[]{3, 3, 3}, 0, s.maxProfit(new int[]{3, 3, 3}));

        // 暴力解法：同一批用例再跑一遍（使用全新输入）
        BruteForce brute = new BruteForce();
        check(new int[]{7, 1, 5, 3, 6, 4}, 5, brute.maxProfit(new int[]{7, 1, 5, 3, 6, 4}), "[暴力] 7,1,5,3,6,4");
        check(new int[]{7, 6, 4, 3, 1}, 0, brute.maxProfit(new int[]{7, 6, 4, 3, 1}), "[暴力] 递减");
        check(new int[]{1}, 0, brute.maxProfit(new int[]{1}), "[暴力] 单元素");
        check(new int[]{2, 4, 1}, 2, brute.maxProfit(new int[]{2, 4, 1}), "[暴力] 2,4,1");
        check(new int[]{3, 3, 3}, 0, brute.maxProfit(new int[]{3, 3, 3}), "[暴力] 全相等");
    }

    private static void check(int[] prices, int expected, int actual, String label) {
        System.out.println(label + " "
                + (expected == actual ? "PASS" : "FAIL")
                + " prices=" + Arrays.toString(prices)
                + " expected=" + expected + " actual=" + actual);
    }

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public int maxProfit(int[] prices) {
            // 保存全局最小值
            int minPrice = Integer.MAX_VALUE;
            // 保存最终结果
            int best = 0;
            for (int price : prices) {
                // 先更新历史最低价，再计算“今天卖出”的利润
                if (price < minPrice) {
                    minPrice = price;
                } else {
                    // 未刷新最低价：可以当天卖出，更新最大利润
                    best = Math.max(best, price - minPrice);
                }
            }
            return best;
        }
    }

    private static void check(int[] prices, int expected, int actual) {
        System.out.println((expected == actual ? "PASS" : "FAIL")
                + " prices=" + Arrays.toString(prices)
                + " expected=" + expected + " actual=" + actual);
    }

    // 暴力解法：枚举买入日 i 与卖出日 j > i，取最大差值。
    // 时间 O(n²) / 空间 O(1)。
    static class BruteForce {
        public int maxProfit(int[] prices) {
            int best = 0;
            for (int i = 0; i < prices.length; i++) {
                for (int j = i + 1; j < prices.length; j++) {
                    best = Math.max(best, prices[j] - prices[i]);
                }
            }
            return best;
        }
    }
}
