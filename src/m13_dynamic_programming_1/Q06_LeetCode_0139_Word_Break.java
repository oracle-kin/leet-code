/*
 * ============================================================
 * [必做] 0139. Word Break
 * 难度：Medium
 * 链接：https://leetcode.com/problems/word-break/
 * 模块：13 动态规划一
 * 题型标签：DP · 单词拆分
 * ============================================================
 *
 * 做题前先写 3 行（写在下面，不要只放在脑子里）：
 * 1) 暴力：从当前位置 dfs 尝试所有单词前缀，最坏指数级
 * 2) 优化：dp[i] = s[0,i) 能否拆分；枚举 j，若 dp[j] 且 s[j,i) 在字典中则 dp[i]=true
 * 3) 复杂度：时间 O(n * L^2)（L 为最大词长，含 substring 拷贝/哈希；最坏 O(n^3)）/ 空间 O(n + 字典)
 *
 * 不变量：dp[i] 表示前缀 s[0,i) 可被字典完整拆分；只从 dp[j]=true 的位置转移。
 * 边界/坑：空串返回 true；空字典只能拆空串；HashSet 让查询 O(1)，用 maxLen 剪枝 j 的范围。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m13_dynamic_programming_1;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Q06_LeetCode_0139_Word_Break {

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public boolean wordBreak(String s, List<String> wordDict) {
            if (s == null || s.isEmpty()) {
                return true;
            }
            Set<String> dict = new HashSet<>(wordDict);
            int n = s.length();
            int maxLen = 0;
            for (String word : dict) {
                maxLen = Math.max(maxLen, word.length());
            }
            boolean[] dp = new boolean[n + 1];
            dp[0] = true; // 空前缀可被拆分
            for (int i = 1; i <= n; i++) {
                // 子串长度不超过 maxLen，且起点前缀必须可达
                for (int j = i - 1; j >= 0 && i - j <= maxLen; j--) {
                    if (dp[j] && dict.contains(s.substring(j, i))) {
                        dp[i] = true;
                        break;
                    }
                }
            }
            return dp[n];
        }
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        check("示例1 leetcode", s.wordBreak("leetcode", Arrays.asList("leet", "code")), true);
        check("示例2 applepenapple",
                s.wordBreak("applepenapple", Arrays.asList("apple", "pen")), true);
        check("示例3 catsandog",
                s.wordBreak("catsandog", Arrays.asList("cats", "dog", "sand", "and", "cat")),
                false);
        check("空串", s.wordBreak("", Arrays.asList()), true);
        check("空字典非空串", s.wordBreak("a", Arrays.asList()), false);
        check("单字符命中", s.wordBreak("a", Arrays.asList("a")), true);
        check("重复词组合 aaaaaaa",
                s.wordBreak("aaaaaaa", Arrays.asList("aaaa", "aaa")), true);
        check("完整匹配 goalspecial",
                s.wordBreak("goalspecial", Arrays.asList("go", "goal", "goals", "special")), true);
        check("中间断开 abcd",
                s.wordBreak("abcd", Arrays.asList("a", "abc", "b", "cd")), true);

        // 暴力解法：同一批用例再跑一遍
        BruteForce brute = new BruteForce();
        check("[暴力] 示例1 leetcode", brute.wordBreak("leetcode", Arrays.asList("leet", "code")), true);
        check("[暴力] 示例2 applepenapple",
                brute.wordBreak("applepenapple", Arrays.asList("apple", "pen")), true);
        check("[暴力] 示例3 catsandog",
                brute.wordBreak("catsandog", Arrays.asList("cats", "dog", "sand", "and", "cat")),
                false);
        check("[暴力] 空串", brute.wordBreak("", Arrays.asList()), true);
        check("[暴力] 空字典非空串", brute.wordBreak("a", Arrays.asList()), false);
        check("[暴力] 单字符命中", brute.wordBreak("a", Arrays.asList("a")), true);
        check("[暴力] 重复词组合 aaaaaaa",
                brute.wordBreak("aaaaaaa", Arrays.asList("aaaa", "aaa")), true);
        check("[暴力] 完整匹配 goalspecial",
                brute.wordBreak("goalspecial", Arrays.asList("go", "goal", "goals", "special")), true);
        check("[暴力] 中间断开 abcd",
                brute.wordBreak("abcd", Arrays.asList("a", "abc", "b", "cd")), true);
        printSummary();
    }

    // 暴力解法：从当前位置 dfs 尝试所有能匹配的字典单词，枚举所有拆分方式。
    // 时间 O(2^n) 最坏（无记忆化） / 空间 O(n)（递归栈）。
    static class BruteForce {
        public boolean wordBreak(String s, List<String> wordDict) {
            if (s == null || s.isEmpty()) {
                return true;
            }
            return dfs(s, 0, wordDict);
        }

        private boolean dfs(String s, int pos, List<String> wordDict) {
            if (pos == s.length()) {
                return true;
            }
            for (String word : wordDict) {
                if (!word.isEmpty() && s.startsWith(word, pos)
                        && dfs(s, pos + word.length(), wordDict)) {
                    return true;
                }
            }
            return false;
        }
    }

    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean actual, boolean expected) {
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
