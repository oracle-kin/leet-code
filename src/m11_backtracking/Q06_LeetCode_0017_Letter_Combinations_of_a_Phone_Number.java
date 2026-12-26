/*
 * ============================================================
 * [必做] 0017. Letter Combinations of a Phone Number
 * 难度：Medium
 * 链接：https://leetcode.com/problems/letter-combinations-of-a-phone-number/
 * 模块：11 回溯
 * 题型标签：电话号 · 多叉树
 * ============================================================
 *
 * 做题前先写 3 行（写在下面，不要只放在脑子里）：
 * 1) 暴力：按每个数字的字母集合逐位做笛卡尔积（多重循环/队列展开） → O(4^n·n)
 * 2) 优化：回溯按位枚举当前数字对应的字母，到 digits 末尾收集；每个合法组合只生成一次
 * 3) 复杂度：时间 O(4^n·n)（n 为 digits 长度） / 空间 O(n) 递归栈与 path（不计结果集）
 *
 * 不变量：path 长度 == 当前处理到的数字下标；每一层只取该数字映射的字母。
 * 坑：digits 为空返回空列表（不是 [""]）；7 和 9 对应 4 个字母，别少写。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m11_backtracking;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Q06_LeetCode_0017_Letter_Combinations_of_a_Phone_Number {

    private static int passed = 0;
    private static int failed = 0;

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        private static final String[] LETTERS = {
                "", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"
        };

        public List<String> letterCombinations(String digits) {
            List<String> res = new ArrayList<>();
            if (digits == null || digits.isEmpty()) {
                return res;
            }
            dfs(digits, 0, new StringBuilder(), res);
            return res;
        }

        private void dfs(String digits, int index, StringBuilder path, List<String> res) {
            if (index == digits.length()) {
                res.add(path.toString());
                return;
            }
            String letters = LETTERS[digits.charAt(index) - '0'];
            for (int i = 0; i < letters.length(); i++) {
                path.append(letters.charAt(i));
                dfs(digits, index + 1, path, res);
                path.deleteCharAt(path.length() - 1);
            }
        }
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        check("example \"23\"", s.letterCombinations("23"),
                List.of("ad", "ae", "af", "bd", "be", "bf", "cd", "ce", "cf"));
        check("empty string", s.letterCombinations(""), List.of());
        check("single digit \"2\"", s.letterCombinations("2"),
                List.of("a", "b", "c"));
        check("four letters \"7\"", s.letterCombinations("7"),
                List.of("p", "q", "r", "s"));
        check("four letters \"9\"", s.letterCombinations("9"),
                List.of("w", "x", "y", "z"));
        check("two four-letter digits \"79\"", s.letterCombinations("79"),
                List.of("pw", "px", "py", "pz", "qw", "qx", "qy", "qz",
                        "rw", "rx", "ry", "rz", "sw", "sx", "sy", "sz"));

        // 暴力解法：同一批用例再跑一遍
        BruteForce brute = new BruteForce();
        check("[暴力] example \"23\"", brute.letterCombinations("23"),
                List.of("ad", "ae", "af", "bd", "be", "bf", "cd", "ce", "cf"));
        check("[暴力] empty string", brute.letterCombinations(""), List.of());
        check("[暴力] single digit \"2\"", brute.letterCombinations("2"),
                List.of("a", "b", "c"));
        check("[暴力] four letters \"7\"", brute.letterCombinations("7"),
                List.of("p", "q", "r", "s"));
        check("[暴力] four letters \"9\"", brute.letterCombinations("9"),
                List.of("w", "x", "y", "z"));
        check("[暴力] two four-letter digits \"79\"", brute.letterCombinations("79"),
                List.of("pw", "px", "py", "pz", "qw", "qx", "qy", "qz",
                        "rw", "rx", "ry", "rz", "sw", "sx", "sy", "sz"));

        System.out.println(failed == 0 ? "ALL PASS (" + passed + " cases)" : "FAILED " + failed + ", passed " + passed);
    }

    // 暴力解法：逐位做笛卡尔积，每读一个数字就把当前所有前缀扩展成新列表；时间 O(4^n·n) / 空间 O(4^n·n)
    static class BruteForce {
        private static final String[] LETTERS = {
                "", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"
        };

        public List<String> letterCombinations(String digits) {
            if (digits == null || digits.isEmpty()) {
                return new ArrayList<>();
            }
            List<String> res = new ArrayList<>();
            res.add("");
            for (int i = 0; i < digits.length(); i++) {
                String letters = LETTERS[digits.charAt(i) - '0'];
                List<String> next = new ArrayList<>();
                for (String prefix : res) {
                    for (int j = 0; j < letters.length(); j++) {
                        next.add(prefix + letters.charAt(j));
                    }
                }
                res = next;
            }
            return res;
        }
    }

    private static void check(String name, List<String> actual, List<String> expected) {
        List<String> a = new ArrayList<>(actual);
        List<String> e = new ArrayList<>(expected);
        Collections.sort(a);
        Collections.sort(e);
        boolean ok = a.equals(e);
        if (ok) passed++; else failed++;
        System.out.println((ok ? "PASS" : "FAIL") + " " + name + " actual=" + a + " expected=" + e);
    }
}
