/*
 * ============================================================
 * [必做] 0077. Combinations
 * 难度：Medium
 * 链接：https://leetcode.com/problems/combinations/
 * 模块：11 回溯
 * 题型标签：组合 · start
 * ============================================================
 *
 * 做题前先写 3 行（写在下面，不要只放在脑子里）：
 * 1) 暴力：DFS 枚举所有长度为 k 的递增下标组合，共 C(n,k) 个 → O(C(n,k)·k)
 * 2) 优化：回溯按 start 递增选数；剪枝：剩余可选数不足时提前结束循环
 * 3) 复杂度：时间 O(C(n,k)·k) / 空间 O(k)（递归栈与 path，不计结果集）
 *
 * 不变量：path 严格递增，dfs(start) 只从 start 开始选；剩余位置 = k - path.size()。
 * 坑：循环上界 n - (k - path.size()) + 1，例如 n=4,k=2 时第一层只能到 3，否则凑不够 k 个。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m11_backtracking;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Q03_LeetCode_0077_Combinations {

    private static int passed = 0;
    private static int failed = 0;

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public List<List<Integer>> combine(int n, int k) {
            List<List<Integer>> res = new ArrayList<>();
            dfs(1, n, k, new ArrayList<>(), res);
            return res;
        }

        private void dfs(int start, int n, int k, List<Integer> path, List<List<Integer>> res) {
            if (path.size() == k) {
                res.add(new ArrayList<>(path));
                return;
            }
            // 还需选 k - path.size() 个，i 最大只能到 n - need + 1
            int need = k - path.size();
            for (int i = start; i <= n - need + 1; i++) {
                path.add(i);
                dfs(i + 1, n, k, path, res);
                path.remove(path.size() - 1);
            }
        }
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        check("example n=4,k=2", s.combine(4, 2),
                List.of(List.of(1, 2), List.of(1, 3), List.of(1, 4),
                        List.of(2, 3), List.of(2, 4), List.of(3, 4)));
        check("n=1,k=1", s.combine(1, 1), List.of(List.of(1)));
        check("n=3,k=3", s.combine(3, 3), List.of(List.of(1, 2, 3)));
        check("n=5,k=1", s.combine(5, 1),
                List.of(List.of(1), List.of(2), List.of(3), List.of(4), List.of(5)));
        check("n=5,k=4", s.combine(5, 4),
                List.of(List.of(1, 2, 3, 4), List.of(1, 2, 3, 5), List.of(1, 2, 4, 5),
                        List.of(1, 3, 4, 5), List.of(2, 3, 4, 5)));

        // 暴力解法：同一批用例再跑一遍
        BruteForce brute = new BruteForce();
        check("[暴力] example n=4,k=2", brute.combine(4, 2),
                List.of(List.of(1, 2), List.of(1, 3), List.of(1, 4),
                        List.of(2, 3), List.of(2, 4), List.of(3, 4)));
        check("[暴力] n=1,k=1", brute.combine(1, 1), List.of(List.of(1)));
        check("[暴力] n=3,k=3", brute.combine(3, 3), List.of(List.of(1, 2, 3)));
        check("[暴力] n=5,k=1", brute.combine(5, 1),
                List.of(List.of(1), List.of(2), List.of(3), List.of(4), List.of(5)));
        check("[暴力] n=5,k=4", brute.combine(5, 4),
                List.of(List.of(1, 2, 3, 4), List.of(1, 2, 3, 5), List.of(1, 2, 4, 5),
                        List.of(1, 3, 4, 5), List.of(2, 3, 4, 5)));

        System.out.println(failed == 0 ? "ALL PASS (" + passed + " cases)" : "FAILED " + failed + ", passed " + passed);
    }

    // 暴力解法：对 1..n 逐个做「选 / 不选」，凑满 k 个时收集；时间 O(2^n) / 空间 O(n)
    static class BruteForce {
        public List<List<Integer>> combine(int n, int k) {
            List<List<Integer>> res = new ArrayList<>();
            pick(1, n, k, new ArrayList<>(), res);
            return res;
        }

        private void pick(int val, int n, int k, List<Integer> path, List<List<Integer>> res) {
            if (path.size() == k) {
                res.add(new ArrayList<>(path));
                return;
            }
            if (val > n) {
                return;
            }
            path.add(val);
            pick(val + 1, n, k, path, res);
            path.remove(path.size() - 1);
            pick(val + 1, n, k, path, res);
        }
    }

    private static List<List<Integer>> normalize(List<List<Integer>> lists) {
        List<List<Integer>> copy = new ArrayList<>();
        for (List<Integer> list : lists) {
            copy.add(new ArrayList<>(list));
        }
        Comparator<List<Integer>> cmp = (a, b) -> {
            int len = Math.min(a.size(), b.size());
            for (int i = 0; i < len; i++) {
                int c = Integer.compare(a.get(i), b.get(i));
                if (c != 0) {
                    return c;
                }
            }
            return Integer.compare(a.size(), b.size());
        };
        copy.sort(cmp);
        return copy;
    }

    private static void check(String name, List<List<Integer>> actual, List<List<Integer>> expected) {
        List<List<Integer>> a = normalize(actual);
        List<List<Integer>> e = normalize(expected);
        boolean ok = a.equals(e);
        if (ok) passed++; else failed++;
        System.out.println((ok ? "PASS" : "FAIL") + " " + name + " actual=" + a + " expected=" + e);
    }
}
