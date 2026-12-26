/*
 * ============================================================
 * [必做] 0242. Valid Anagram
 * 难度：Easy
 * 链接：https://leetcode.com/problems/valid-anagram/
 * 模块：02 哈希表
 * 题型标签：计数 · 字符频率
 * ============================================================
 *
 * 做题前先写 3 行（写在下面，不要只放在脑子里）：
 * 1) 暴力：把两个字符串排序后逐位比较。时间 O(n log n) / 空间 O(n)。
 * 2) 优化：长度不等直接 false；用长度 26 的计数数组，s 的字符 +1、t 的字符 -1，
 *          最后全为 0 则是字母异位词。时间 O(n) / 空间 O(1)（字符集固定）。
 * 3) 复杂度：时间 O(n) / 空间 O(1)。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m02_hash_table;

public class Q02_LeetCode_0242_Valid_Anagram {

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public boolean isAnagram(String s, String t) {
            // 边界：长度不同，必然不是异位词
            if (s.length() != t.length()) {
                return false;
            }

            // 题目限定只含小写英文字母，用固定 26 长度的数组代替 HashMap
            int[] count = new int[26];
            for (int i = 0; i < s.length(); i++) {
                count[s.charAt(i) - 'a']++;   // s 的字符计数 +1
                count[t.charAt(i) - 'a']--;   // t 的字符计数 -1
            }

            // 若所有字符出现次数相同，计数数组应全部归零
            for (int c : count) {
                if (c != 0) {
                    return false;
                }
            }
            return true;
        }
    }

    public static void main(String[] args) {
        Solution solution = new Solution();

        // 题面示例
        check(solution.isAnagram("anagram", "nagaram"), true, "anagram / nagaram");
        check(solution.isAnagram("rat", "car"), false, "rat / car");

        // 边界
        check(solution.isAnagram("", ""), true, "空串 / 空串");
        check(solution.isAnagram("a", "a"), true, "单字符相同");
        check(solution.isAnagram("a", "ab"), false, "长度不同");
        check(solution.isAnagram("ab", "a"), false, "长度不同（反向）");
        check(solution.isAnagram("aab", "abb"), false, "字符次数不同");
        check(solution.isAnagram("listen", "silent"), true, "listen / silent");

        // 暴力解法：同一批用例再跑一遍
        BruteForce brute = new BruteForce();
        check(brute.isAnagram("anagram", "nagaram"), true, "[暴力] anagram / nagaram");
        check(brute.isAnagram("rat", "car"), false, "[暴力] rat / car");
        check(brute.isAnagram("", ""), true, "[暴力] 空串 / 空串");
        check(brute.isAnagram("a", "a"), true, "[暴力] 单字符相同");
        check(brute.isAnagram("a", "ab"), false, "[暴力] 长度不同");
        check(brute.isAnagram("ab", "a"), false, "[暴力] 长度不同（反向）");
        check(brute.isAnagram("aab", "abb"), false, "[暴力] 字符次数不同");
        check(brute.isAnagram("listen", "silent"), true, "[暴力] listen / silent");
    }

    // 暴力解法：把两个字符串排序后逐位比较；时间 O(n log n) / 空间 O(n)
    static class BruteForce {
        public boolean isAnagram(String s, String t) {
            char[] a = s.toCharArray();
            char[] b = t.toCharArray();
            java.util.Arrays.sort(a);
            java.util.Arrays.sort(b);
            return java.util.Arrays.equals(a, b);
        }
    }

    private static void check(boolean actual, boolean expected, String label) {
        System.out.printf("%-28s actual=%-5b expected=%-5b %s%n",
                label, actual, expected, actual == expected ? "PASS" : "FAIL");
    }

}
