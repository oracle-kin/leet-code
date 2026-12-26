/*
 * ============================================================
 * [必做] 1143. Longest Common Subsequence
 * 难度：Medium
 * 链接：https://leetcode.com/problems/longest-common-subsequence/
 * 模块：14 动态规划二
 * 题型标签：双序列 DP · LCS
 * ============================================================
 *
 * 做题前先写 3 行（写在下面，不要只放在脑子里）：
 * 1) 暴力：枚举所有子序列比较，指数级
 * 2) 优化：dp[i][j] 表示两前缀的 LCS；字符相同取左上 + 1，否则 max(上, 左)；滚动一维 + 对角线变量
 * 3) 复杂度：时间 O(m*n) / 空间 O(n)
 *
 * 不变量：更新前 dp[j] = 上一行 dp[i-1][j]，diag 保存 dp[i-1][j-1]；dp[j-1] 已更新为当前行。
 * 边界/坑：任一串为空返回 0；子序列不要求连续；字符相同时必须用左上值。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m14_dynamic_programming_2;

public class Q03_LeetCode_1143_Longest_Common_Subsequence {

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public int longestCommonSubsequence(String text1, String text2) {
            if (text1 == null || text2 == null || text1.isEmpty() || text2.isEmpty()) {
                return 0;
            }
            int m = text1.length();
            int n = text2.length();
            int[] dp = new int[n + 1];
            for (int i = 1; i <= m; i++) {
                char c1 = text1.charAt(i - 1);
                int diag = 0; // 上一行的 dp[i-1][j-1]
                for (int j = 1; j <= n; j++) {
                    int old = dp[j]; // 上一行本列 dp[i-1][j]
                    if (c1 == text2.charAt(j - 1)) {
                        dp[j] = diag + 1;
                    } else {
                        dp[j] = Math.max(dp[j], dp[j - 1]); // max(上, 左)
                    }
                    diag = old;
                }
            }
            return dp[n];
        }
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        check("示例1 abcde/ace", s.longestCommonSubsequence("abcde", "ace"), 3);
        check("示例2 abc/abc", s.longestCommonSubsequence("abc", "abc"), 3);
        check("示例3 abc/def", s.longestCommonSubsequence("abc", "def"), 0);
        check("空串 text1", s.longestCommonSubsequence("", "abc"), 0);
        check("空串 text2", s.longestCommonSubsequence("abc", ""), 0);
        check("单字符相同 a/a", s.longestCommonSubsequence("a", "a"), 1);
        check("单字符不同 a/b", s.longestCommonSubsequence("a", "b"), 0);
        check("非连续 abcba/abcbc", s.longestCommonSubsequence("abcba", "abcbc"), 4);
        check("示例4 bsbininm/jmjkbkjkv",
                s.longestCommonSubsequence("bsbininm", "jmjkbkjkv"), 1);
        check("1000 个 a 边界",
                s.longestCommonSubsequence("a".repeat(1000), "a".repeat(1000)), 1000);

        // 暴力解法：只跑小规模用例（1000x1000 时递归枚举不可行）
        BruteForce brute = new BruteForce();
        check("[暴力] 示例1 abcde/ace", brute.longestCommonSubsequence("abcde", "ace"), 3);
        check("[暴力] 示例2 abc/abc", brute.longestCommonSubsequence("abc", "abc"), 3);
        check("[暴力] 示例3 abc/def", brute.longestCommonSubsequence("abc", "def"), 0);
        check("[暴力] 空串 text1", brute.longestCommonSubsequence("", "abc"), 0);
        check("[暴力] 空串 text2", brute.longestCommonSubsequence("abc", ""), 0);
        check("[暴力] 单字符相同 a/a", brute.longestCommonSubsequence("a", "a"), 1);
        check("[暴力] 单字符不同 a/b", brute.longestCommonSubsequence("a", "b"), 0);
        check("[暴力] 非连续 abcba/abcbc", brute.longestCommonSubsequence("abcba", "abcbc"), 4);
        check("[暴力] 示例4 bsbininm/jmjkbkjkv",
                brute.longestCommonSubsequence("bsbininm", "jmjkbkjkv"), 1);
        printSummary();
    }

    // 暴力解法：递归枚举两串前缀的取/舍（不匹配时分别舍弃一边）。
    // 时间最坏 O(2^(m+n)) / 空间 O(m+n)（递归栈）。
    static class BruteForce {
        public int longestCommonSubsequence(String text1, String text2) {
            if (text1 == null || text2 == null || text1.isEmpty() || text2.isEmpty()) {
                return 0;
            }
            return dfs(text1, text2, text1.length(), text2.length());
        }

        private int dfs(String a, String b, int i, int j) {
            if (i == 0 || j == 0) {
                return 0;
            }
            if (a.charAt(i - 1) == b.charAt(j - 1)) {
                return 1 + dfs(a, b, i - 1, j - 1);
            }
            return Math.max(dfs(a, b, i - 1, j), dfs(a, b, i, j - 1));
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
