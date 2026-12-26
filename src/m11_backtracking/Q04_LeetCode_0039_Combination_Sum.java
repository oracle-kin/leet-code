/*
 * ============================================================
 * [必做] 0039. Combination Sum
 * 难度：Medium
 * 链接：https://leetcode.com/problems/combination-sum/
 * 模块：11 回溯
 * 题型标签：组合和 · 可重复
 * ============================================================
 *
 * 做题前先写 3 行（写在下面，不要只放在脑子里）：
 * 1) 暴力：DFS 枚举所有候选数的组合（每个数可重复选），收集和为 target 的组合 → 指数级
 * 2) 优化：先排序；回溯从 start 往后选（组合不重复），允许重复选当前数；c > remain 时剪枝 break
 * 3) 复杂度：时间 O(S·k)（S 为解的数量，最坏指数级） / 空间 O(target/min(candidates)) 递归深度
 *
 * 不变量：path 非递减；dfs(start, remain) 表示还需凑出 remain，只能选下标 >= start 的候选数。
 * 坑：允许重复选所以递归传 i 而不是 i+1；排序后 c[i] > remain 才能安全 break。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m11_backtracking;

import java.util.*;

public class Q04_LeetCode_0039_Combination_Sum {

    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) {
        Solution s = new Solution();
        check("example1 [2,3,6,7] target=7", s.combinationSum(new int[]{2, 3, 6, 7}, 7),
                List.of(List.of(2, 2, 3), List.of(7)));
        check("example2 [2,3,5] target=8", s.combinationSum(new int[]{2, 3, 5}, 8),
                List.of(List.of(2, 2, 2, 2), List.of(2, 3, 3), List.of(3, 5)));
        check("no solution [2] target=1", s.combinationSum(new int[]{2}, 1),
                List.of());
        check("reuse single [1] target=2", s.combinationSum(new int[]{1}, 2),
                List.of(List.of(1, 1)));
        check("two candidates [3,5] target=8", s.combinationSum(new int[]{3, 5}, 8),
                List.of(List.of(3, 5)));
        check("unsorted input [5,2,3] target=5", s.combinationSum(new int[]{5, 2, 3}, 5),
                List.of(List.of(2, 3), List.of(5)));

        // 暴力解法：同一批用例再跑一遍
        BruteForce brute = new BruteForce();
        check("[暴力] example1 [2,3,6,7] target=7", brute.combinationSum(new int[]{2, 3, 6, 7}, 7),
                List.of(List.of(2, 2, 3), List.of(7)));
        check("[暴力] example2 [2,3,5] target=8", brute.combinationSum(new int[]{2, 3, 5}, 8),
                List.of(List.of(2, 2, 2, 2), List.of(2, 3, 3), List.of(3, 5)));
        check("[暴力] no solution [2] target=1", brute.combinationSum(new int[]{2}, 1),
                List.of());
        check("[暴力] reuse single [1] target=2", brute.combinationSum(new int[]{1}, 2),
                List.of(List.of(1, 1)));
        check("[暴力] two candidates [3,5] target=8", brute.combinationSum(new int[]{3, 5}, 8),
                List.of(List.of(3, 5)));
        check("[暴力] unsorted input [5,2,3] target=5", brute.combinationSum(new int[]{5, 2, 3}, 5),
                List.of(List.of(2, 3), List.of(5)));

        System.out.println(failed == 0 ? "ALL PASS (" + passed + " cases)" : "FAILED " + failed + ", passed " + passed);
    }

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public List<List<Integer>> combinationSum(int[] candidates, int target) {
            int[] c = candidates.clone();
            Arrays.sort(c);
            List<List<Integer>> res = new ArrayList<>();
            dfs(c, 0, target, new ArrayList<>(), res);
            return res;
        }

        private void dfs(int[] c, int start, int remain, List<Integer> path, List<List<Integer>> res) {
            if (remain == 0) {
                res.add(new ArrayList<>(path));
                return;
            }
            for (int i = start; i < c.length; i++) {
                // 已排序：当前数已超过剩余目标，后面的更大，直接剪枝
                if (c[i] > remain) {
                    break;
                }
                path.add(c[i]);
                // 传 i 而不是 i+1：允许重复使用当前数
                dfs(c, i, remain - c[i], path, res);
                path.remove(path.size() - 1);
            }
        }
    }

    // 暴力解法：不排序不剪枝，DFS 按非递减下标枚举所有可重复选择的组合；时间 指数级 / 空间 O(target/min)
    static class BruteForce {
        public List<List<Integer>> combinationSum(int[] candidates, int target) {
            List<List<Integer>> res = new ArrayList<>();
            dfs(candidates, 0, target, new ArrayList<>(), res);
            return res;
        }

        private void dfs(int[] c, int start, int remain, List<Integer> path, List<List<Integer>> res) {
            if (remain == 0) {
                res.add(new ArrayList<>(path));
                return;
            }
            if (remain < 0) {
                return;
            }
            for (int i = start; i < c.length; i++) {
                path.add(c[i]);
                dfs(c, i, remain - c[i], path, res);
                path.remove(path.size() - 1);
            }
        }
    }

    // 组合内非递减，内部排序 + 外部排序做归一化
    private static List<List<Integer>> normalize(List<List<Integer>> lists) {
        List<List<Integer>> copy = new ArrayList<>();
        for (List<Integer> list : lists) {
            List<Integer> inner = new ArrayList<>(list);
            Collections.sort(inner);
            copy.add(inner);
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
