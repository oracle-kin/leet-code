/*
 * ============================================================
 * [必做] 0005. Longest Palindromic Substring
 * 难度：Medium
 * 链接：https://leetcode.com/problems/longest-palindromic-substring/
 * 模块：03 双指针
 * 题型标签：中心扩展 · 回文
 * ============================================================
 *
 * 做题前先写 3 行（写在下面，不要只放在脑子里）：
 * 1) 暴力：枚举所有 (i, j)，逐个检查子串是否回文；
 *          时间 O(n³)（检查回文 O(n)） / 空间 O(1)。
 * 2) 优化：枚举每个回文中心，向左右两边扩展直到不等；
 *          奇数中心 n 个（i, i），偶数中心 n-1 个（i, i+1）；
 *          时间 O(n²) / 空间 O(1)。
 * 3) 复杂度：时间 O(n²)（每个中心最多扩展 O(n)，共 2n-1 个中心）/ 空间 O(1)（不含返回子串）。
 *
 * 不变量：从中心 (left, right) 出发，while 每轮成功扩展一次，区间 [left+1, right-1] 始终是回文；
 *        循环退出时停在第一个不匹配（或越界）处，该中心的最长回文长度 = right - left - 1。
 * 坑：
 *  - 奇数中心和偶数中心都要枚举，漏掉偶数中心会错（"cbbd" → "bb"）；
 *  - 扩展退出后 left/right 已经多走了一步，子串是 substring(left + 1, right)，长度 right - left - 1；
 *  - 偶数中心第二层循环到 n - 1（i < s.length() - 1），否则 right = i + 1 越界；
 *  - 扩展 while 三个条件顺序：先 left >= 0、再 right < n、最后才 charAt 比较，防越界；
 *  - 单字符/空串直接返回原串；长度相等时保留先找到的即可。
 *  - 优化写法：把两轮循环抽成 expand(s, left, right) 辅助方法，或只记录 bestStart/bestLen，最后 substring 一次。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m03_two_pointers;

public class Q06_LeetCode_0005_Longest_Palindromic_Substring {

    static class Solution {
        public String longestPalindrome(String s) {
            if (s == null || s.length() == 1) {
                return s;
            }

            String best = "";

            // 奇数长度回文：中心是单个字符 (i, i)
            for (int i = 0; i < s.length(); i++) {
                int left = i;
                int right = i;
                while ((left >= 0) && (right < s.length())
                        && (s.charAt(left) == s.charAt(right))) {
                    left--;
                    right++;
                }
                // 退出时 left/right 已越界或多移一步，回文区间是 [left + 1, right - 1]
                int length = right - left - 1;
                best = (best.length() > length) ? best : s.substring(left + 1, right);
            }

            // 偶数长度回文：中心是两个字符之间 (i, i + 1)
            for (int i = 0; i < s.length() - 1; i++) {
                int left = i;
                int right = i + 1;
                while ((left >= 0) && (right < s.length())
                        && (s.charAt(left) == s.charAt(right))) {
                    left--;
                    right++;
                }
                int length = right - left - 1;
                best = (best.length() > length) ? best : s.substring(left + 1, right);
            }
            return best;
        }
    }

    public static void main(String[] args) {
        Solution solution = new Solution();

        // 题面示例
        check(solution.longestPalindrome("babad"), "aba", "题面示例 1");
        check(solution.longestPalindrome("cbbd"), "bb", "题面示例 2");

        // 边界
        check(solution.longestPalindrome("a"), "a", "单字符");
        check(solution.longestPalindrome("ac"), "c", "无回文取单字符");
        check(solution.longestPalindrome("abb"), "bb", "末尾偶数回文");
        check(solution.longestPalindrome("abba"), "abba", "整串偶数回文");
        check(solution.longestPalindrome("racecar"), "racecar", "整串奇数回文");
        check(solution.longestPalindrome("aaaa"), "aaaa", "全相同字符");
        check(solution.longestPalindrome("abacdfgdcaba"), "aba", "多个同长回文");
        check(solution.longestPalindrome("abcda"), "a", "全不重复");

        // 暴力解法：同一批用例再跑一遍
        BruteForce brute = new BruteForce();
        check(brute.longestPalindrome("babad"), "aba", "[暴力] 题面示例 1");
        check(brute.longestPalindrome("cbbd"), "bb", "[暴力] 题面示例 2");
        check(brute.longestPalindrome("a"), "a", "[暴力] 单字符");
        check(brute.longestPalindrome("ac"), "c", "[暴力] 无回文取单字符");
        check(brute.longestPalindrome("abb"), "bb", "[暴力] 末尾偶数回文");
        check(brute.longestPalindrome("abba"), "abba", "[暴力] 整串偶数回文");
        check(brute.longestPalindrome("racecar"), "racecar", "[暴力] 整串奇数回文");
        check(brute.longestPalindrome("aaaa"), "aaaa", "[暴力] 全相同字符");
        check(brute.longestPalindrome("abacdfgdcaba"), "aba", "[暴力] 多个同长回文");
        check(brute.longestPalindrome("abcda"), "a", "[暴力] 全不重复");
    }

    // 暴力解法：枚举所有 (i, j)，逐个检查子串是否回文并记录最长；时间 O(n³) / 空间 O(1)
    static class BruteForce {
        public String longestPalindrome(String s) {
            if (s == null || s.length() == 0) {
                return s;
            }
            String best = "";
            for (int i = 0; i < s.length(); i++) {
                for (int j = i; j < s.length(); j++) {
                    if (isPalindrome(s, i, j) && j - i + 1 >= best.length()) {
                        best = s.substring(i, j + 1);
                    }
                }
            }
            return best;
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

    private static void check(String actual, String expected, String label) {
        System.out.printf("%-24s actual=%-10s expected=%-10s %s%n",
                label, actual, expected, actual.equals(expected) ? "PASS" : "FAIL");
    }

}
