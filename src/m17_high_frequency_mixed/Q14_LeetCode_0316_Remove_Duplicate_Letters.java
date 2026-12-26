/*
 * ============================================================
 * [选做] 0316. Remove Duplicate Letters
 * 难度：Medium
 * 链接：https://leetcode.com/problems/remove-duplicate-letters/
 * 模块：17 高频混合
 * 题型标签：单调栈 · 去重
 * ============================================================
 *
 * 做题前先写 3 行：
 * 1) 暴力：枚举所有字符子集并检查是否为子序列，取字典序最小的去重子序列 → 指数级。
 * 2) 优化：贪心 + 单调栈：先统计每个字母最后出现位置；遍历字符，
 *          若栈顶字母比当前字符大、且栈顶字母后面还会出现，则弹出栈顶；已入栈的字母不重复入栈。
 * 3) 复杂度：时间 O(n) / 空间 O(26)。
 *
 * 不变量：栈内字符严格递增（保证字典序小）且不重复；
 *        只有当栈顶字母在当前位置之后仍会出现时才弹出，保证被弹出的字母最终还能补回。
 * 坑：判断依据是「最后出现位置 > 当前下标」；结果顺序是栈底到栈顶（栈顶是最后入栈），
 *     所以弹出拼接后需要反转；"cba" 这类无法重排的子序列要原样保留。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m17_high_frequency_mixed;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

public class Q14_LeetCode_0316_Remove_Duplicate_Letters {

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public String removeDuplicateLetters(String s) {
            int[] last = new int[26];
            for (int i = 0; i < s.length(); i++) {
                last[s.charAt(i) - 'a'] = i;
            }

            boolean[] used = new boolean[26];
            Deque<Character> stack = new ArrayDeque<>();
            for (int i = 0; i < s.length(); i++) {
                char c = s.charAt(i);
                int idx = c - 'a';
                if (used[idx]) {
                    continue;
                }
                // 栈顶更大且后面还能再出现：弹出以换取更小字典序
                while (!stack.isEmpty() && stack.peek() > c
                        && last[stack.peek() - 'a'] > i) {
                    used[stack.peek() - 'a'] = false;
                    stack.pop();
                }
                stack.push(c);
                used[idx] = true;
            }

            // push 后栈顶是最后一个字符，弹出顺序即逆序，需要反转
            StringBuilder sb = new StringBuilder();
            while (!stack.isEmpty()) {
                sb.append(stack.pop());
            }
            return sb.reverse().toString();
        }
    }

    public static void main(String[] args) {
        Solution solution = new Solution();

        // 题面示例
        check(solution, "bcabc", "abc", "示例 bcabc");
        check(solution, "cbacdcbc", "acdb", "示例 cbacdcbc");

        // 边界：已递增/递减、单字符、重复字符、无法重排
        check(solution, "abacb", "abc", "abacb");
        check(solution, "cba", "cba", "cba 无法重排");
        check(solution, "bbcaac", "bac", "bbcaac");
        check(solution, "a", "a", "单字符");
        check(solution, "aa", "a", "重复单字符");
        check(solution, "aaabbb", "ab", "两段重复");
        check(solution, "baa", "ba", "baa");
        check(solution, "bcb", "bc", "bcb");
        check(solution, "zxyzz", "xyz", "zxyzz");
        check(solution, "leetcode", "letcod", "leetcode");
        check(solution, "ccba", "cba", "ccba");
        check(solution, "abcdefghijklmnopqrstuvwxyz",
                "abcdefghijklmnopqrstuvwxyz", "无重复字母原样");
        check(solution, "zyxzyx", "xzy", "zyxzyx");
        check(solution, "abacaba", "abc", "abacaba");

        // 暴力解法：同一批用例再跑一遍
        BruteForce brute = new BruteForce();
        check(brute, "bcabc", "abc", "[暴力] 示例 bcabc");
        check(brute, "cbacdcbc", "acdb", "[暴力] 示例 cbacdcbc");
        check(brute, "abacb", "abc", "[暴力] abacb");
        check(brute, "cba", "cba", "[暴力] cba 无法重排");
        check(brute, "bbcaac", "bac", "[暴力] bbcaac");
        check(brute, "a", "a", "[暴力] 单字符");
        check(brute, "aa", "a", "[暴力] 重复单字符");
        check(brute, "aaabbb", "ab", "[暴力] 两段重复");
        check(brute, "baa", "ba", "[暴力] baa");
        check(brute, "bcb", "bc", "[暴力] bcb");
        check(brute, "zxyzz", "xyz", "[暴力] zxyzz");
        check(brute, "leetcode", "letcod", "[暴力] leetcode");
        check(brute, "ccba", "cba", "[暴力] ccba");
        check(brute, "abcdefghijklmnopqrstuvwxyz",
                "abcdefghijklmnopqrstuvwxyz", "[暴力] 无重复字母原样");
        check(brute, "zyxzyx", "xzy", "[暴力] zyxzyx");
        check(brute, "abacaba", "abc", "[暴力] abacaba");

        summary();
    }

    private static int passed = 0;
    private static int failed = 0;

    private static void check(BruteForce brute, String input, String expected, String label) {
        String actual = brute.removeDuplicateLetters(input);
        boolean ok = expected.equals(actual);
        if (ok) passed++;
        else failed++;
        System.out.printf("%-26s actual=%-28s expected=%-28s %s%n",
                label, actual, expected, ok ? "PASS" : "FAIL");
    }

    private static void check(Solution solution, String input, String expected, String label) {
        String actual = solution.removeDuplicateLetters(input);
        boolean ok = expected.equals(actual);
        if (ok) passed++; else failed++;
        System.out.printf("%-26s actual=%-28s expected=%-28s %s%n",
                label, actual, expected, ok ? "PASS" : "FAIL");
    }

    // 暴力解法：回溯枚举所有由去重字符组成的排列，检查是否为原串子序列，取字典序最小者
    // （若剩余未用字符在当前位置之后已无法找到则剪枝，否则不可能凑齐全部去重字符）。
    // 时间 O(去重字符数! · n) 最坏（带可行性剪枝） / 空间 O(去重字符数)。
    static class BruteForce {
        private String best;

        public String removeDuplicateLetters(String s) {
            boolean[] present = new boolean[26];
            for (int i = 0; i < s.length(); i++) {
                present[s.charAt(i) - 'a'] = true;
            }
            List<Character> chars = new ArrayList<>();
            for (int i = 0; i < 26; i++) {
                if (present[i]) {
                    chars.add((char) ('a' + i));
                }
            }
            best = null;
            dfs(s, chars, new boolean[chars.size()], -1, new StringBuilder());
            return best;
        }

        private void dfs(String s, List<Character> chars, boolean[] used, int pos, StringBuilder cur) {
            if (cur.length() == chars.size()) {
                String candidate = cur.toString();
                if (best == null || candidate.compareTo(best) < 0) {
                    best = candidate;
                }
                return;
            }
            // 剪枝：每个未使用字符都必须还能在 pos 之后找到
            for (int i = 0; i < chars.size(); i++) {
                if (!used[i] && s.indexOf(chars.get(i), pos + 1) == -1) {
                    return;
                }
            }
            for (int i = 0; i < chars.size(); i++) {
                if (used[i]) {
                    continue;
                }
                char c = chars.get(i);
                int next = s.indexOf(c, pos + 1);
                if (next == -1) {
                    continue;
                }
                used[i] = true;
                cur.append(c);
                dfs(s, chars, used, next, cur);
                cur.setLength(cur.length() - 1);
                used[i] = false;
            }
        }
    }

    private static void summary() {
        System.out.println(failed == 0 ? "ALL PASS (" + passed + " cases)"
                : "FAILURES: " + failed + " failed / " + (passed + failed) + " cases");
    }
}
