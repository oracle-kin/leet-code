/*
 * ============================================================
 * [必做] 0567. Permutation in String
 * 难度：Medium
 * 链接：https://leetcode.com/problems/permutation-in-string/
 * 模块：04 滑动窗口
 * 题型标签：定长窗口 · 字符计数
 * ============================================================
 *
 * 做题前先写 3 行（写在下面，不要只放在脑子里）：
 * 1) 暴力：枚举 s2 每个长度为 m = s1.length() 的子串，统计 26 个字母频次与 s1 比较；
 *          时间 O((n - m + 1) · (m + 26)) ≈ O(n·m) / 空间 O(1)。
 * 2) 优化：定长滑动窗口；维护 cnt[c] = s1 中 c 的计数 - 当前窗口 c 的计数，
 *          以及 cnt 中非零项个数 diff；滑出/滑入各 O(1) 更新，diff == 0 即找到排列；
 *          时间 O(n) / 空间 O(1)。
 * 3) 复杂度：时间 O(n + 26) = O(n) / 空间 O(1)（26 个定长计数）。
 *
 * 不变量：窗口长度恒为 m；cnt[c] == 0 对所有字母成立 ⇔ 当前窗口与 s1 字母计数相同；
 *         diff 记录 cnt 中非零元素个数，diff == 0 即窗口是 s1 的异位词。
 * 坑：
 *  - m > n 直接 false；m == 0 视为 true；
 *  - 滑出下标是 i - m，滑入下标是 i；
 *  - cnt 语义是 need - window，滑出要 +1、滑入要 -1；
 *  - 修改 cnt[idx] 前若旧值非零要 diff--，修改后若新值非零要 diff++；
 *  - 初始窗口 [0, m-1] 也要先判断一次。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m04_sliding_window;

public class Q03_LeetCode_0567_Permutation_in_String {

    public static void main(String[] args) {
        Solution solution = new Solution();

        // 题面示例
        check(solution.checkInclusion("ab", "eidbaooo"), true, "题面示例 1");
        check(solution.checkInclusion("ab", "eidboaoo"), false, "题面示例 2");

        // 边界
        check(solution.checkInclusion("adc", "dcda"), true, "s1 长于 s2 时含排列");
        check(solution.checkInclusion("a", "a"), true, "单字符相同");
        check(solution.checkInclusion("a", "b"), false, "单字符不同");
        check(solution.checkInclusion("abc", "cba"), true, "整串互为排列");
        check(solution.checkInclusion("abc", "cbad"), true, "排列在开头");
        check(solution.checkInclusion("abc", "ab"), false, "s1 比 s2 长");
        check(solution.checkInclusion("aab", "aaab"), true, "重复字符计数");
        check(solution.checkInclusion("abb", "bbab"), true, "重复字符滑窗");
        check(solution.checkInclusion("abcd", "dcba"), true, "逆序整串");
        check(solution.checkInclusion("abcd", "abcde"), true, "排列在开头且需滑窗");
        check(solution.checkInclusion("hello", "ooolleoooleh"), false, "多字符不匹配");
        check(solution.checkInclusion("ab", "abab"), true, "多次出现取最早");
        check(solution.checkInclusion("aa", "a"), false, "长度不足");
        check(solution.checkInclusion("abcd", "edcba"), true, "排列在末尾");

        // 暴力解法：同一批用例再跑一遍
        BruteForce brute = new BruteForce();
        check(brute.checkInclusion("ab", "eidbaooo"), true, "[暴力] 题面示例 1");
        check(brute.checkInclusion("ab", "eidboaoo"), false, "[暴力] 题面示例 2");
        check(brute.checkInclusion("adc", "dcda"), true, "[暴力] s1 长于 s2 时含排列");
        check(brute.checkInclusion("a", "a"), true, "[暴力] 单字符相同");
        check(brute.checkInclusion("a", "b"), false, "[暴力] 单字符不同");
        check(brute.checkInclusion("abc", "cba"), true, "[暴力] 整串互为排列");
        check(brute.checkInclusion("abc", "cbad"), true, "[暴力] 排列在开头");
        check(brute.checkInclusion("abc", "ab"), false, "[暴力] s1 比 s2 长");
        check(brute.checkInclusion("aab", "aaab"), true, "[暴力] 重复字符计数");
        check(brute.checkInclusion("abb", "bbab"), true, "[暴力] 重复字符滑窗");
        check(brute.checkInclusion("abcd", "dcba"), true, "[暴力] 逆序整串");
        check(brute.checkInclusion("abcd", "abcde"), true, "[暴力] 排列在开头且需滑窗");
        check(brute.checkInclusion("hello", "ooolleoooleh"), false, "[暴力] 多字符不匹配");
        check(brute.checkInclusion("ab", "abab"), true, "[暴力] 多次出现取最早");
        check(brute.checkInclusion("aa", "a"), false, "[暴力] 长度不足");
        check(brute.checkInclusion("abcd", "edcba"), true, "[暴力] 排列在末尾");

        summary();
    }

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public boolean checkInclusion(String s1, String s2) {
            if (s1 == null || s2 == null) {
                return false;
            }
            int m = s1.length();
            int n = s2.length();
            if (m == 0) {
                return true;
            }
            if (m > n) {
                return false;
            }

            int[] cnt = new int[26]; // cnt = s1 计数 - 当前窗口计数
            for (int i = 0; i < m; i++) {
                cnt[s1.charAt(i) - 'a']++;
                cnt[s2.charAt(i) - 'a']--;
            }
            int diff = 0; // cnt 中非零项个数
            for (int v : cnt) {
                if (v != 0) {
                    diff++;
                }
            }
            if (diff == 0) {
                return true;
            }

            for (int i = m; i < n; i++) {
                // 左端字符滑出窗口：窗口计数 -1，故 cnt = need - window 增加 1
                int out = s2.charAt(i - m) - 'a';
                if (cnt[out] != 0) {
                    diff--;
                }
                cnt[out]++;
                if (cnt[out] != 0) {
                    diff++;
                }

                // 右端字符滑入窗口：窗口计数 +1，故 cnt 减少 1
                int in = s2.charAt(i) - 'a';
                if (cnt[in] != 0) {
                    diff--;
                }
                cnt[in]--;
                if (cnt[in] != 0) {
                    diff++;
                }

                if (diff == 0) {
                    return true;
                }
            }
            return false;
        }
    }

    private static int passed = 0;
    private static int failed = 0;

    // 暴力解法：枚举 s2 每个长度为 m = s1.length() 的子串，统计 26 个字母频次与 s1 比较。
    // 时间 O((n - m + 1) · (m + 26)) ≈ O(n·m) / 空间 O(1)。
    static class BruteForce {
        public boolean checkInclusion(String s1, String s2) {
            if (s1 == null || s2 == null) {
                return false;
            }
            int m = s1.length();
            int n = s2.length();
            if (m == 0) {
                return true;
            }
            if (m > n) {
                return false;
            }
            int[] need = new int[26];
            for (int i = 0; i < m; i++) {
                need[s1.charAt(i) - 'a']++;
            }
            for (int start = 0; start + m <= n; start++) {
                int[] window = new int[26];
                for (int i = 0; i < m; i++) {
                    window[s2.charAt(start + i) - 'a']++;
                }
                boolean same = true;
                for (int c = 0; c < 26; c++) {
                    if (need[c] != window[c]) {
                        same = false;
                        break;
                    }
                }
                if (same) {
                    return true;
                }
            }
            return false;
        }
    }

    private static void check(boolean actual, boolean expected, String label) {
        boolean ok = actual == expected;
        System.out.printf("%-26s actual=%-6s expected=%-6s %s%n",
                label, actual, expected, ok ? "PASS" : "FAIL");
        if (ok) {
            passed++;
        } else {
            failed++;
        }
    }

    private static void summary() {
        System.out.println(failed == 0
                ? "ALL PASS (" + passed + " cases)"
                : "FAILED " + failed + " / " + (passed + failed) + " cases");
    }
}
