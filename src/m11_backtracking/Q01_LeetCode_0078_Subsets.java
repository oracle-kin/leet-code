/*
 * ============================================================
 * [必做] 0078. Subsets
 * 难度：Medium
 * 链接：https://leetcode.com/problems/subsets/
 * 模块：11 回溯
 * 题型标签：子集 · 选/不选
 * ============================================================
 *
 * 做题前先写 3 行（写在下面，不要只放在脑子里）：
 * 1) 暴力：枚举 0..2^n-1 的所有位掩码，按位把元素加入子集 → O(n·2^n)
 * 2) 优化：回溯 DFS，每个位置做「选 / 不选」；只从当前下标往后选，每个子集恰好生成一次
 * 3) 复杂度：时间 O(n·2^n) / 空间 O(n)（递归栈与 path，不计结果集）
 *
 * 不变量：dfs(index) 时 path 是当前已选元素；只递归 index 之后的元素，保证不重复。
 * 坑：加入结果必须拷贝 new ArrayList<>(path)；空数组返回 [[]]。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m11_backtracking;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Q01_LeetCode_0078_Subsets {

    private static int passed = 0;
    private static int failed = 0;

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public List<List<Integer>> subsets(int[] nums) {
            List<List<Integer>> res = new ArrayList<>();
            List<Integer> path = new ArrayList<>();
            dfs(nums, 0, path, res);
            return res;
        }

        private void dfs(int[] nums, int index, List<Integer> path, List<List<Integer>> res) {
            // 每个节点对应一个完整子集
            res.add(new ArrayList<>(path));
            for (int i = index; i < nums.length; i++) {
                path.add(nums[i]);
                dfs(nums, i + 1, path, res);
                path.remove(path.size() - 1);
            }
        }
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        check("example [1,2,3]", s.subsets(new int[]{1, 2, 3}),
                List.of(List.of(), List.of(1), List.of(1, 2), List.of(1, 2, 3),
                        List.of(1, 3), List.of(2), List.of(2, 3), List.of(3)));
        check("empty array", s.subsets(new int[]{}), List.of(List.of()));
        check("single [0]", s.subsets(new int[]{0}), List.of(List.of(), List.of(0)));
        check("single negative [-5]", s.subsets(new int[]{-5}), List.of(List.of(), List.of(-5)));
        check("two elements [1,2]", s.subsets(new int[]{1, 2}),
                List.of(List.of(), List.of(1), List.of(1, 2), List.of(2)));

        // 暴力解法：同一批用例再跑一遍
        BruteForce brute = new BruteForce();
        check("[暴力] example [1,2,3]", brute.subsets(new int[]{1, 2, 3}),
                List.of(List.of(), List.of(1), List.of(1, 2), List.of(1, 2, 3),
                        List.of(1, 3), List.of(2), List.of(2, 3), List.of(3)));
        check("[暴力] empty array", brute.subsets(new int[]{}), List.of(List.of()));
        check("[暴力] single [0]", brute.subsets(new int[]{0}), List.of(List.of(), List.of(0)));
        check("[暴力] single negative [-5]", brute.subsets(new int[]{-5}), List.of(List.of(), List.of(-5)));
        check("[暴力] two elements [1,2]", brute.subsets(new int[]{1, 2}),
                List.of(List.of(), List.of(1), List.of(1, 2), List.of(2)));

        System.out.println(failed == 0 ? "ALL PASS (" + passed + " cases)" : "FAILED " + failed + ", passed " + passed);
    }

    // 暴力解法：枚举 0..2^n-1 的所有位掩码，按位把元素加入子集；时间 O(n·2^n) / 空间 O(n)
    static class BruteForce {
        public List<List<Integer>> subsets(int[] nums) {
            int n = nums.length;
            List<List<Integer>> res = new ArrayList<>();
            for (int mask = 0; mask < (1 << n); mask++) {
                List<Integer> subset = new ArrayList<>();
                for (int i = 0; i < n; i++) {
                    if ((mask & (1 << i)) != 0) {
                        subset.add(nums[i]);
                    }
                }
                res.add(subset);
            }
            return res;
        }
    }

    // 子集内与子集间都无序：内部排序 + 外部按字典序排序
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
