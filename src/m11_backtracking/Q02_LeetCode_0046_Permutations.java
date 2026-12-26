/*
 * ============================================================
 * [必做] 0046. Permutations
 * 难度：Medium
 * 链接：https://leetcode.com/problems/permutations/
 * 模块：11 回溯
 * 题型标签：排列 · used
 * ============================================================
 *
 * 做题前先写 3 行（写在下面，不要只放在脑子里）：
 * 1) 暴力：从空序列开始，每次从未使用的元素中挑一个放到下一位，直到长度 n → O(n·n!)
 * 2) 优化：回溯 + used 数组标记已选元素，递归填满 n 个位置后收集；每个排列只生成一次
 * 3) 复杂度：时间 O(n·n!) / 空间 O(n)（used 与 path，不计结果集）
 *
 * 不变量：path 中元素互不相同且长度等于递归深度；used[i] 标记 nums[i] 是否已在 path 中。
 * 坑：排列内部顺序有意义，归一化只能排序外层列表，不能排序每个排列内部。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m11_backtracking;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Q02_LeetCode_0046_Permutations {

    private static int passed = 0;
    private static int failed = 0;

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public List<List<Integer>> permute(int[] nums) {
            List<List<Integer>> res = new ArrayList<>();
            boolean[] used = new boolean[nums.length];
            dfs(nums, used, new ArrayList<>(), res);
            return res;
        }

        private void dfs(int[] nums, boolean[] used, List<Integer> path, List<List<Integer>> res) {
            if (path.size() == nums.length) {
                res.add(new ArrayList<>(path));
                return;
            }
            for (int i = 0; i < nums.length; i++) {
                if (used[i]) {
                    continue;
                }
                used[i] = true;
                path.add(nums[i]);
                dfs(nums, used, path, res);
                // 回溯：撤销选择
                path.remove(path.size() - 1);
                used[i] = false;
            }
        }
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        check("example [1,2,3]", s.permute(new int[]{1, 2, 3}),
                List.of(List.of(1, 2, 3), List.of(1, 3, 2), List.of(2, 1, 3),
                        List.of(2, 3, 1), List.of(3, 1, 2), List.of(3, 2, 1)));
        check("two elements [0,1]", s.permute(new int[]{0, 1}),
                List.of(List.of(0, 1), List.of(1, 0)));
        check("single [1]", s.permute(new int[]{1}), List.of(List.of(1)));
        check("negative + zero [-1,0,5]", s.permute(new int[]{-1, 0, 5}),
                List.of(List.of(-1, 0, 5), List.of(-1, 5, 0), List.of(0, -1, 5),
                        List.of(0, 5, -1), List.of(5, -1, 0), List.of(5, 0, -1)));

        // 暴力解法：同一批用例再跑一遍
        BruteForce brute = new BruteForce();
        check("[暴力] example [1,2,3]", brute.permute(new int[]{1, 2, 3}),
                List.of(List.of(1, 2, 3), List.of(1, 3, 2), List.of(2, 1, 3),
                        List.of(2, 3, 1), List.of(3, 1, 2), List.of(3, 2, 1)));
        check("[暴力] two elements [0,1]", brute.permute(new int[]{0, 1}),
                List.of(List.of(0, 1), List.of(1, 0)));
        check("[暴力] single [1]", brute.permute(new int[]{1}), List.of(List.of(1)));
        check("[暴力] negative + zero [-1,0,5]", brute.permute(new int[]{-1, 0, 5}),
                List.of(List.of(-1, 0, 5), List.of(-1, 5, 0), List.of(0, -1, 5),
                        List.of(0, 5, -1), List.of(5, -1, 0), List.of(5, 0, -1)));

        System.out.println(failed == 0 ? "ALL PASS (" + passed + " cases)" : "FAILED " + failed + ", passed " + passed);
    }

    // 暴力解法：把当前位与后续每个位置交换后递归枚举全部排列；时间 O(n·n!) / 空间 O(n)
    static class BruteForce {
        public List<List<Integer>> permute(int[] nums) {
            List<List<Integer>> res = new ArrayList<>();
            enumerate(nums.clone(), 0, res);
            return res;
        }

        private void enumerate(int[] a, int start, List<List<Integer>> res) {
            if (start == a.length) {
                List<Integer> perm = new ArrayList<>();
                for (int x : a) {
                    perm.add(x);
                }
                res.add(perm);
                return;
            }
            for (int i = start; i < a.length; i++) {
                swap(a, start, i);
                enumerate(a, start + 1, res);
                swap(a, start, i);
            }
        }

        private void swap(int[] a, int i, int j) {
            int t = a[i];
            a[i] = a[j];
            a[j] = t;
        }
    }

    // 排列内部有序；仅对结果集按字典序排序以忽略外层顺序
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
