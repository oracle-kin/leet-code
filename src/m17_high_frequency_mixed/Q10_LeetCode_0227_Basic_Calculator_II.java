/*
 * ============================================================
 * [必做] 0227. Basic Calculator II
 * 难度：Medium
 * 链接：https://leetcode.com/problems/basic-calculator-ii/
 * 模块：17 高频混合
 * 题型标签：栈 · 表达式 II
 * ============================================================
 *
 * 做题前先写 3 行：
 * 1) 暴力：中缀转后缀再求值（栈）；或用栈存每个加减项，遇 * / 立即与栈顶运算 → O(n) / O(n) 空间。
 * 2) 优化：无需显式栈，只维护 result（已完成加减项之和）与 lastTerm（当前乘除项）：
 *          遇 + / - 时把 lastTerm 结算进 result，并开启新的 lastTerm；遇 * / / 时直接更新 lastTerm。
 * 3) 复杂度：时间 O(n) / 空间 O(1)。
 *
 * 不变量：result 是已结算的加减项总和；lastTerm 是当前正在累积的乘除项（带符号）；
 *        最终答案 = result + lastTerm。
 * 坑：乘除优先级高于加减，必须「先算乘除再并入 result」；除法向零截断（Java int 除法语义一致）；
 *     字符串可能含前导/中间/尾随空格；最后要触发一次结算；单数字无运算符。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m17_high_frequency_mixed;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

public class Q10_LeetCode_0227_Basic_Calculator_II {

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public int calculate(String s) {
            int result = 0;   // 已结算的加减项
            int lastTerm = 0; // 当前乘除项（带符号）
            int num = 0;
            char sign = '+';

            // i == s.length() 时用哨兵 '+' 触发最后一个数字的结算
            for (int i = 0; i <= s.length(); i++) {
                char c = (i < s.length()) ? s.charAt(i) : '+';
                if (i < s.length() && c == ' ') {
                    continue;
                }
                if (i < s.length() && Character.isDigit(c)) {
                    num = num * 10 + (c - '0');
                } else {
                    // 遇到运算符或哨兵：按上一个符号处理当前数字
                    switch (sign) {
                        case '+':
                            result += lastTerm;
                            lastTerm = num;
                            break;
                        case '-':
                            result += lastTerm;
                            lastTerm = -num;
                            break;
                        case '*':
                            lastTerm *= num;
                            break;
                        case '/':
                            lastTerm /= num;
                            break;
                        default:
                            break;
                    }
                    sign = c;
                    num = 0;
                }
            }
            return result + lastTerm;
        }
    }

    public static void main(String[] args) {
        Solution solution = new Solution();

        // 题面示例
        check(solution.calculate("3+2*2"), 7, "示例 3+2*2");
        check(solution.calculate(" 3/2 "), 1, "示例 空格+除法 3/2");
        check(solution.calculate(" 3+5 / 2 "), 5, "示例 混合空格 3+5/2");

        // 边界：单数字、前导/尾随空格、连续加减、乘除左结合、减法变负
        check(solution.calculate("0"), 0, "单数字 0");
        check(solution.calculate("42"), 42, "单数字 42");
        check(solution.calculate(" 42 "), 42, "带空格单数字");
        check(solution.calculate("1-1+1"), 1, "连续加减");
        check(solution.calculate("0-1"), -1, "结果为负");
        check(solution.calculate("2-3*4+5"), -5, "减法 + 乘法");
        check(solution.calculate("100/2/5"), 10, "除法左结合");
        check(solution.calculate("6/4*2"), 2, "先除后乘左结合");
        check(solution.calculate("1+2*5/3+6/4*2"), 6, "混合优先级");
        check(solution.calculate("12+3*4-6/2"), 21, "混合四则");
        check(solution.calculate("14-3/2"), 13, "减法 + 整除");
        check(solution.calculate("2147483647"), Integer.MAX_VALUE, "边界单值 MAX");

        // 暴力解法：同一批用例再跑一遍
        BruteForce brute = new BruteForce();
        check(brute.calculate("3+2*2"), 7, "[暴力] 示例 3+2*2");
        check(brute.calculate(" 3/2 "), 1, "[暴力] 示例 空格+除法 3/2");
        check(brute.calculate(" 3+5 / 2 "), 5, "[暴力] 示例 混合空格 3+5/2");
        check(brute.calculate("0"), 0, "[暴力] 单数字 0");
        check(brute.calculate("42"), 42, "[暴力] 单数字 42");
        check(brute.calculate(" 42 "), 42, "[暴力] 带空格单数字");
        check(brute.calculate("1-1+1"), 1, "[暴力] 连续加减");
        check(brute.calculate("0-1"), -1, "[暴力] 结果为负");
        check(brute.calculate("2-3*4+5"), -5, "[暴力] 减法 + 乘法");
        check(brute.calculate("100/2/5"), 10, "[暴力] 除法左结合");
        check(brute.calculate("6/4*2"), 2, "[暴力] 先除后乘左结合");
        check(brute.calculate("1+2*5/3+6/4*2"), 6, "[暴力] 混合优先级");
        check(brute.calculate("12+3*4-6/2"), 21, "[暴力] 混合四则");
        check(brute.calculate("14-3/2"), 13, "[暴力] 减法 + 整除");
        check(brute.calculate("2147483647"), Integer.MAX_VALUE, "[暴力] 边界单值 MAX");

        summary();
    }

    private static int passed = 0;
    private static int failed = 0;

    // 暴力解法：先拆出数字与运算符，再用「数值栈 + 运算符栈」按优先级求值（遇高优先级先算）。
    // 时间 O(n) / 空间 O(n)。
    static class BruteForce {
        public int calculate(String s) {
            List<Integer> nums = new ArrayList<>();
            List<Character> ops = new ArrayList<>();
            int i = 0;
            while (i < s.length()) {
                char c = s.charAt(i);
                if (c == ' ') {
                    i++;
                } else if (Character.isDigit(c)) {
                    int num = 0;
                    while (i < s.length() && Character.isDigit(s.charAt(i))) {
                        num = num * 10 + (s.charAt(i) - '0');
                        i++;
                    }
                    nums.add(num);
                } else {
                    ops.add(c);
                    i++;
                }
            }

            Deque<Integer> values = new ArrayDeque<>();
            Deque<Character> operators = new ArrayDeque<>();
            values.push(nums.get(0));
            for (int k = 0; k < ops.size(); k++) {
                char op = ops.get(k);
                while (!operators.isEmpty() && precedence(operators.peek()) >= precedence(op)) {
                    apply(values, operators.pop());
                }
                operators.push(op);
                values.push(nums.get(k + 1));
            }
            while (!operators.isEmpty()) {
                apply(values, operators.pop());
            }
            return values.pop();
        }

        private void apply(Deque<Integer> values, char op) {
            int b = values.pop();
            int a = values.pop();
            int r;
            switch (op) {
                case '+':
                    r = a + b;
                    break;
                case '-':
                    r = a - b;
                    break;
                case '*':
                    r = a * b;
                    break;
                default:
                    r = a / b;
                    break;
            }
            values.push(r);
        }

        private int precedence(char op) {
            return (op == '*' || op == '/') ? 2 : 1;
        }
    }

    private static void check(int actual, int expected, String label) {
        boolean ok = actual == expected;
        if (ok) passed++; else failed++;
        System.out.printf("%-36s actual=%-12d expected=%-12d %s%n",
                label, actual, expected, ok ? "PASS" : "FAIL");
    }

    private static void summary() {
        System.out.println(failed == 0 ? "ALL PASS (" + passed + " cases)"
                : "FAILURES: " + failed + " failed / " + (passed + failed) + " cases");
    }
}
