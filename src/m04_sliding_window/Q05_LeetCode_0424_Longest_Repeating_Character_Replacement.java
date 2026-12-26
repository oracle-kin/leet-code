/*
 * ============================================================
 * [必做] 0424. Longest Repeating Character Replacement
 * 难度：Medium
 * 链接：https://leetcode.com/problems/longest-repeating-character-replacement/
 * 模块：04 滑动窗口
 * 题型标签：变长窗口 · 至多替换 K
 * ============================================================
 *
 * 做题前先写 3 行（写在下面，不要只放在脑子里）：
 * 1) 暴力：枚举所有区间 [l, r]，统计 26 个字母频次，所需替换次数 = 区间长度 - 最大频次，
 *          与 k 比较取最长；时间 O(n²) / 空间 O(1)。
 * 2) 优化：滑动窗口；窗口内把其他字符都替换为出现最多的字符，
 *          合法条件为 (right - left + 1) - maxFreq <= k；右指针扩张并更新计数，
 *          不合法时左指针右移；时间 O(n) / 空间 O(1)。
 * 3) 复杂度：时间 O(n) / 空间 O(1)（26 个字母计数）。
 *
 * 不变量：窗口内只需保留出现次数最多的字符，其余 (len - maxFreq) 个全部替换即可；
 *         maxFreq 记录历史窗口出现过的最大频次，只增不减，保证左指针不回退。
 * 坑：
 *  - 窗口长度是 right - left + 1；
 *  - maxFreq 收缩时不必回退：只有能刷新更大长度的窗口才需要 maxFreq 准确，历史最大值足够；
 *  - k >= 窗口长度时全部替换，答案为 n；
 *  - 空串返回 0；k = 0 时退化为最长连续相同字符。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m04_sliding_window;

public class Q05_LeetCode_0424_Longest_Repeating_Character_Replacement {

    public static void main(String[] args) {
        Solution solution = new Solution();

        // 题面示例
        check(solution.characterReplacement("ABAB", 2), 4, "题面示例 1");
        check(solution.characterReplacement("AABABBA", 1), 4, "题面示例 2");

        // 边界
        check(solution.characterReplacement("AAAA", 0), 4, "全相同 k=0");
        check(solution.characterReplacement("ABCDE", 1), 2, "全不同 k=1");
        check(solution.characterReplacement("ABCDEF", 2), 3, "全不同 k=2");
        check(solution.characterReplacement("A", 0), 1, "单字符");
        check(solution.characterReplacement("", 3), 0, "空串");
        check(solution.characterReplacement("ABAA", 0), 2, "k=0 取连续相同");
        check(solution.characterReplacement("ABBB", 2), 4, "替换 1 个字符");
        check(solution.characterReplacement("BAAAB", 2), 5, "替换两端字符");
        check(solution.characterReplacement("AAABBB", 3), 6, "k 足够大覆盖全串");
        check(solution.characterReplacement("AAABBB", 2), 5, "k 略小");
        check(solution.characterReplacement("ABABAB", 1), 3, "交替串 k=1");
        check(solution.characterReplacement("ABABAB", 2), 5, "交替串 k=2");
        check(solution.characterReplacement("AABBB", 0), 3, "k=0 非全同");
        check(solution.characterReplacement("ABABB", 2), 5, "替换全部 A");

        // 暴力解法：同一批用例再跑一遍
        BruteForce brute = new BruteForce();
        check(brute.characterReplacement("ABAB", 2), 4, "[暴力] 题面示例 1");
        check(brute.characterReplacement("AABABBA", 1), 4, "[暴力] 题面示例 2");
        check(brute.characterReplacement("AAAA", 0), 4, "[暴力] 全相同 k=0");
        check(brute.characterReplacement("ABCDE", 1), 2, "[暴力] 全不同 k=1");
        check(brute.characterReplacement("ABCDEF", 2), 3, "[暴力] 全不同 k=2");
        check(brute.characterReplacement("A", 0), 1, "[暴力] 单字符");
        check(brute.characterReplacement("", 3), 0, "[暴力] 空串");
        check(brute.characterReplacement("ABAA", 0), 2, "[暴力] k=0 取连续相同");
        check(brute.characterReplacement("ABBB", 2), 4, "[暴力] 替换 1 个字符");
        check(brute.characterReplacement("BAAAB", 2), 5, "[暴力] 替换两端字符");
        check(brute.characterReplacement("AAABBB", 3), 6, "[暴力] k 足够大覆盖全串");
        check(brute.characterReplacement("AAABBB", 2), 5, "[暴力] k 略小");
        check(brute.characterReplacement("ABABAB", 1), 3, "[暴力] 交替串 k=1");
        check(brute.characterReplacement("ABABAB", 2), 5, "[暴力] 交替串 k=2");
        check(brute.characterReplacement("AABBB", 0), 3, "[暴力] k=0 非全同");
        check(brute.characterReplacement("ABABB", 2), 5, "[暴力] 替换全部 A");

        summary();
    }

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public int characterReplacement(String s, int k) {
            if (s == null || s.isEmpty()) {
                return 0;
            }
            int[] count = new int[26];
            int left = 0;
            int maxFreq = 0; // 历史窗口内单字符最大频次
            int best = 0;

            for (int right = 0; right < s.length(); right++) {
                maxFreq = Math.max(maxFreq, ++count[s.charAt(right) - 'A']);
                // 窗口内除最多字符外，其余字符都需要替换
                while (right - left + 1 - maxFreq > k) {
                    count[s.charAt(left) - 'A']--;
                    left++;
                }
                best = Math.max(best, right - left + 1);
            }
            return best;
        }
    }

    private static int passed = 0;
    private static int failed = 0;

    // 暴力解法：枚举所有区间 [l, r]，统计 26 个字母频次，所需替换次数 = 区间长度 - 最大频次，
    // 与 k 比较取最长；时间 O(n²) / 空间 O(1)。
    static class BruteForce {
        public int characterReplacement(String s, int k) {
            if (s == null || s.isEmpty()) {
                return 0;
            }
            int best = 0;
            for (int left = 0; left < s.length(); left++) {
                int[] count = new int[26];
                int maxFreq = 0;
                for (int right = left; right < s.length(); right++) {
                    maxFreq = Math.max(maxFreq, ++count[s.charAt(right) - 'A']);
                    int len = right - left + 1;
                    if (len - maxFreq <= k) {
                        best = Math.max(best, len);
                    }
                }
            }
            return best;
        }
    }

    private static void check(int actual, int expected, String label) {
        boolean ok = actual == expected;
        System.out.printf("%-22s actual=%-6d expected=%-6d %s%n",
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
