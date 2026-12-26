/*
 * ============================================================
 * [必做] 0003. Longest Substring Without Repeating Characters
 * 难度：Medium
 * 链接：https://leetcode.com/problems/longest-substring-without-repeating-characters/
 * 模块：04 滑动窗口
 * 题型标签：变长窗口 · 无重复
 * ============================================================
 *
 * 做题前先写 3 行（写在下面，不要只放在脑子里）：
 * 1) 暴力：枚举每个起点，向右扩展直到遇到窗口内重复字符，记录最长长度；
 *          时间 O(n²) / 空间 O(1)（字符集固定）。
 * 2) 优化：滑动窗口 + last 数组记录每个字符上次出现的下标；
 *          右指针遇到窗口内重复字符时，左指针直接跳到上次出现位置 + 1；
 *          时间 O(n) / 空间 O(1)。
 * 3) 复杂度：时间 O(n)（每个字符最多进入/离开窗口一次）/ 空间 O(1)（ASCII 字符集 128）。
 *
 * 不变量：窗口 [left, right] 内所有字符互不相同；last[c] 是字符 c 最近一次出现的下标，初值 -1。
 * 坑：
 *  - 只有当 last[c] >= left 时才说明 c 在当前窗口内重复，不能无条件 left = last[c] + 1（否则 left 会倒退）；
 *  - 先移动 left，再更新 last[c] = right；
 *  - 空串返回 0；全相同字符返回 1；' ' 等字符也算有效字符。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m04_sliding_window;

import java.util.Arrays;

public class Q01_LeetCode_0003_Longest_Substring_Without_Repeating_Characters {

    public static void main(String[] args) {
        Solution solution = new Solution();

        // 题面示例
        check(solution.lengthOfLongestSubstring("abcabcbb"), 3, "题面示例 1");
        check(solution.lengthOfLongestSubstring("bbbbb"), 1, "题面示例 2");
        check(solution.lengthOfLongestSubstring("pwwkew"), 3, "题面示例 3");

        // 边界
        check(solution.lengthOfLongestSubstring(""), 0, "空串");
        check(solution.lengthOfLongestSubstring(" "), 1, "单空格");
        check(solution.lengthOfLongestSubstring("a"), 1, "单字符");
        check(solution.lengthOfLongestSubstring("au"), 2, "两个不同字符");
        check(solution.lengthOfLongestSubstring("dvdf"), 3, "窗口内重复后回退");
        check(solution.lengthOfLongestSubstring("abba"), 2, "left 不能倒退");
        check(solution.lengthOfLongestSubstring("tmmzuxt"), 5, "末尾 t 不在窗口内");
        check(solution.lengthOfLongestSubstring("a b!a"), 4, "含空格和符号");
        check(solution.lengthOfLongestSubstring("abcdefg"), 7, "全不重复");
        check(solution.lengthOfLongestSubstring("123451"), 5, "数字重复");
        check(solution.lengthOfLongestSubstring("wobgrovw"), 6, "多次重复混合");

        // 暴力解法：同一批用例再跑一遍
        BruteForce brute = new BruteForce();
        check(brute.lengthOfLongestSubstring("abcabcbb"), 3, "[暴力] 题面示例 1");
        check(brute.lengthOfLongestSubstring("bbbbb"), 1, "[暴力] 题面示例 2");
        check(brute.lengthOfLongestSubstring("pwwkew"), 3, "[暴力] 题面示例 3");
        check(brute.lengthOfLongestSubstring(""), 0, "[暴力] 空串");
        check(brute.lengthOfLongestSubstring(" "), 1, "[暴力] 单空格");
        check(brute.lengthOfLongestSubstring("a"), 1, "[暴力] 单字符");
        check(brute.lengthOfLongestSubstring("au"), 2, "[暴力] 两个不同字符");
        check(brute.lengthOfLongestSubstring("dvdf"), 3, "[暴力] 窗口内重复后回退");
        check(brute.lengthOfLongestSubstring("abba"), 2, "[暴力] left 不能倒退");
        check(brute.lengthOfLongestSubstring("tmmzuxt"), 5, "[暴力] 末尾 t 不在窗口内");
        check(brute.lengthOfLongestSubstring("a b!a"), 4, "[暴力] 含空格和符号");
        check(brute.lengthOfLongestSubstring("abcdefg"), 7, "[暴力] 全不重复");
        check(brute.lengthOfLongestSubstring("123451"), 5, "[暴力] 数字重复");
        check(brute.lengthOfLongestSubstring("wobgrovw"), 6, "[暴力] 多次重复混合");

        summary();
    }

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public int lengthOfLongestSubstring(String s) {
            if (s == null || s.isEmpty()) {
                return 0;
            }
            int[] last = new int[128]; // 字符 -> 上次出现的下标
            Arrays.fill(last, -1);
            int left = 0;
            int best = 0;

            for (int right = 0; right < s.length(); right++) {
                char c = s.charAt(right);
                if (last[c] >= left) {
                    // c 在当前窗口内出现过，left 必须跳过上一次出现的位置
                    left = last[c] + 1;
                }
                last[c] = right;
                best = Math.max(best, right - left + 1);
            }
            return best;
        }
    }

    private static int passed = 0;
    private static int failed = 0;

    // 暴力解法：枚举每个起点，向右扩展直到遇到窗口内重复字符，记录最长长度。
    // 时间 O(n²) / 空间 O(1)（字符集固定）。
    static class BruteForce {
        public int lengthOfLongestSubstring(String s) {
            if (s == null || s.isEmpty()) {
                return 0;
            }
            int best = 0;
            for (int left = 0; left < s.length(); left++) {
                boolean[] seen = new boolean[128];
                for (int right = left; right < s.length(); right++) {
                    char c = s.charAt(right);
                    if (seen[c]) {
                        break;
                    }
                    seen[c] = true;
                    best = Math.max(best, right - left + 1);
                }
            }
            return best;
        }
    }

    private static void check(int actual, int expected, String label) {
        boolean ok = actual == expected;
        System.out.printf("%-24s actual=%-6d expected=%-6d %s%n",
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
