/*
 * ============================================================
 * [必做] 0072. Edit Distance
 * 难度：Medium
 * 链接：https://leetcode.com/problems/edit-distance/
 * 模块：14 动态规划二
 * 题型标签：双序列 DP · 编辑距离
 * ============================================================
 *
 * 做题前先写 3 行（写在下面，不要只放在脑子里）：
 * 1) 暴力：递归按末尾字符枚举插入/删除/替换，指数级
 * 2) 优化：dp[i][j] = word1 前 i 变 word2 前 j 的最少操作；相同取左上，否则 1+min(左上替换, 上删除, 左插入)；滚动一维
 * 3) 复杂度：时间 O(m*n) / 空间 O(n)
 *
 * 不变量：更新前 dp[j] = dp[i-1][j]，diag = dp[i-1][j-1]；dp[j-1] 已更新为 dp[i][j-1]。
 * 边界/坑：空串距离为另一串长度；相同字符取左上（不能多算一步）；替换/删除/插入都算 1 步。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m14_dynamic_programming_2;

public class Q04_LeetCode_0072_Edit_Distance {

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public int minDistance(String word1, String word2) {
            int m = word1 == null ? 0 : word1.length();
            int n = word2 == null ? 0 : word2.length();
            if (m == 0) {
                return n;
            }
            if (n == 0) {
                return m;
            }
            int[] dp = new int[n + 1];
            for (int j = 0; j <= n; j++) {
                dp[j] = j; // 空串变 word2 前缀需要 j 次插入
            }
            for (int i = 1; i <= m; i++) {
                int diag = dp[0]; // dp[i-1][0]
                dp[0] = i;        // word1 前缀变空串需要 i 次删除
                for (int j = 1; j <= n; j++) {
                    int old = dp[j]; // dp[i-1][j]
                    if (word1.charAt(i - 1) == word2.charAt(j - 1)) {
                        dp[j] = diag; // 匹配，无需操作
                    } else {
                        dp[j] = 1 + Math.min(diag, Math.min(dp[j], dp[j - 1]));
                    }
                    diag = old;
                }
            }
            return dp[n];
        }
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        check("示例1 horse/ros", s.minDistance("horse", "ros"), 3);
        check("示例2 intention/execution", s.minDistance("intention", "execution"), 5);
        check("空串/空串", s.minDistance("", ""), 0);
        check("空串 -> abc", s.minDistance("", "abc"), 3);
        check("abc -> 空串", s.minDistance("abc", ""), 3);
        check("相同 a/a", s.minDistance("a", "a"), 0);
        check("ab/ba", s.minDistance("ab", "ba"), 2);
        check("a/b", s.minDistance("a", "b"), 1);
        check("相同 abc/abc", s.minDistance("abc", "abc"), 0);
        check("kitten/sitting", s.minDistance("kitten", "sitting"), 3);
        check("500 个 a vs 500 个 b 边界",
                s.minDistance("a".repeat(500), "b".repeat(500)), 500);

        // 暴力解法：只跑小规模用例（500x500 时递归枚举不可行）
        BruteForce brute = new BruteForce();
        check("[暴力] 示例1 horse/ros", brute.minDistance("horse", "ros"), 3);
        check("[暴力] 示例2 intention/execution", brute.minDistance("intention", "execution"), 5);
        check("[暴力] 空串/空串", brute.minDistance("", ""), 0);
        check("[暴力] 空串 -> abc", brute.minDistance("", "abc"), 3);
        check("[暴力] abc -> 空串", brute.minDistance("abc", ""), 3);
        check("[暴力] 相同 a/a", brute.minDistance("a", "a"), 0);
        check("[暴力] ab/ba", brute.minDistance("ab", "ba"), 2);
        check("[暴力] a/b", brute.minDistance("a", "b"), 1);
        check("[暴力] 相同 abc/abc", brute.minDistance("abc", "abc"), 0);
        check("[暴力] kitten/sitting", brute.minDistance("kitten", "sitting"), 3);
        printSummary();
    }

    // 暴力解法：递归按末尾字符枚举插入/删除/替换。时间指数级 / 空间 O(m+n)（递归栈）。
    static class BruteForce {
        public int minDistance(String word1, String word2) {
            String a = word1 == null ? "" : word1;
            String b = word2 == null ? "" : word2;
            return dfs(a, b, a.length(), b.length());
        }

        private int dfs(String a, String b, int i, int j) {
            if (i == 0) {
                return j;
            }
            if (j == 0) {
                return i;
            }
            if (a.charAt(i - 1) == b.charAt(j - 1)) {
                return dfs(a, b, i - 1, j - 1);
            }
            int replace = dfs(a, b, i - 1, j - 1);
            int delete = dfs(a, b, i - 1, j);
            int insert = dfs(a, b, i, j - 1);
            return 1 + Math.min(replace, Math.min(delete, insert));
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
