/*
 * ============================================================
 * [必做] 0076. Minimum Window Substring
 * 难度：Hard
 * 链接：https://leetcode.com/problems/minimum-window-substring/
 * 模块：18 经典hard
 * 题型标签：滑动窗口 · 最小覆盖
 * ============================================================
 *
 * 做题前先写 3 行（写在下面，不要只放在脑子里）：
 * 1) 暴力：枚举 s 的每个左端点，向右扩展直到覆盖 t 的所有字符；时间 O(n²)（计数 O(1)）。
 * 2) 优化：变长滑动窗口；右指针扩张并维护 need/window 计数和 formed（已满足的字符种类数），
 *    formed == required 时记录窗口，并收缩左指针直到不再满足。
 * 3) 复杂度：时间 O(n + m) / 空间 O(1)（字符集固定 128）
 *
 * 不变量：window[left..right] 是当前窗口；formed 等于 need[c] > 0 且 window[c] >= need[c]
 * 的字符种类数。只有 formed == required 时窗口才覆盖 t。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m18_classic_hard;

public class Q02_LeetCode_0076_Minimum_Window_Substring {

    public static void main(String[] args) {
        Solution solution = new Solution();
        BruteForce brute = new BruteForce();
        int passed = 0, failed = 0;

        // 题面示例
        if (check(solution.minWindow("ADOBECODEBANC", "ABC"), "BANC",
                "\"ADOBECODEBANC\", \"ABC\"")) passed++; else failed++;
        if (check(solution.minWindow("a", "a"), "a",
                "\"a\", \"a\"")) passed++; else failed++;
        if (check(solution.minWindow("a", "aa"), "",
                "\"a\", \"aa\" t 更长")) passed++; else failed++;

        // 边界：相同字符重复、顺序要求、无解、空串、全同字符、t 为空
        if (check(solution.minWindow("aa", "aa"), "aa",
                "\"aa\", \"aa\"")) passed++; else failed++;
        if (check(solution.minWindow("bba", "ab"), "ba",
                "\"bba\", \"ab\" 顺序")) passed++; else failed++;
        if (check(solution.minWindow("abc", "xyz"), "",
                "\"abc\", \"xyz\" 无解")) passed++; else failed++;
        if (check(solution.minWindow("", "a"), "",
                "\"\" 空源串")) passed++; else failed++;
        if (check(solution.minWindow("aaaaa", "aa"), "aa",
                "\"aaaaa\", \"aa\" 全同")) passed++; else failed++;
        if (check(solution.minWindow("abc", ""), "",
                "\"abc\", \"\" 空模式串")) passed++; else failed++;
        if (check(solution.minWindow("acbbaca", "aba"), "baca",
                "\"acbbaca\", \"aba\" 重复字符")) passed++; else failed++;

        // 暴力解法：同一批用例再跑一遍
        if (check(brute.minWindow("ADOBECODEBANC", "ABC"), "BANC",
                "[暴力] \"ADOBECODEBANC\", \"ABC\"")) passed++;
        else failed++;
        if (check(brute.minWindow("a", "a"), "a",
                "[暴力] \"a\", \"a\"")) passed++;
        else failed++;
        if (check(brute.minWindow("a", "aa"), "",
                "[暴力] \"a\", \"aa\" t 更长")) passed++;
        else failed++;
        if (check(brute.minWindow("aa", "aa"), "aa",
                "[暴力] \"aa\", \"aa\"")) passed++;
        else failed++;
        if (check(brute.minWindow("bba", "ab"), "ba",
                "[暴力] \"bba\", \"ab\" 顺序")) passed++;
        else failed++;
        if (check(brute.minWindow("abc", "xyz"), "",
                "[暴力] \"abc\", \"xyz\" 无解")) passed++;
        else failed++;
        if (check(brute.minWindow("", "a"), "",
                "[暴力] \"\" 空源串")) passed++;
        else failed++;
        if (check(brute.minWindow("aaaaa", "aa"), "aa",
                "[暴力] \"aaaaa\", \"aa\" 全同")) passed++;
        else failed++;
        if (check(brute.minWindow("abc", ""), "",
                "[暴力] \"abc\", \"\" 空模式串")) passed++;
        else failed++;
        if (check(brute.minWindow("acbbaca", "aba"), "baca",
                "[暴力] \"acbbaca\", \"aba\" 重复字符")) passed++;
        else failed++;

        System.out.println(failed == 0 ? "ALL PASS (" + passed + "/" + passed + ")"
                : "FAILED: " + failed + " / " + (passed + failed) + " cases");
    }

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public String minWindow(String s, String t) {
            if (s == null || t == null || t.length() == 0 || s.length() < t.length()) {
                return "";
            }
            int[] need = new int[128];
            for (int i = 0; i < t.length(); i++) {
                need[t.charAt(i)]++;
            }
            int required = 0;
            for (int x : need) {
                if (x > 0) {
                    required++;
                }
            }

            int[] window = new int[128];
            int formed = 0;
            int left = 0;
            int bestStart = 0;
            int bestLen = Integer.MAX_VALUE;

            for (int right = 0; right < s.length(); right++) {
                char rc = s.charAt(right);
                window[rc]++;
                // 该字符首次达到需求数量
                if (need[rc] > 0 && window[rc] == need[rc]) {
                    formed++;
                }
                // 已覆盖 t：不断收缩左边界寻找更短窗口
                while (formed == required) {
                    int len = right - left + 1;
                    if (len < bestLen) {
                        bestLen = len;
                        bestStart = left;
                    }
                    char lc = s.charAt(left);
                    window[lc]--;
                    if (need[lc] > 0 && window[lc] < need[lc]) {
                        formed--;
                    }
                    left++;
                }
            }
            return bestLen == Integer.MAX_VALUE ? "" : s.substring(bestStart, bestStart + bestLen);
        }
    }

    // 暴力解法：枚举每个左端点，向右扩展并维护计数，首次覆盖 t 即记录该左端点的最短窗口。
    // 时间 O(n²)（字符集固定 128，计数 O(1)） / 空间 O(1)。
    static class BruteForce {
        public String minWindow(String s, String t) {
            if (s == null || t == null || t.length() == 0 || s.length() < t.length()) {
                return "";
            }
            int[] need = new int[128];
            for (int i = 0; i < t.length(); i++) {
                need[t.charAt(i)]++;
            }
            int required = 0;
            for (int x : need) {
                if (x > 0) {
                    required++;
                }
            }

            int bestStart = 0;
            int bestLen = Integer.MAX_VALUE;
            for (int left = 0; left < s.length(); left++) {
                int[] window = new int[128];
                int formed = 0;
                for (int right = left; right < s.length(); right++) {
                    char rc = s.charAt(right);
                    window[rc]++;
                    if (need[rc] > 0 && window[rc] == need[rc]) {
                        formed++;
                    }
                    if (formed == required) {
                        // 对当前左端点，首次覆盖时就是最短窗口
                        int len = right - left + 1;
                        if (len < bestLen) {
                            bestLen = len;
                            bestStart = left;
                        }
                        break;
                    }
                }
            }
            return bestLen == Integer.MAX_VALUE ? "" : s.substring(bestStart, bestStart + bestLen);
        }
    }

    private static boolean check(String actual, String expected, String label) {
        boolean ok = actual.equals(expected);
        System.out.printf("%-34s actual=%-6s expected=%-6s %s%n",
                label, "\"" + actual + "\"", "\"" + expected + "\"", ok ? "PASS" : "FAIL");
        return ok;
    }
}
