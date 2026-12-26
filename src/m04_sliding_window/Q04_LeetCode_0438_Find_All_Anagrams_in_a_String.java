/*
 * ============================================================
 * [必做] 0438. Find All Anagrams in a String
 * 难度：Medium
 * 链接：https://leetcode.com/problems/find-all-anagrams-in-a-string/
 * 模块：04 滑动窗口
 * 题型标签：定长窗口 · 异位词
 * ============================================================
 *
 * 做题前先写 3 行（写在下面，不要只放在脑子里）：
 * 1) 暴力：枚举 s 的每个长度为 m = p.length() 的窗口，统计频次与 p 比较；
 *          时间 O((n - m + 1) · (m + 26)) ≈ O(n·m) / 空间 O(1)。
 * 2) 优化：定长滑动窗口；维护 cnt[c] = p 中 c 的计数 - 当前窗口 c 的计数，
 *          以及 cnt 中非零项个数 diff；滑窗每次 O(1) 更新，diff == 0 时记录起点；
 *          时间 O(n) / 空间 O(1)。
 * 3) 复杂度：时间 O(n + 26) = O(n) / 空间 O(1)（不计返回列表）。
 *
 * 不变量：窗口长度恒为 m；diff 为 cnt 中非零项个数，diff == 0 ⇔ 当前窗口是 p 的异位词；
 *         当前窗口起点是 i - m + 1。
 * 坑：
 *  - m > n 或 p 为空直接返回空列表；
 *  - 先判断初始窗口 [0, m-1]，再从 i = m 开始滑动；
 *  - 滑出 out = s[i - m]，滑入 in = s[i]；cnt 语义是 need - window，滑出 +1、滑入 -1；
 *  - 更新 diff 必须“旧值非零减一、新值非零加一”成对处理。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m04_sliding_window;

import java.util.ArrayList;
import java.util.List;

public class Q04_LeetCode_0438_Find_All_Anagrams_in_a_String {

    public static void main(String[] args) {
        Solution solution = new Solution();

        // 题面示例
        check(solution.findAnagrams("cbaebabacd", "abc"), List.of(0, 6), "题面示例 1");
        check(solution.findAnagrams("abab", "ab"), List.of(0, 1, 2), "题面示例 2");

        // 边界
        check(solution.findAnagrams("a", "a"), List.of(0), "单字符相同");
        check(solution.findAnagrams("a", "b"), List.of(), "单字符不同");
        check(solution.findAnagrams("", "a"), List.of(), "s 为空");
        check(solution.findAnagrams("a", ""), List.of(), "p 为空");
        check(solution.findAnagrams("abc", "abcd"), List.of(), "p 比 s 长");
        check(solution.findAnagrams("baa", "aa"), List.of(1), "重复字符");
        check(solution.findAnagrams("aa", "aa"), List.of(0), "整串相同");
        check(solution.findAnagrams("aaaa", "aa"), List.of(0, 1, 2), "全相同字符");
        check(solution.findAnagrams("ba", "ab"), List.of(0), "整串异位");
        check(solution.findAnagrams("ababab", "ab"), List.of(0, 1, 2, 3, 4), "连续出现");
        check(solution.findAnagrams("abacbabc", "abc"), List.of(1, 2, 3, 5), "多组分散");

        // 暴力解法：同一批用例再跑一遍
        BruteForce brute = new BruteForce();
        check(brute.findAnagrams("cbaebabacd", "abc"), List.of(0, 6), "[暴力] 题面示例 1");
        check(brute.findAnagrams("abab", "ab"), List.of(0, 1, 2), "[暴力] 题面示例 2");
        check(brute.findAnagrams("a", "a"), List.of(0), "[暴力] 单字符相同");
        check(brute.findAnagrams("a", "b"), List.of(), "[暴力] 单字符不同");
        check(brute.findAnagrams("", "a"), List.of(), "[暴力] s 为空");
        check(brute.findAnagrams("a", ""), List.of(), "[暴力] p 为空");
        check(brute.findAnagrams("abc", "abcd"), List.of(), "[暴力] p 比 s 长");
        check(brute.findAnagrams("baa", "aa"), List.of(1), "[暴力] 重复字符");
        check(brute.findAnagrams("aa", "aa"), List.of(0), "[暴力] 整串相同");
        check(brute.findAnagrams("aaaa", "aa"), List.of(0, 1, 2), "[暴力] 全相同字符");
        check(brute.findAnagrams("ba", "ab"), List.of(0), "[暴力] 整串异位");
        check(brute.findAnagrams("ababab", "ab"), List.of(0, 1, 2, 3, 4), "[暴力] 连续出现");
        check(brute.findAnagrams("abacbabc", "abc"), List.of(1, 2, 3, 5), "[暴力] 多组分散");

        summary();
    }

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public List<Integer> findAnagrams(String s, String p) {
            List<Integer> result = new ArrayList<>();
            if (s == null || p == null) {
                return result;
            }
            int m = p.length();
            int n = s.length();
            if (m == 0 || m > n) {
                return result;
            }

            int[] cnt = new int[26]; // cnt = p 计数 - 当前窗口计数
            for (int i = 0; i < m; i++) {
                cnt[p.charAt(i) - 'a']++;
                cnt[s.charAt(i) - 'a']--;
            }
            int diff = 0; // cnt 中非零项个数
            for (int v : cnt) {
                if (v != 0) {
                    diff++;
                }
            }
            if (diff == 0) {
                result.add(0);
            }

            for (int i = m; i < n; i++) {
                // 左端字符滑出：窗口计数 -1，cnt = need - window 增加 1
                int out = s.charAt(i - m) - 'a';
                if (cnt[out] != 0) {
                    diff--;
                }
                cnt[out]++;
                if (cnt[out] != 0) {
                    diff++;
                }

                // 右端字符滑入：窗口计数 +1，cnt 减少 1
                int in = s.charAt(i) - 'a';
                if (cnt[in] != 0) {
                    diff--;
                }
                cnt[in]--;
                if (cnt[in] != 0) {
                    diff++;
                }

                if (diff == 0) {
                    result.add(i - m + 1);
                }
            }
            return result;
        }
    }

    private static int passed = 0;
    private static int failed = 0;

    // 暴力解法：枚举 s 的每个长度为 m = p.length() 的窗口，统计频次与 p 比较。
    // 时间 O((n - m + 1) · (m + 26)) ≈ O(n·m) / 空间 O(1)。
    static class BruteForce {
        public List<Integer> findAnagrams(String s, String p) {
            List<Integer> result = new ArrayList<>();
            if (s == null || p == null) {
                return result;
            }
            int m = p.length();
            int n = s.length();
            if (m == 0 || m > n) {
                return result;
            }
            int[] need = new int[26];
            for (int i = 0; i < m; i++) {
                need[p.charAt(i) - 'a']++;
            }
            for (int start = 0; start + m <= n; start++) {
                int[] window = new int[26];
                for (int i = 0; i < m; i++) {
                    window[s.charAt(start + i) - 'a']++;
                }
                boolean same = true;
                for (int c = 0; c < 26; c++) {
                    if (need[c] != window[c]) {
                        same = false;
                        break;
                    }
                }
                if (same) {
                    result.add(start);
                }
            }
            return result;
        }
    }

    private static void check(List<Integer> actual, List<Integer> expected, String label) {
        boolean ok = actual.equals(expected);
        System.out.printf("%-22s actual=%-20s expected=%-20s %s%n",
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
