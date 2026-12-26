/*
 * ============================================================
 * [必做] 0022. Generate Parentheses
 * 难度：Medium
 * 链接：https://leetcode.com/problems/generate-parentheses/
 * 模块：11 回溯
 * 题型标签：括号 · 剪枝
 * ============================================================
 *
 * 做题前先写 3 行（写在下面，不要只放在脑子里）：
 * 1) 暴力：生成所有长度为 2n 的 '(' ')' 串（2^(2n) 个），再逐个检查是否合法 → 指数级
 * 2) 优化：回溯加剪枝：任意前缀 close <= open；open < n 时可加 '('，close < open 时可加 ')'
 * 3) 复杂度：时间 O(C_n · n)（C_n 为第 n 个卡特兰数，即合法串数量） / 空间 O(n) 递归栈
 *
 * 不变量：任意时刻 open >= close，且 open, close <= n；长度到 2n 时一定是合法括号串。
 * 坑：只在 close < open 时加右括号，否则会产生非法前缀；长度到 2n 才收集。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m11_backtracking;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Q07_LeetCode_0022_Generate_Parentheses {

    private static int passed = 0;
    private static int failed = 0;

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public List<String> generateParenthesis(int n) {
            List<String> res = new ArrayList<>();
            dfs(n, 0, 0, new StringBuilder(), res);
            return res;
        }

        private void dfs(int n, int open, int close, StringBuilder path, List<String> res) {
            if (path.length() == 2 * n) {
                res.add(path.toString());
                return;
            }
            if (open < n) {
                path.append('(');
                dfs(n, open + 1, close, path, res);
                path.deleteCharAt(path.length() - 1);
            }
            // 只有已放左括号多于右括号时才能放右括号
            if (close < open) {
                path.append(')');
                dfs(n, open, close + 1, path, res);
                path.deleteCharAt(path.length() - 1);
            }
        }
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        check("n=1", s.generateParenthesis(1), List.of("()"));
        check("n=2", s.generateParenthesis(2), List.of("(())", "()()"));
        check("n=3", s.generateParenthesis(3),
                List.of("((()))", "(()())", "(())()", "()(())", "()()()"));
        check("n=4", s.generateParenthesis(4),
                List.of("(((())))", "((()()))", "((())())", "((()))()",
                        "(()(()))", "(()()())", "(()())()", "(())(())", "(())()()",
                        "()((()))", "()(()())", "()(())()", "()()(())", "()()()()"));

        // 暴力解法：同一批用例再跑一遍
        BruteForce brute = new BruteForce();
        check("[暴力] n=1", brute.generateParenthesis(1), List.of("()"));
        check("[暴力] n=2", brute.generateParenthesis(2), List.of("(())", "()()"));
        check("[暴力] n=3", brute.generateParenthesis(3),
                List.of("((()))", "(()())", "(())()", "()(())", "()()()"));
        check("[暴力] n=4", brute.generateParenthesis(4),
                List.of("(((())))", "((()()))", "((())())", "((()))()",
                        "(()(()))", "(()()())", "(()())()", "(())(())", "(())()()",
                        "()((()))", "()(()())", "()(())()", "()()(())", "()()()()"));

        System.out.println(failed == 0 ? "ALL PASS (" + passed + " cases)" : "FAILED " + failed + ", passed " + passed);
    }

    // 暴力解法：枚举全部 2^(2n) 个括号串，再逐个检查前缀是否合法；时间 O(n·2^(2n)) / 空间 O(2^(2n))
    static class BruteForce {
        public List<String> generateParenthesis(int n) {
            List<String> res = new ArrayList<>();
            int total = 2 * n;
            for (int mask = 0; mask < (1 << total); mask++) {
                StringBuilder sb = new StringBuilder(total);
                for (int i = 0; i < total; i++) {
                    sb.append((mask & (1 << i)) != 0 ? '(' : ')');
                }
                String candidate = sb.toString();
                if (isValid(candidate)) {
                    res.add(candidate);
                }
            }
            return res;
        }

        private boolean isValid(String s) {
            int balance = 0;
            for (int i = 0; i < s.length(); i++) {
                balance += s.charAt(i) == '(' ? 1 : -1;
                if (balance < 0) {
                    return false;
                }
            }
            return balance == 0;
        }
    }

    private static void check(String name, List<String> actual, List<String> expected) {
        List<String> a = new ArrayList<>(actual);
        List<String> e = new ArrayList<>(expected);
        Collections.sort(a);
        Collections.sort(e);
        boolean ok = a.equals(e);
        if (ok) passed++; else failed++;
        System.out.println((ok ? "PASS" : "FAIL") + " " + name + " actualSize=" + a.size()
                + " actual=" + a + " expected=" + e);
    }
}
