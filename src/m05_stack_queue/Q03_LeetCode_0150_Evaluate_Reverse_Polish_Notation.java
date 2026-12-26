/*
 * ============================================================
 * [必做] 0150. Evaluate Reverse Polish Notation
 * 难度：Medium
 * 链接：https://leetcode.com/problems/evaluate-reverse-polish-notation/
 * 模块：05 栈与队列
 * 题型标签：栈 · 表达式求值
 * ============================================================
 *
 * 做题前先写 3 行（写在下面，不要只放在脑子里）：
 * 1) 暴力：反复找第一个运算符，取出它前面两个操作数计算并替换，直到只剩一个数；
 *          时间 O(n²) / 空间 O(n)。
 * 2) 优化：栈；数字直接入栈，遇运算符弹出栈顶两个数（先弹右操作数、再弹左操作数），
 *          计算后结果压回，最终栈顶即答案；时间 O(n) / 空间 O(n)。
 * 3) 复杂度：时间 O(n) / 空间 O(n)。
 *
 * 不变量：扫描过程中，栈里保存的是尚未参与运算的子表达式结果；
 *         遇运算符时栈顶两个数恰好是它的左右操作数。
 * 坑：
 *  - 先弹出的是右操作数 b，后弹出的是左操作数 a，减法/除法顺序不能反；
 *  - 负数字符串如 "-11" 不是运算符，要用 token.length() == 1 判断；
 *  - Java 的 int 除法向零截断，正好符合题目要求；
 *  - 题目保证表达式合法且结果在 int 范围内。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m05_stack_queue;

import java.util.*;

public class Q03_LeetCode_0150_Evaluate_Reverse_Polish_Notation {

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public int evalRPN(String[] tokens) {
            if (tokens == null || tokens.length == 0) {
                return 0;
            }
            Deque<Integer> stack = new ArrayDeque<>();

            for (String token : tokens) {
                // 只有单字符且属于四则运算符才按运算符处理（"-11" 是数字）
                if (token.length() == 1 && "+-*/".indexOf(token.charAt(0)) >= 0) {
                    int b = stack.pop(); // 右操作数
                    int a = stack.pop(); // 左操作数
                    switch (token.charAt(0)) {
                        case '+':
                            stack.push(a + b);
                            break;
                        case '-':
                            stack.push(a - b);
                            break;
                        case '*':
                            stack.push(a * b);
                            break;
                        default: // '/'
                            stack.push(a / b);
                            break;
                    }
                } else {
                    stack.push(Integer.parseInt(token));
                }
            }
            return stack.pop();
        }
    }

    public static void main(String[] args) {
        Solution solution = new Solution();

        // 题面示例
        check(solution.evalRPN(new String[] {"2", "1", "+", "3", "*"}), 9, "题面示例 1");
        check(solution.evalRPN(new String[] {"4", "13", "5", "/", "+"}), 6, "题面示例 2");
        check(solution.evalRPN(new String[] {"10", "6", "9", "3", "+", "-11", "*", "/", "*", "17", "+", "5", "+"}),
                22, "题面示例 3");

        // 边界
        check(solution.evalRPN(new String[] {"3"}), 3, "单个数字");
        check(solution.evalRPN(new String[] {"-2"}), -2, "单个负数");
        check(solution.evalRPN(new String[] {"1", "2", "+"}), 3, "单次加法");
        check(solution.evalRPN(new String[] {"5", "1", "2", "+", "4", "*", "+", "3", "-"}), 14, "混合运算");
        check(solution.evalRPN(new String[] {"7", "-2", "/"}), -3, "正除负向零截断");
        check(solution.evalRPN(new String[] {"-7", "2", "/"}), -3, "负除正向零截断");
        check(solution.evalRPN(new String[] {"0", "3", "/"}), 0, "0 作被除数");
        check(solution.evalRPN(new String[] {"2", "-3", "*"}), -6, "负数乘法");
        check(solution.evalRPN(new String[] {"-1", "-1", "*"}), 1, "负负得正");
        check(solution.evalRPN(new String[] {"3", "4", "+", "5", "*"}), 35, "先加后乘");
        check(solution.evalRPN(new String[] {"100", "200", "-"}), -100, "减法顺序");
        check(solution.evalRPN(new String[] {"5", "1", "-", "3", "*"}), 12, "减法后乘法");

        // 暴力解法：同一批用例再跑一遍
        BruteForce brute = new BruteForce();
        check(brute.evalRPN(new String[]{"2", "1", "+", "3", "*"}), 9, "[暴力] 题面示例 1");
        check(brute.evalRPN(new String[]{"4", "13", "5", "/", "+"}), 6, "[暴力] 题面示例 2");
        check(brute.evalRPN(new String[]{"10", "6", "9", "3", "+", "-11", "*", "/", "*", "17", "+", "5", "+"}),
                22, "[暴力] 题面示例 3");
        check(brute.evalRPN(new String[]{"3"}), 3, "[暴力] 单个数字");
        check(brute.evalRPN(new String[]{"-2"}), -2, "[暴力] 单个负数");
        check(brute.evalRPN(new String[]{"1", "2", "+"}), 3, "[暴力] 单次加法");
        check(brute.evalRPN(new String[]{"5", "1", "2", "+", "4", "*", "+", "3", "-"}), 14, "[暴力] 混合运算");
        check(brute.evalRPN(new String[]{"7", "-2", "/"}), -3, "[暴力] 正除负向零截断");
        check(brute.evalRPN(new String[]{"-7", "2", "/"}), -3, "[暴力] 负除正向零截断");
        check(brute.evalRPN(new String[]{"0", "3", "/"}), 0, "[暴力] 0 作被除数");
        check(brute.evalRPN(new String[]{"2", "-3", "*"}), -6, "[暴力] 负数乘法");
        check(brute.evalRPN(new String[]{"-1", "-1", "*"}), 1, "[暴力] 负负得正");
        check(brute.evalRPN(new String[]{"3", "4", "+", "5", "*"}), 35, "[暴力] 先加后乘");
        check(brute.evalRPN(new String[]{"100", "200", "-"}), -100, "[暴力] 减法顺序");
        check(brute.evalRPN(new String[]{"5", "1", "-", "3", "*"}), 12, "[暴力] 减法后乘法");

        summary();
    }

    private static int passed = 0;
    private static int failed = 0;

    // 暴力解法：反复找第一个运算符，取出它前面两个操作数计算并替换，直到只剩一个数。
    // 时间 O(n²) / 空间 O(n)。
    static class BruteForce {
        public int evalRPN(String[] tokens) {
            if (tokens == null || tokens.length == 0) {
                return 0;
            }
            List<String> list = new ArrayList<>(Arrays.asList(tokens));
            while (list.size() > 1) {
                int opIdx = -1;
                for (int i = 0; i < list.size(); i++) {
                    String token = list.get(i);
                    if (token.length() == 1 && "+-*/".indexOf(token.charAt(0)) >= 0) {
                        opIdx = i;
                        break;
                    }
                }
                int b = Integer.parseInt(list.get(opIdx - 1));
                int a = Integer.parseInt(list.get(opIdx - 2));
                int value;
                switch (list.get(opIdx).charAt(0)) {
                    case '+':
                        value = a + b;
                        break;
                    case '-':
                        value = a - b;
                        break;
                    case '*':
                        value = a * b;
                        break;
                    default: // '/'
                        value = a / b;
                        break;
                }
                list.remove(opIdx);
                list.remove(opIdx - 1);
                list.set(opIdx - 2, String.valueOf(value));
            }
            return Integer.parseInt(list.get(0));
        }
    }

    private static void check(int actual, int expected, String label) {
        boolean ok = actual == expected;
        System.out.printf("%-24s actual=%-8d expected=%-8d %s%n",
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
