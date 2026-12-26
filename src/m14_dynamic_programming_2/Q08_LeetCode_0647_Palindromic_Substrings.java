/*
 * ============================================================
 * [选做] 0647. Palindromic Substrings
 * 难度：Medium
 * 链接：https://leetcode.com/problems/palindromic-substrings/
 * 模块：14 动态规划二
 * 题型标签：中心扩展 · 区间 DP
 * ============================================================
 *
 * 做题前先写 3 行（写在下面，不要只放在脑子里）：
 * 1) 暴力：枚举所有子串逐个判断回文，O(n^3)（预处理也可 O(n^2)）
 * 2) 优化：中心扩展：以每个字符（奇数长度）和每对相邻字符（偶数长度）为中心向两边扩展计数
 * 3) 复杂度：时间 O(n^2) / 空间 O(1)
 *
 * 不变量：每次扩展只在 s[l] == s[r] 时计数并继续；否则立即停止。
 * 边界/坑：空串返回 0；单字符为 1；全相同字符 n 个共有 n(n+1)/2 个回文；奇偶中心都要枚举，勿漏偶数。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m14_dynamic_programming_2;

public class Q08_LeetCode_0647_Palindromic_Substrings {

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public int countSubstrings(String s) {
            if (s == null || s.isEmpty()) {
                return 0;
            }
            int count = 0;
            for (int i = 0; i < s.length(); i++) {
                // 奇数长度回文中心：i
                count += expand(s, i, i);
                // 偶数长度回文中心：i 与 i+1 之间
                count += expand(s, i, i + 1);
            }
            return count;
        }

        private int expand(String s, int left, int right) {
            int count = 0;
            while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
                count++;
                left--;
                right++;
            }
            return count;
        }
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        check("示例1 abc", s.countSubstrings("abc"), 3);
        check("示例2 aaa", s.countSubstrings("aaa"), 6);
        check("示例3 aba", s.countSubstrings("aba"), 4);
        check("单字符 a", s.countSubstrings("a"), 1);
        check("空串", s.countSubstrings(""), 0);
        check("abba", s.countSubstrings("abba"), 6);
        check("aaaa", s.countSubstrings("aaaa"), 10);
        check("racecar", s.countSubstrings("racecar"), 10);
        check("1000 个 a 边界", s.countSubstrings("a".repeat(1000)), 500500);

        // 暴力解法：同一批用例再跑一遍
        BruteForce brute = new BruteForce();
        check("[暴力] 示例1 abc", brute.countSubstrings("abc"), 3);
        check("[暴力] 示例2 aaa", brute.countSubstrings("aaa"), 6);
        check("[暴力] 示例3 aba", brute.countSubstrings("aba"), 4);
        check("[暴力] 单字符 a", brute.countSubstrings("a"), 1);
        check("[暴力] 空串", brute.countSubstrings(""), 0);
        check("[暴力] abba", brute.countSubstrings("abba"), 6);
        check("[暴力] aaaa", brute.countSubstrings("aaaa"), 10);
        check("[暴力] racecar", brute.countSubstrings("racecar"), 10);
        check("[暴力] 1000 个 a 边界", brute.countSubstrings("a".repeat(1000)), 500500);
        printSummary();
    }

    // 暴力解法：枚举所有子串，逐个双指针判断是否回文。
    // 时间 O(n^3) / 空间 O(1)。
    static class BruteForce {
        public int countSubstrings(String s) {
            if (s == null || s.isEmpty()) {
                return 0;
            }
            int n = s.length();
            int count = 0;
            for (int i = 0; i < n; i++) {
                for (int j = i; j < n; j++) {
                    if (isPalindrome(s, i, j)) {
                        count++;
                    }
                }
            }
            return count;
        }

        private boolean isPalindrome(String s, int left, int right) {
            while (left < right) {
                if (s.charAt(left) != s.charAt(right)) {
                    return false;
                }
                left++;
                right--;
            }
            return true;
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
