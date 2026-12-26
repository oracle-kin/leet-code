/*
 * ============================================================
 * [必做] 0020. Valid Parentheses
 * 难度：Easy
 * 链接：https://leetcode.com/problems/valid-parentheses/
 * 模块：05 栈与队列
 * 题型标签：栈 · 括号匹配
 * ============================================================
 *
 * 做题前先写 3 行（写在下面，不要只放在脑子里）：
 * 1) 暴力：反复删除相邻的 "()"、"[]"、"{}" 直到无法删除，再看字符串是否为空；
 *          时间 O(n²) / 空间 O(1)。
 * 2) 优化：栈；遇左括号把对应的右括号压栈，遇右括号检查栈顶是否相同并弹出；
 *          遍历结束栈为空才合法；时间 O(n) / 空间 O(n)。
 * 3) 复杂度：时间 O(n) / 空间 O(n)。
 *
 * 不变量：栈中保存所有尚未匹配左括号的“期望右括号”，栈顶是最近一个未匹配左括号的期望。
 * 坑：
 *  - 奇数长度一定不合法，可直接返回 false；
 *  - 右括号出现时栈为空，说明没有可匹配的左括号，返回 false；
 *  - 遍历结束后栈必须为空（左括号多了也不合法）；
 *  - 左括号压入对应右括号，简化右括号的匹配判断。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m05_stack_queue;

import java.util.ArrayDeque;
import java.util.Deque;

public class Q01_LeetCode_0020_Valid_Parentheses {

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public boolean isValid(String s) {
            if (s == null || (s.length() & 1) == 1) {
                return false;
            }
            Deque<Character> stack = new ArrayDeque<>(); // 存期望的右括号

            for (int i = 0; i < s.length(); i++) {
                char c = s.charAt(i);
                if (c == '(') {
                    stack.push(')');
                } else if (c == '[') {
                    stack.push(']');
                } else if (c == '{') {
                    stack.push('}');
                } else {
                    // 右括号：必须与栈顶期望一致
                    if (stack.isEmpty() || stack.peek() != c) {
                        return false;
                    }
                    stack.pop();
                }
            }
            return stack.isEmpty();
        }
    }

    public static void main(String[] args) {
        Solution solution = new Solution();

        // 题面示例
        check(solution.isValid("()"), true, "题面示例 1");
        check(solution.isValid("()[]{}"), true, "题面示例 2");
        check(solution.isValid("(]"), false, "题面示例 3");

        // 边界
        check(solution.isValid("([])"), true, "嵌套匹配");
        check(solution.isValid("([)]"), false, "交叉不匹配");
        check(solution.isValid("{"), false, "只有左括号");
        check(solution.isValid("}"), false, "只有右括号");
        check(solution.isValid(""), true, "空串");
        check(solution.isValid("((("), false, "全是左括号");
        check(solution.isValid(")))"), false, "全是右括号");
        check(solution.isValid("{[]}"), true, "花括号包方括号");
        check(solution.isValid("(()"), false, "左括号多一个");
        check(solution.isValid(")("), false, "右括号在前");
        check(solution.isValid("{[()]}"), true, "三层嵌套");
        check(solution.isValid("()()"), true, "并列括号");
        check(solution.isValid("((()))"), true, "三层圆括号");
        check(solution.isValid("({[}])"), false, "嵌套交叉错误");

        // 暴力解法：同一批用例再跑一遍
        BruteForce brute = new BruteForce();
        check(brute.isValid("()"), true, "[暴力] 题面示例 1");
        check(brute.isValid("()[]{}"), true, "[暴力] 题面示例 2");
        check(brute.isValid("(]"), false, "[暴力] 题面示例 3");
        check(brute.isValid("([])"), true, "[暴力] 嵌套匹配");
        check(brute.isValid("([)]"), false, "[暴力] 交叉不匹配");
        check(brute.isValid("{"), false, "[暴力] 只有左括号");
        check(brute.isValid("}"), false, "[暴力] 只有右括号");
        check(brute.isValid(""), true, "[暴力] 空串");
        check(brute.isValid("((("), false, "[暴力] 全是左括号");
        check(brute.isValid(")))"), false, "[暴力] 全是右括号");
        check(brute.isValid("{[]}"), true, "[暴力] 花括号包方括号");
        check(brute.isValid("(()"), false, "[暴力] 左括号多一个");
        check(brute.isValid(")("), false, "[暴力] 右括号在前");
        check(brute.isValid("{[()]}"), true, "[暴力] 三层嵌套");
        check(brute.isValid("()()"), true, "[暴力] 并列括号");
        check(brute.isValid("((()))"), true, "[暴力] 三层圆括号");
        check(brute.isValid("({[}])"), false, "[暴力] 嵌套交叉错误");

        summary();
    }

    private static int passed = 0;
    private static int failed = 0;

    // 暴力解法：反复删除相邻的 "()"、"[]"、"{}" 直到无法删除，再看字符串是否为空。
    // 时间 O(n²) / 空间 O(1)。
    static class BruteForce {
        public boolean isValid(String s) {
            if (s == null) {
                return false;
            }
            char[] chars = s.toCharArray();
            int len = chars.length;
            boolean changed = true;
            while (changed) {
                changed = false;
                int write = 0;
                for (int i = 0; i < len; i++) {
                    if (i + 1 < len && isPair(chars[i], chars[i + 1])) {
                        i++;
                        changed = true;
                    } else {
                        chars[write++] = chars[i];
                    }
                }
                len = write;
            }
            return len == 0;
        }

        private boolean isPair(char open, char close) {
            return (open == '(' && close == ')')
                    || (open == '[' && close == ']')
                    || (open == '{' && close == '}');
        }
    }

    private static void check(boolean actual, boolean expected, String label) {
        boolean ok = actual == expected;
        System.out.printf("%-20s actual=%-6s expected=%-6s %s%n",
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
