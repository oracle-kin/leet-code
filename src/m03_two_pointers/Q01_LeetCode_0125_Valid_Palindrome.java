/*
 * ============================================================
 * [必做] 0125. Valid Palindrome
 * 难度：Easy
 * 链接：https://leetcode.com/problems/valid-palindrome/
 * 模块：03 双指针
 * 题型标签：对撞指针 · 跳过非字母
 * ============================================================
 *
 * 做题前先写 3 行（写在下面，不要只放在脑子里）：
 * 1) 暴力：过滤出所有字母数字并转小写存入新串，再首尾比较判断回文；
 *          时间 O(n) / 空间 O(n)。
 * 2) 优化：左右对撞指针，遇到非字母数字就跳过，两端统一转小写后比较；
 *          时间 O(n) / 空间 O(1)。
 * 3) 复杂度：时间 O(n)（每个字符最多被左右指针各访问一次）/ 空间 O(1)。
 *
 * 不变量：s[0..left) 与 s(right..n) 中已过滤掉非字母数字的有效字符
 *        两两相等且互为逆序；循环结束时所有有效字符都已配对成功。
 * 坑：
 *  - 跳过非字母数字的 while 也要带 left < right，否则可能越界或交叉；
 *  - 数字也算字母数字（Character.isLetterOrDigit），别只判断字母；
 *  - 大小写不敏感，比较前用 Character.toLowerCase 统一；
 *  - 空串、单字符、全标点/空格都应返回 true（不进入比较，直接返回 true）；
 *  - "0P" 这类数字 + 字母要比较，返回 false。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m03_two_pointers;

public class Q01_LeetCode_0125_Valid_Palindrome {

    public static void main(String[] args) {
        Solution solution = new Solution();

        // 题面示例
        check(solution.isPalindrome("A man, a plan, a canal: Panama"), true, "题面示例 1");
        check(solution.isPalindrome("race a car"), false, "题面示例 2");
        check(solution.isPalindrome(" "), true, "单个空格");

        // 边界
        check(solution.isPalindrome(""), true, "空串");
        check(solution.isPalindrome("a"), true, "单字符");
        check(solution.isPalindrome("aa"), true, "两字符回文");
        check(solution.isPalindrome("ab"), false, "两字符非回文");
        check(solution.isPalindrome("0P"), false, "数字与字母");
        check(solution.isPalindrome("a1b1a"), true, "含数字回文");
        check(solution.isPalindrome(",.;:!?"), true, "全标点");
        check(solution.isPalindrome(".,"), true, "两个标点（交叉前跳过）");
        check(solution.isPalindrome("ab_a"), true, "下划线非字母数字");
        check(solution.isPalindrome("Aba"), true, "大小写混合");

        // 暴力解法：同一批用例再跑一遍
        BruteForce brute = new BruteForce();
        check(brute.isPalindrome("A man, a plan, a canal: Panama"), true, "[暴力] 题面示例 1");
        check(brute.isPalindrome("race a car"), false, "[暴力] 题面示例 2");
        check(brute.isPalindrome(" "), true, "[暴力] 单个空格");
        check(brute.isPalindrome(""), true, "[暴力] 空串");
        check(brute.isPalindrome("a"), true, "[暴力] 单字符");
        check(brute.isPalindrome("aa"), true, "[暴力] 两字符回文");
        check(brute.isPalindrome("ab"), false, "[暴力] 两字符非回文");
        check(brute.isPalindrome("0P"), false, "[暴力] 数字与字母");
        check(brute.isPalindrome("a1b1a"), true, "[暴力] 含数字回文");
        check(brute.isPalindrome(",.;:!?"), true, "[暴力] 全标点");
        check(brute.isPalindrome(".,"), true, "[暴力] 两个标点（交叉前跳过）");
        check(brute.isPalindrome("ab_a"), true, "[暴力] 下划线非字母数字");
        check(brute.isPalindrome("Aba"), true, "[暴力] 大小写混合");
    }

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public boolean isPalindrome(String s) {
            int left = 0;
            int right = s.length() - 1;

            while (left < right) {
                // 跳过左侧非字母数字；带 left < right 防止越界/交叉
                while (left < right && !Character.isLetterOrDigit(s.charAt(left))) {
                    left++;
                }
                // 跳过右侧非字母数字
                while (left < right && !Character.isLetterOrDigit(s.charAt(right))) {
                    right--;
                }

                // 此时两端都是有效字符（或已经交叉），统一转小写后比较
                if (Character.toLowerCase(s.charAt(left))
                        != Character.toLowerCase(s.charAt(right))) {
                    return false;
                }
                left++;
                right--;
            }
            return true;
        }
    }

    // 暴力解法：过滤出所有字母数字并转小写存入新串，再首尾比较判断回文；时间 O(n) / 空间 O(n)
    static class BruteForce {
        public boolean isPalindrome(String s) {
            StringBuilder filtered = new StringBuilder();
            for (int i = 0; i < s.length(); i++) {
                char c = s.charAt(i);
                if (Character.isLetterOrDigit(c)) {
                    filtered.append(Character.toLowerCase(c));
                }
            }
            int left = 0;
            int right = filtered.length() - 1;
            while (left < right) {
                if (filtered.charAt(left) != filtered.charAt(right)) {
                    return false;
                }
                left++;
                right--;
            }
            return true;
        }
    }

    private static void check(boolean actual, boolean expected, String label) {
        System.out.printf("%-24s actual=%-5b expected=%-5b %s%n",
                label, actual, expected, actual == expected ? "PASS" : "FAIL");
    }

}
