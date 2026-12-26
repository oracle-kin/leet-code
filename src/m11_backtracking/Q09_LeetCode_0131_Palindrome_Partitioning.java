/*
 * ============================================================
 * [选做] 0131. Palindrome Partitioning
 * 难度：Medium
 * 链接：https://leetcode.com/problems/palindrome-partitioning/
 * 模块：11 回溯
 * 题型标签：切割 · 回文
 * ============================================================
 *
 * 做题前先写 3 行（写在下面，不要只放在脑子里）：
 * 1) 暴力：从每个位置尝试所有切法，每段用双指针判断回文 → O(n·2^n) 以上
 * 2) 优化：先 DP 预处理 isPal[l][r]（O(n²)），回溯时 O(1) 判断回文，只沿回文段递归
 * 3) 复杂度：时间 O(n² + n·2^n)（枚举所有回文分割） / 空间 O(n²) DP + O(n) 递归栈
 *
 * 不变量：dp[l][r] 表示 s[l..r] 是否回文；path 是当前已切出的回文段列表。
 * 坑：DP 要按 l 从 n-1 递减、r 从 l 递增计算；substring(start, end+1) 右端不含。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m11_backtracking;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Q09_LeetCode_0131_Palindrome_Partitioning {

    private static int passed = 0;
    private static int failed = 0;

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public List<List<String>> partition(String s) {
            int n = s.length();
            // pal[l][r]：s[l..r] 是否回文
            boolean[][] pal = new boolean[n][n];
            for (int l = n - 1; l >= 0; l--) {
                for (int r = l; r < n; r++) {
                    pal[l][r] = s.charAt(l) == s.charAt(r)
                            && (r - l <= 1 || pal[l + 1][r - 1]);
                }
            }
            List<List<String>> res = new ArrayList<>();
            dfs(s, 0, pal, new ArrayList<>(), res);
            return res;
        }

        private void dfs(String s, int start, boolean[][] pal,
                         List<String> path, List<List<String>> res) {
            if (start == s.length()) {
                res.add(new ArrayList<>(path));
                return;
            }
            for (int end = start; end < s.length(); end++) {
                if (!pal[start][end]) {
                    continue;
                }
                path.add(s.substring(start, end + 1));
                dfs(s, end + 1, pal, path, res);
                path.remove(path.size() - 1);
            }
        }
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        check("example \"aab\"", s.partition("aab"),
                List.of(List.of("a", "a", "b"), List.of("aa", "b")));
        check("single \"a\"", s.partition("a"), List.of(List.of("a")));
        check("\"ab\"", s.partition("ab"), List.of(List.of("a", "b")));
        check("\"efe\"", s.partition("efe"),
                List.of(List.of("e", "f", "e"), List.of("efe")));
        check("\"aaa\"", s.partition("aaa"),
                List.of(List.of("a", "a", "a"), List.of("a", "aa"),
                        List.of("aa", "a"), List.of("aaa")));
        check("\"abcd\"", s.partition("abcd"),
                List.of(List.of("a", "b", "c", "d")));
        check("\"abba\"", s.partition("abba"),
                List.of(List.of("a", "b", "b", "a"), List.of("a", "bb", "a"),
                        List.of("abba")));

        // 暴力解法：同一批用例再跑一遍
        BruteForce brute = new BruteForce();
        check("[暴力] example \"aab\"", brute.partition("aab"),
                List.of(List.of("a", "a", "b"), List.of("aa", "b")));
        check("[暴力] single \"a\"", brute.partition("a"), List.of(List.of("a")));
        check("[暴力] \"ab\"", brute.partition("ab"), List.of(List.of("a", "b")));
        check("[暴力] \"efe\"", brute.partition("efe"),
                List.of(List.of("e", "f", "e"), List.of("efe")));
        check("[暴力] \"aaa\"", brute.partition("aaa"),
                List.of(List.of("a", "a", "a"), List.of("a", "aa"),
                        List.of("aa", "a"), List.of("aaa")));
        check("[暴力] \"abcd\"", brute.partition("abcd"),
                List.of(List.of("a", "b", "c", "d")));
        check("[暴力] \"abba\"", brute.partition("abba"),
                List.of(List.of("a", "b", "b", "a"), List.of("a", "bb", "a"),
                        List.of("abba")));

        System.out.println(failed == 0 ? "ALL PASS (" + passed + " cases)" : "FAILED " + failed + ", passed " + passed);
    }

    // 暴力解法：从每个位置枚举所有切法，每段用双指针现场判断回文；时间 O(n·2^n) / 空间 O(n)
    static class BruteForce {
        public List<List<String>> partition(String s) {
            List<List<String>> res = new ArrayList<>();
            dfs(s, 0, new ArrayList<>(), res);
            return res;
        }

        private void dfs(String s, int start, List<String> path, List<List<String>> res) {
            if (start == s.length()) {
                res.add(new ArrayList<>(path));
                return;
            }
            for (int end = start; end < s.length(); end++) {
                if (!isPalindrome(s, start, end)) {
                    continue;
                }
                path.add(s.substring(start, end + 1));
                dfs(s, end + 1, path, res);
                path.remove(path.size() - 1);
            }
        }

        private boolean isPalindrome(String s, int l, int r) {
            while (l < r) {
                if (s.charAt(l) != s.charAt(r)) {
                    return false;
                }
                l++;
                r--;
            }
            return true;
        }
    }

    // 分割段内部顺序有意义；只对外层分割方案排序（按字典序）
    private static List<List<String>> normalize(List<List<String>> lists) {
        List<List<String>> copy = new ArrayList<>();
        for (List<String> list : lists) {
            copy.add(new ArrayList<>(list));
        }
        Comparator<List<String>> cmp = (a, b) -> {
            int len = Math.min(a.size(), b.size());
            for (int i = 0; i < len; i++) {
                int c = a.get(i).compareTo(b.get(i));
                if (c != 0) {
                    return c;
                }
            }
            return Integer.compare(a.size(), b.size());
        };
        copy.sort(cmp);
        return copy;
    }

    private static void check(String name, List<List<String>> actual, List<List<String>> expected) {
        List<List<String>> a = normalize(actual);
        List<List<String>> e = normalize(expected);
        boolean ok = a.equals(e);
        if (ok) passed++; else failed++;
        System.out.println((ok ? "PASS" : "FAIL") + " " + name + " actual=" + a + " expected=" + e);
    }
}
