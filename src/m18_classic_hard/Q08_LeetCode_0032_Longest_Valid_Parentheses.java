/*
 * ============================================================
 * [选做] 0032. Longest Valid Parentheses
 * 难度：Hard
 * 链接：https://leetcode.com/problems/longest-valid-parentheses/
 * 模块：18 经典hard
 * 题型标签：栈 · DP · 最长有效括号
 * ============================================================
 *
 * 做题前先写 3 行（写在下面，不要只放在脑子里）：
 * 1) 暴力：枚举每个子串，用栈/计数器判断是否合法，取最长；时间 O(n³) 或 O(n²)。
 * 2) 优化：栈存下标，先压 -1 作为哨兵（最近一个无法匹配的位置）；遇到 '(' 压栈，
 *    遇到 ')' 先弹栈：若栈空说明当前 ')' 无法匹配，把它当新哨兵压栈；否则
 *    合法子串长度为 i - 栈顶下标。
 * 3) 复杂度：时间 O(n) / 空间 O(n)
 *
 * 不变量：栈中保存"尚未匹配的 '(' 下标"以及最近一个无法匹配的 ')' 的下标（栈底哨兵）；
 * 当前 i 处合法后缀的长度 = i - 栈顶（栈顶是合法段的前一个位置）。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m18_classic_hard;

import java.util.ArrayDeque;
import java.util.Deque;

public class Q08_LeetCode_0032_Longest_Valid_Parentheses {

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public int longestValidParentheses(String s) {
            if (s == null || s.length() < 2) {
                return 0;
            }
            Deque<Integer> stack = new ArrayDeque<>();
            stack.push(-1); // 哨兵：合法段起点前一个位置
            int maxLen = 0;
            for (int i = 0; i < s.length(); i++) {
                if (s.charAt(i) == '(') {
                    stack.push(i);
                } else {
                    stack.pop();
                    if (stack.isEmpty()) {
                        // 当前 ')' 没有可匹配的 '('，作为新的边界哨兵
                        stack.push(i);
                    } else {
                        // 栈顶是当前合法段前一个位置
                        maxLen = Math.max(maxLen, i - stack.peek());
                    }
                }
            }
            return maxLen;
        }
    }

    public static void main(String[] args) {
        Solution solution = new Solution();
        int passed = 0, failed = 0;

        // 题面示例
        if (check(solution.longestValidParentheses("(()"), 2, "\"(()\"")) passed++; else failed++;
        if (check(solution.longestValidParentheses(")()())"), 4, "\")()())\"")) passed++; else failed++;

        // 边界：空串、单括号、全左/全右、嵌套、混合、断开的两段
        if (check(solution.longestValidParentheses(""), 0, "\"\" 空串")) passed++; else failed++;
        if (check(solution.longestValidParentheses("("), 0, "\"(\" 单左括号")) passed++; else failed++;
        if (check(solution.longestValidParentheses(")"), 0, "\")\" 单右括号")) passed++; else failed++;
        if (check(solution.longestValidParentheses("()"), 2, "\"()\"")) passed++; else failed++;
        if (check(solution.longestValidParentheses("(())"), 4, "\"(())\"")) passed++; else failed++;
        if (check(solution.longestValidParentheses("()(()"), 2, "\"()(()\"")) passed++; else failed++;
        if (check(solution.longestValidParentheses("()()"), 4, "\"()()\"")) passed++; else failed++;
        if (check(solution.longestValidParentheses("((()))"), 6, "\"((()))\"")) passed++; else failed++;
        if (check(solution.longestValidParentheses("(()())"), 6, "\"(()())\"")) passed++; else failed++;
        if (check(solution.longestValidParentheses("()(())"), 6, "\"()(())\"")) passed++; else failed++;
        if (check(solution.longestValidParentheses("())"), 2, "\"())\"")) passed++; else failed++;
        if (check(solution.longestValidParentheses(")()())()()"), 4, "\")()())()()\" 最长段")) passed++; else failed++;
        if (check(solution.longestValidParentheses("((((((("), 0, "全左括号")) passed++; else failed++;
        if (check(solution.longestValidParentheses(")))))))"), 0, "全右括号")) passed++; else failed++;

        System.out.println(failed == 0 ? "ALL PASS (" + passed + "/" + passed + ")"
                : "FAILED: " + failed + " / " + (passed + failed) + " cases");
    }

    private static boolean check(int actual, int expected, String label) {
        boolean ok = actual == expected;
        System.out.printf("%-30s actual=%-3d expected=%-3d %s%n",
                label, actual, expected, ok ? "PASS" : "FAIL");
        return ok;
    }
}
