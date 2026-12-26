/*
 * ============================================================
 * [选做] 0402. Remove K Digits
 * 难度：Medium
 * 链接：https://leetcode.com/problems/remove-k-digits/
 * 模块：17 高频混合
 * 题型标签：单调栈 · 去 K 位
 * ============================================================
 *
 * 做题前先写 3 行：
 * 1) 暴力：枚举删除 k 个位置的所有组合，取数值最小 → 组合数爆炸。
 * 2) 优化：单调递增栈：从左到右扫描数字，若栈顶数字 > 当前数字且还有删除次数，就弹栈（高位变小更优）；
 *          扫描结束后若还有剩余次数，从末尾删除（说明序列已递增）；最后去掉前导 0。
 * 3) 复杂度：时间 O(n) / 空间 O(n)（栈）。
 *
 * 不变量：栈内保持非递减；被弹出的高位数字一定不如让当前更小数字上位划算；
 *        删除次数用尽后剩余字符保持原序，此时只能删末尾。
 * 坑：k 可能等于 num.length()（全删，返回 "0"）；剩余次数要放在扫描后删除；
 *     结果可能全为 0 或前导 0，需 strip 并返回 "0"；num 可为 "0"、k=0。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m17_high_frequency_mixed;

public class Q15_LeetCode_0402_Remove_K_Digits {

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    // 注意：方法名按本地骨架保留为 removeKdigits（小写 d），LeetCode 官方题解中常写作 removeKdigits。
    static class Solution {
        public String removeKdigits(String num, int k) {
            if (num == null || num.isEmpty()) {
                return "0";
            }
            if (k >= num.length()) {
                return "0";
            }

            StringBuilder stack = new StringBuilder();
            for (int i = 0; i < num.length(); i++) {
                char c = num.charAt(i);
                // 栈顶更大且还能删：贪心弹出，让更小的高位数字上位
                while (k > 0 && stack.length() > 0
                        && stack.charAt(stack.length() - 1) > c) {
                    stack.deleteCharAt(stack.length() - 1);
                    k--;
                }
                stack.append(c);
            }

            // 序列已非递减，剩余删除次数只能从末尾砍
            if (k > 0) {
                stack.setLength(stack.length() - k);
            }

            // 去掉前导 0
            int start = 0;
            while (start < stack.length() && stack.charAt(start) == '0') {
                start++;
            }
            return start == stack.length() ? "0" : stack.substring(start);
        }
    }

    public static void main(String[] args) {
        Solution solution = new Solution();

        // 题面示例
        check(solution, "1432219", 3, "1219", "示例 1432219, k=3");
        check(solution, "10200", 1, "200", "示例 10200, k=1");
        check(solution, "10", 2, "0", "示例 10, k=2");

        // 边界：全删、k=0、结果全 0、前导 0、递增序列从末尾删、单调递减
        check(solution, "10", 1, "0", "10, k=1 去前导 0");
        check(solution, "0", 0, "0", "0, k=0");
        check(solution, "0", 1, "0", "0, k=1 全删");
        check(solution, "9", 1, "0", "单数字全删");
        check(solution, "10", 0, "10", "10, k=0 不变");
        check(solution, "10200", 0, "10200", "10200, k=0 不变");
        check(solution, "10200", 2, "0", "10200, k=2 全 0");
        check(solution, "999", 1, "99", "递减? 999 从末尾删");
        check(solution, "1234", 2, "12", "递增从末尾删");
        check(solution, "112", 1, "11", "前部相等");
        check(solution, "100200", 1, "200", "100200, k=1");
        check(solution, "100200", 2, "0", "100200, k=2 -> 0");
        check(solution, "4321", 2, "21", "递减 4321");
        check(solution, "10001", 1, "1", "10001 -> 1");
        check(solution, "1111", 2, "11", "全相同");
        check(solution, "1234567890", 9, "0", "递增后 0 -> 0");
        check(solution, "12345", 4, "1", "递增删到 1 位");
        check(solution, "98765", 4, "5", "递减删到 1 位");
        check(solution, "000", 0, "0", "全 0 原样 -> 0");
        check(solution, "100", 1, "0", "100, k=1 -> 0");
        check(solution, "100", 2, "0", "100, k=2 -> 0");
        check(solution, "1200", 1, "100", "1200, k=1 -> 100");
        check(solution, "10", 0, "10", "10, k=0");

        // 暴力解法：同一批用例再跑一遍
        BruteForce brute = new BruteForce();
        check(brute, "1432219", 3, "1219", "[暴力] 示例 1432219, k=3");
        check(brute, "10200", 1, "200", "[暴力] 示例 10200, k=1");
        check(brute, "10", 2, "0", "[暴力] 示例 10, k=2");
        check(brute, "10", 1, "0", "[暴力] 10, k=1 去前导 0");
        check(brute, "0", 0, "0", "[暴力] 0, k=0");
        check(brute, "0", 1, "0", "[暴力] 0, k=1 全删");
        check(brute, "9", 1, "0", "[暴力] 单数字全删");
        check(brute, "10", 0, "10", "[暴力] 10, k=0 不变");
        check(brute, "10200", 0, "10200", "[暴力] 10200, k=0 不变");
        check(brute, "10200", 2, "0", "[暴力] 10200, k=2 全 0");
        check(brute, "999", 1, "99", "[暴力] 递减? 999 从末尾删");
        check(brute, "1234", 2, "12", "[暴力] 递增从末尾删");
        check(brute, "112", 1, "11", "[暴力] 前部相等");
        check(brute, "100200", 1, "200", "[暴力] 100200, k=1");
        check(brute, "100200", 2, "0", "[暴力] 100200, k=2 -> 0");
        check(brute, "4321", 2, "21", "[暴力] 递减 4321");
        check(brute, "10001", 1, "1", "[暴力] 10001 -> 1");
        check(brute, "1111", 2, "11", "[暴力] 全相同");
        check(brute, "1234567890", 9, "0", "[暴力] 递增后 0 -> 0");
        check(brute, "12345", 4, "1", "[暴力] 递增删到 1 位");
        check(brute, "98765", 4, "5", "[暴力] 递减删到 1 位");
        check(brute, "000", 0, "0", "[暴力] 全 0 原样 -> 0");
        check(brute, "100", 1, "0", "[暴力] 100, k=1 -> 0");
        check(brute, "100", 2, "0", "[暴力] 100, k=2 -> 0");
        check(brute, "1200", 1, "100", "[暴力] 1200, k=1 -> 100");
        check(brute, "10", 0, "10", "[暴力] 10, k=0");

        summary();
    }

    private static int passed = 0;
    private static int failed = 0;

    private static void check(BruteForce brute, String num, int k, String expected, String label) {
        String actual = brute.removeKdigits(num, k);
        boolean ok = expected.equals(actual);
        if (ok) passed++;
        else failed++;
        System.out.printf("%-28s k=%-2d actual=%-10s expected=%-10s %s%n",
                label, k, actual, expected, ok ? "PASS" : "FAIL");
    }

    private static void check(Solution solution, String num, int k, String expected, String label) {
        String actual = solution.removeKdigits(num, k);
        boolean ok = expected.equals(actual);
        if (ok) passed++; else failed++;
        System.out.printf("%-28s k=%-2d actual=%-10s expected=%-10s %s%n",
                label, k, actual, expected, ok ? "PASS" : "FAIL");
    }

    // 暴力解法：递归枚举保留 n-k 个位置的所有组合，逐一去掉前导 0 后取数值最小者。
    // 时间 O(C(n, k)·n) / 空间 O(n)。
    static class BruteForce {
        private String best;

        public String removeKdigits(String num, int k) {
            if (num == null || num.isEmpty() || k >= num.length()) {
                return "0";
            }
            best = null;
            dfs(num, 0, num.length() - k, new StringBuilder());
            return best;
        }

        private void dfs(String num, int start, int remaining, StringBuilder cur) {
            if (remaining == 0) {
                String candidate = stripLeadingZeros(cur.toString());
                if (best == null || smaller(candidate, best)) {
                    best = candidate;
                }
                return;
            }
            for (int i = start; i <= num.length() - remaining; i++) {
                cur.append(num.charAt(i));
                dfs(num, i + 1, remaining - 1, cur);
                cur.setLength(cur.length() - 1);
            }
        }

        private String stripLeadingZeros(String s) {
            int i = 0;
            while (i < s.length() && s.charAt(i) == '0') {
                i++;
            }
            return i == s.length() ? "0" : s.substring(i);
        }

        private boolean smaller(String a, String b) {
            if (a.length() != b.length()) {
                return a.length() < b.length();
            }
            return a.compareTo(b) < 0;
        }
    }

    private static void summary() {
        System.out.println(failed == 0 ? "ALL PASS (" + passed + " cases)"
                : "FAILURES: " + failed + " failed / " + (passed + failed) + " cases");
    }
}
