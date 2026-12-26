/*
 * ============================================================
 * [选做] 0091. Decode Ways
 * 难度：Medium
 * 链接：https://leetcode.com/problems/decode-ways/
 * 模块：13 动态规划一
 * 题型标签：线性 DP · 解码
 * ============================================================
 *
 * 做题前先写 3 行（写在下面，不要只放在脑子里）：
 * 1) 暴力：从当前位置尝试解 1 位或 2 位，递归/回溯，指数级
 * 2) 优化：dp[i] 表示前 i 个字符的解码数；看最后一位单独解码与最后两位合并解码，滚动变量
 * 3) 复杂度：时间 O(n) / 空间 O(1)
 *
 * 不变量：prev1 = dp[i-1]，prev2 = dp[i-2]；单字符合法需 '1'..'9'，双字符合法需 10..26。
 * 边界/坑：空串/首位为 '0' 返回 0；"10"/"20" 只能整体解码；"06" 非法；连续 "0" 使计数归零；答案保证在 int 内。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m13_dynamic_programming_1;

public class Q09_LeetCode_0091_Decode_Ways {

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public int numDecodings(String s) {
            if (s == null || s.isEmpty() || s.charAt(0) == '0') {
                return 0;
            }
            int prev2 = 1; // dp[0]
            int prev1 = 1; // dp[1]
            for (int i = 2; i <= s.length(); i++) {
                int cur = 0;
                int one = s.charAt(i - 1) - '0';
                int two = (s.charAt(i - 2) - '0') * 10 + one;
                // 最后一位单独解码：1..9
                if (one >= 1) {
                    cur += prev1;
                }
                // 最后两位合并解码：10..26
                if (two >= 10 && two <= 26) {
                    cur += prev2;
                }
                prev2 = prev1;
                prev1 = cur;
            }
            return prev1;
        }
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        check("示例1 12", s.numDecodings("12"), 2);
        check("示例2 226", s.numDecodings("226"), 3);
        check("示例3 06", s.numDecodings("06"), 0);
        check("单字符 1", s.numDecodings("1"), 1);
        check("单字符 0", s.numDecodings("0"), 0);
        check("空串", s.numDecodings(""), 0);
        check("整体解码 10", s.numDecodings("10"), 1);
        check("不可合并 27", s.numDecodings("27"), 1);
        check("连续零 100", s.numDecodings("100"), 0);
        check("2101", s.numDecodings("2101"), 1);
        check("11106", s.numDecodings("11106"), 2);
        check("45 个 1 边界", s.numDecodings("1".repeat(45)), 1836311903);

        // 暴力解法：只跑小规模用例（45 个 1 时递归约 18 亿次调用，无法在本地跑完）
        BruteForce brute = new BruteForce();
        check("[暴力] 示例1 12", brute.numDecodings("12"), 2);
        check("[暴力] 示例2 226", brute.numDecodings("226"), 3);
        check("[暴力] 示例3 06", brute.numDecodings("06"), 0);
        check("[暴力] 单字符 1", brute.numDecodings("1"), 1);
        check("[暴力] 单字符 0", brute.numDecodings("0"), 0);
        check("[暴力] 空串", brute.numDecodings(""), 0);
        check("[暴力] 整体解码 10", brute.numDecodings("10"), 1);
        check("[暴力] 不可合并 27", brute.numDecodings("27"), 1);
        check("[暴力] 连续零 100", brute.numDecodings("100"), 0);
        check("[暴力] 2101", brute.numDecodings("2101"), 1);
        check("[暴力] 11106", brute.numDecodings("11106"), 2);
        printSummary();
    }

    // 暴力解法：从当前位置递归尝试解 1 位或 2 位，累计所有合法方案数。
    // 时间 O(2^n) / 空间 O(n)（递归栈）。
    static class BruteForce {
        public int numDecodings(String s) {
            if (s == null || s.isEmpty() || s.charAt(0) == '0') {
                return 0;
            }
            return dfs(s, 0);
        }

        private int dfs(String s, int idx) {
            if (idx == s.length()) {
                return 1;
            }
            if (s.charAt(idx) == '0') {
                return 0;
            }
            int ways = dfs(s, idx + 1); // 解 1 位
            if (idx + 1 < s.length()) {
                int two = (s.charAt(idx) - '0') * 10 + (s.charAt(idx + 1) - '0');
                if (two >= 10 && two <= 26) {
                    ways += dfs(s, idx + 2); // 解 2 位
                }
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
