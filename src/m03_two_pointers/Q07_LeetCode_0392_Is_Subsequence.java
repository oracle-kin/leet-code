/*
 * ============================================================
 * [选做] 0392. Is Subsequence
 * 难度：Easy
 * 链接：https://leetcode.com/problems/is-subsequence/
 * 模块：03 双指针
 * 题型标签：同向双指针 · 子序列
 * ============================================================
 *
 * 做题前先写 3 行（写在下面，不要只放在脑子里）：
 * 1) 暴力：对 s 中每个字符，都从 t 的开头重新扫描找匹配；
 *          时间 O(|s| * |t|) / 空间 O(1)。
 * 2) 优化：同向双指针，i 指向 s、j 指向 t；相等则 i++，j 每轮都 ++；
 *          时间 O(|s| + |t|) / 空间 O(1)。
 * 3) 复杂度：时间 O(|t|) 最坏（实际是 O(|s| + |t|)，j 只走 |t| 步，i 最多 |s| 步）/ 空间 O(1)。
 *
 * 不变量：t[0..j) 已扫描，s[0..i) 已按顺序匹配完；j 之前的字符不会再被使用。
 * 贪心正确性：每个字符匹配 t 中最靠前的位置，不会损害后续匹配（剩余后缀最大）。
 * 坑：
 *  - j 只 ++ 一次：无论是否匹配成功，t[j] 都已消费；
 *  - 用 charAt 而不是 toCharArray，避免额外 O(|s|) 空间；
 *  - 循环结束后判断 i == s.length()（s 必须全部匹配完）；
 *  - s 为空串返回 true；s 比 t 长返回 false；重复字符不影响。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m03_two_pointers;

public class Q07_LeetCode_0392_Is_Subsequence {

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        // 同向双指针：j 扫描 t 只前进不回退，匹配时推进 i
        public boolean isSubsequence(String s, String t) {
            int i = 0, j = 0;
            while (i < s.length() && j < t.length()) {
                if (s.charAt(i) == t.charAt(j)) {
                    i++; // s 的当前字符匹配成功，推进 i
                }
                j++;     // t 的每个字符都只扫描一次
            }
            return i == s.length(); // s 全部匹配完才算子序列
        }
    }

    public static void main(String[] args) {
        Solution solution = new Solution();

        // 题面示例
        check(solution.isSubsequence("abc", "ahbgdc"), true, "题面示例 1");
        check(solution.isSubsequence("axc", "ahbgdc"), false, "题面示例 2");

        // 边界
        check(solution.isSubsequence("", "ahbgdc"), true, "s 为空串");
        check(solution.isSubsequence("", ""), true, "两者都为空");
        check(solution.isSubsequence("a", ""), false, "t 为空串");
        check(solution.isSubsequence("ahbgdc", "ahbgdc"), true, "两者相同");
        check(solution.isSubsequence("ahbgdcc", "ahbgdc"), false, "s 比 t 长");
        check(solution.isSubsequence("aaaaaa", "bbaaaa"), false, "重复字符不够");
        check(solution.isSubsequence("a", "ba"), true, "单个字符");
        check(solution.isSubsequence("b", "abc"), true, "匹配中间字符");

        // 暴力解法：同一批用例再跑一遍
        BruteForce brute = new BruteForce();
        check(brute.isSubsequence("abc", "ahbgdc"), true, "[暴力] 题面示例 1");
        check(brute.isSubsequence("axc", "ahbgdc"), false, "[暴力] 题面示例 2");
        check(brute.isSubsequence("", "ahbgdc"), true, "[暴力] s 为空串");
        check(brute.isSubsequence("", ""), true, "[暴力] 两者都为空");
        check(brute.isSubsequence("a", ""), false, "[暴力] t 为空串");
        check(brute.isSubsequence("ahbgdc", "ahbgdc"), true, "[暴力] 两者相同");
        check(brute.isSubsequence("ahbgdcc", "ahbgdc"), false, "[暴力] s 比 t 长");
        check(brute.isSubsequence("aaaaaa", "bbaaaa"), false, "[暴力] 重复字符不够");
        check(brute.isSubsequence("a", "ba"), true, "[暴力] 单个字符");
        check(brute.isSubsequence("b", "abc"), true, "[暴力] 匹配中间字符");
    }

    // 暴力解法：对 s 中每个字符，都从 t 的当前位置起重新扫描查找匹配；时间 O(|s|·|t|) / 空间 O(1)
    static class BruteForce {
        public boolean isSubsequence(String s, String t) {
            int pos = 0;
            for (int i = 0; i < s.length(); i++) {
                int j = pos;
                while (j < t.length() && t.charAt(j) != s.charAt(i)) {
                    j++;
                }
                if (j == t.length()) {
                    return false;
                }
                pos = j + 1;
            }
            return true;
        }
    }

    private static void check(boolean actual, boolean expected, String label) {
        System.out.printf("%-24s actual=%-5b expected=%-5b %s%n",
                label, actual, expected, actual == expected ? "PASS" : "FAIL");
    }

}
