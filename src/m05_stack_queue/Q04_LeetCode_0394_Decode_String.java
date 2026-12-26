/*
 * ============================================================
 * [必做] 0394. Decode String
 * 难度：Medium
 * 链接：https://leetcode.com/problems/decode-string/
 * 模块：05 栈与队列
 * 题型标签：栈 · 嵌套解码
 * ============================================================
 *
 * 做题前先写 3 行（写在下面，不要只放在脑子里）：
 * 1) 暴力：反复找到最内层的 "k[...]"，把括号内容重复 k 次替换，直到没有括号；
 *          字符串反复重建，最坏时间 O(n²) / 空间 O(n)。
 * 2) 优化：双栈一次扫描；数字栈存重复次数，字符串栈存进入 '[' 前的前缀；
 *          遇 '[' 把当前数字和前缀入栈并重置，遇 ']' 弹栈把括号内内容重复 k 次拼回前缀；
 *          时间 O(n + 输出长度) / 空间 O(n + 输出长度)。
 * 3) 复杂度：时间 O(n + |decoded|) / 空间 O(n + |decoded|)（栈深度与结果长度）。
 *
 * 不变量：cur 是当前层级正在构造的字符串；num 是最近读取到的数字（可能多位）；
 *         strStack/numStack 从外到内保存每层的前缀与重复次数。
 * 坑：
 *  - 数字可能多位（如 "10[a]"），要 num = num * 10 + (c - '0')，遇 '[' 后清零；
 *  - ']' 时先弹出 repeat 和 prev，再把 cur 追加 repeat 次到 prev 上，并把 prev 赋回 cur；
 *  - 用 StringBuilder 追加，避免字符串反复拼接退化成 O(n²)；
 *  - 纯字母/空串没有括号，直接返回。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m05_stack_queue;

import java.util.ArrayDeque;
import java.util.Deque;

public class Q04_LeetCode_0394_Decode_String {

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public String decodeString(String s) {
            if (s == null || s.isEmpty()) {
                return "";
            }
            Deque<Integer> numStack = new ArrayDeque<>();       // 每层的重复次数
            Deque<StringBuilder> strStack = new ArrayDeque<>(); // 每层 '[' 前的前缀
            StringBuilder cur = new StringBuilder();            // 当前层正在构造的内容
            int num = 0;

            for (int i = 0; i < s.length(); i++) {
                char c = s.charAt(i);
                if (c >= '0' && c <= '9') {
                    num = num * 10 + (c - '0'); // 处理多位数
                } else if (c == '[') {
                    // 进入新一层：保存外层前缀和重复次数，重置当前层
                    numStack.push(num);
                    strStack.push(cur);
                    num = 0;
                    cur = new StringBuilder();
                } else if (c == ']') {
                    // 结束当前层：把括号内内容重复 repeat 次，拼回外层前缀
                    int repeat = numStack.pop();
                    StringBuilder prev = strStack.pop();
                    for (int r = 0; r < repeat; r++) {
                        prev.append(cur);
                    }
                    cur = prev;
                } else {
                    cur.append(c);
                }
            }
            return cur.toString();
        }
    }

    public static void main(String[] args) {
        Solution solution = new Solution();

        // 题面示例
        check(solution.decodeString("3[a]2[bc]"), "aaabcbc", "题面示例 1");
        check(solution.decodeString("3[a2[c]]"), "accaccacc", "题面示例 2");
        check(solution.decodeString("2[abc]3[cd]ef"), "abcabccdcdcdef", "题面示例 3");

        // 边界
        check(solution.decodeString("abc"), "abc", "无括号");
        check(solution.decodeString(""), "", "空串");
        check(solution.decodeString("1[a]"), "a", "重复 1 次");
        check(solution.decodeString("10[a]"), "aaaaaaaaaa", "多位数重复次数");
        check(solution.decodeString("2[3[a]b]"), "aaabaaab", "嵌套重复");
        check(solution.decodeString("3[a]2[b4[F]c]"), "aaabFFFFcbFFFFc", "并列嵌套");
        check(solution.decodeString("2[2[2[a]]]"), "aaaaaaaa", "三层嵌套");
        check(solution.decodeString("1[a2[b]]"), "abb", "外层重复 1 次");
        check(solution.decodeString("5[abc]"), "abcabcabcabcabc", "长重复");
        check(solution.decodeString("2[a3[b]c]"), "abbbcabbbc", "内层多字符");
        check(solution.decodeString("2[z]3[z]"), "zzzzz", "相邻块");

        // 暴力解法：同一批用例再跑一遍
        BruteForce brute = new BruteForce();
        check(brute.decodeString("3[a]2[bc]"), "aaabcbc", "[暴力] 题面示例 1");
        check(brute.decodeString("3[a2[c]]"), "accaccacc", "[暴力] 题面示例 2");
        check(brute.decodeString("2[abc]3[cd]ef"), "abcabccdcdcdef", "[暴力] 题面示例 3");
        check(brute.decodeString("abc"), "abc", "[暴力] 无括号");
        check(brute.decodeString(""), "", "[暴力] 空串");
        check(brute.decodeString("1[a]"), "a", "[暴力] 重复 1 次");
        check(brute.decodeString("10[a]"), "aaaaaaaaaa", "[暴力] 多位数重复次数");
        check(brute.decodeString("2[3[a]b]"), "aaabaaab", "[暴力] 嵌套重复");
        check(brute.decodeString("3[a]2[b4[F]c]"), "aaabFFFFcbFFFFc", "[暴力] 并列嵌套");
        check(brute.decodeString("2[2[2[a]]]"), "aaaaaaaa", "[暴力] 三层嵌套");
        check(brute.decodeString("1[a2[b]]"), "abb", "[暴力] 外层重复 1 次");
        check(brute.decodeString("5[abc]"), "abcabcabcabcabc", "[暴力] 长重复");
        check(brute.decodeString("2[a3[b]c]"), "abbbcabbbc", "[暴力] 内层多字符");
        check(brute.decodeString("2[z]3[z]"), "zzzzz", "[暴力] 相邻块");

        summary();
    }

    private static int passed = 0;
    private static int failed = 0;

    // 暴力解法：反复找到最内层的 "k[...]"，把括号内容重复 k 次替换，直到没有括号。
    // 字符串反复重建，最坏时间 O(n²) / 空间 O(n)。
    static class BruteForce {
        public String decodeString(String s) {
            if (s == null || s.isEmpty()) {
                return "";
            }
            String cur = s;
            while (cur.indexOf('[') >= 0) {
                int close = cur.indexOf(']');
                int open = cur.lastIndexOf('[', close);
                int numStart = open - 1;
                while (numStart >= 0 && Character.isDigit(cur.charAt(numStart))) {
                    numStart--;
                }
                int repeat = Integer.parseInt(cur.substring(numStart + 1, open));
                String inner = cur.substring(open + 1, close);
                cur = cur.substring(0, numStart + 1) + inner.repeat(repeat) + cur.substring(close + 1);
            }
            return cur;
        }
    }

    private static void check(String actual, String expected, String label) {
        boolean ok = actual.equals(expected);
        System.out.printf("%-22s actual=%-22s expected=%-22s %s%n",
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
