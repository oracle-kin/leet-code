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

    public static void main(String[] args) {
        Solution solution = new Solution();
        BruteForce brute = new BruteForce();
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

        // 暴力解法：同一批用例再跑一遍
        if (check(brute.longestValidParentheses("(()"), 2, "[暴力] \"(()\"")) passed++;
        else failed++;
        if (check(brute.longestValidParentheses(")()())"), 4, "[暴力] \")()())\"")) passed++;
        else failed++;
        if (check(brute.longestValidParentheses(""), 0, "[暴力] \"\" 空串")) passed++;
        else failed++;
        if (check(brute.longestValidParentheses("("), 0, "[暴力] \"(\" 单左括号")) passed++;
        else failed++;
        if (check(brute.longestValidParentheses(")"), 0, "[暴力] \")\" 单右括号")) passed++;
        else failed++;
        if (check(brute.longestValidParentheses("()"), 2, "[暴力] \"()\"")) passed++;
        else failed++;
        if (check(brute.longestValidParentheses("(())"), 4, "[暴力] \"(())\"")) passed++;
        else failed++;
        if (check(brute.longestValidParentheses("()(()"), 2, "[暴力] \"()(()\"")) passed++;
        else failed++;
        if (check(brute.longestValidParentheses("()()"), 4, "[暴力] \"()()\"")) passed++;
        else failed++;
        if (check(brute.longestValidParentheses("((()))"), 6, "[暴力] \"((()))\"")) passed++;
        else failed++;
        if (check(brute.longestValidParentheses("(()())"), 6, "[暴力] \"(()())\"")) passed++;
        else failed++;
        if (check(brute.longestValidParentheses("()(())"), 6, "[暴力] \"()(())\"")) passed++;
        else failed++;
        if (check(brute.longestValidParentheses("())"), 2, "[暴力] \"())\"")) passed++;
        else failed++;
        if (check(brute.longestValidParentheses(")()())()()"), 4, "[暴力] \")()())()()\" 最长段")) passed++;
        else failed++;
        if (check(brute.longestValidParentheses("((((((("), 0, "[暴力] 全左括号")) passed++;
        else failed++;
        if (check(brute.longestValidParentheses(")))))))"), 0, "[暴力] 全右括号")) passed++;
        else failed++;

        System.out.println(failed == 0 ? "ALL PASS (" + passed + "/" + passed + ")"
                : "FAILED: " + failed + " / " + (passed + failed) + " cases");
    }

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

    // 暴力解法：枚举每个左端点，向右扫描并维护左右括号差值，差值为 0 时子串合法。
    // 时间 O(n²) / 空间 O(1)。
    static class BruteForce {
        public int longestValidParentheses(String s) {
            if (s == null || s.length() < 2) {
                return 0;
            }
            int maxLen = 0;
            for (int left = 0; left < s.length(); left++) {
                int balance = 0;
                for (int right = left; right < s.length(); right++) {
                    balance += s.charAt(right) == '(' ? 1 : -1;
                    if (balance < 0) {
                        break; // 右括号多于左括号，后续不可能再构成合法子串
                    }
                    if (balance == 0) {
                        maxLen = Math.max(maxLen, right - left + 1);
                    }
                }
            }
            return maxLen;
        }
    }

    private static boolean check(int actual, int expected, String label) {
        boolean ok = actual == expected;
        System.out.printf("%-30s actual=%-3d expected=%-3d %s%n",
                label, actual, expected, ok ? "PASS" : "FAIL");
        return ok;
    }
}
