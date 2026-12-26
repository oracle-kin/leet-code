/*
 * ============================================================
 * [必做] 0090. Subsets II
 * 难度：Medium
 * 链接：https://leetcode.com/problems/subsets-ii/
 * 模块：11 回溯
 * 题型标签：子集 II · 去重
 * ============================================================
 *
 * 做题前先写 3 行（写在下面，不要只放在脑子里）：
 * 1) 暴力：生成所有 2^n 个子集后放入 Set 去重 → O(n·2^n)
 * 2) 优化：先排序让相同元素相邻；回溯时同一层若当前值与前一个相同则跳过，避免产生重复子集
 * 3) 复杂度：时间 O(n·2^n)（去重后子集数量级） / 空间 O(n) 递归栈（不计结果集）
 *
 * 不变量：同一递归层（相同 start）只选一次相同数值；排序保证重复值相邻可判重。
 * 坑：判重条件是 i > start && nums[i] == nums[i-1]，不能写成 i > 0，否则会误跳不同层的合法选择。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m11_backtracking;

import java.util.*;

public class Q05_LeetCode_0090_Subsets_II {

    private static int passed = 0;
    private static int failed = 0;

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public List<List<Integer>> subsetsWithDup(int[] nums) {
            int[] a = nums.clone();
            Arrays.sort(a);
            List<List<Integer>> res = new ArrayList<>();
            dfs(a, 0, new ArrayList<>(), res);
            return res;
        }

        private void dfs(int[] nums, int start, List<Integer> path, List<List<Integer>> res) {
            res.add(new ArrayList<>(path));
            for (int i = start; i < nums.length; i++) {
                // 同一层跳过重复值，避免生成重复子集
                if (i > start && nums[i] == nums[i - 1]) {
                    continue;
                }
                path.add(nums[i]);
                dfs(nums, i + 1, path, res);
                path.remove(path.size() - 1);
            }
        }
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        check("example [1,2,2]", s.subsetsWithDup(new int[]{1, 2, 2}),
                List.of(List.of(), List.of(1), List.of(1, 2), List.of(1, 2, 2),
                        List.of(2), List.of(2, 2)));
        check("single [0]", s.subsetsWithDup(new int[]{0}),
                List.of(List.of(), List.of(0)));
        check("all equal [1,1,1]", s.subsetsWithDup(new int[]{1, 1, 1}),
                List.of(List.of(), List.of(1), List.of(1, 1), List.of(1, 1, 1)));
        check("unsorted [4,1,4]", s.subsetsWithDup(new int[]{4, 1, 4}),
                List.of(List.of(), List.of(1), List.of(1, 4), List.of(1, 4, 4),
                        List.of(4), List.of(4, 4)));
        check("negative duplicates [-1,-1,2]", s.subsetsWithDup(new int[]{-1, -1, 2}),
                List.of(List.of(), List.of(-1), List.of(-1, -1), List.of(-1, -1, 2),
                        List.of(-1, 2), List.of(2)));

        // 暴力解法：同一批用例再跑一遍
        BruteForce brute = new BruteForce();
        check("[暴力] example [1,2,2]", brute.subsetsWithDup(new int[]{1, 2, 2}),
                List.of(List.of(), List.of(1), List.of(1, 2), List.of(1, 2, 2),
                        List.of(2), List.of(2, 2)));
        check("[暴力] single [0]", brute.subsetsWithDup(new int[]{0}),
                List.of(List.of(), List.of(0)));
        check("[暴力] all equal [1,1,1]", brute.subsetsWithDup(new int[]{1, 1, 1}),
                List.of(List.of(), List.of(1), List.of(1, 1), List.of(1, 1, 1)));
        check("[暴力] unsorted [4,1,4]", brute.subsetsWithDup(new int[]{4, 1, 4}),
                List.of(List.of(), List.of(1), List.of(1, 4), List.of(1, 4, 4),
                        List.of(4), List.of(4, 4)));
        check("[暴力] negative duplicates [-1,-1,2]", brute.subsetsWithDup(new int[]{-1, -1, 2}),
                List.of(List.of(), List.of(-1), List.of(-1, -1), List.of(-1, -1, 2),
                        List.of(-1, 2), List.of(2)));

        System.out.println(failed == 0 ? "ALL PASS (" + passed + " cases)" : "FAILED " + failed + ", passed " + passed);
    }

    // 暴力解法：枚举 0..2^n-1 的所有子集，排序后放入 Set 去重；时间 O(n·2^n) / 空间 O(2^n)
    static class BruteForce {
        public List<List<Integer>> subsetsWithDup(int[] nums) {
            Set<List<Integer>> seen = new HashSet<>();
            int n = nums.length;
            for (int mask = 0; mask < (1 << n); mask++) {
                List<Integer> subset = new ArrayList<>();
                for (int i = 0; i < n; i++) {
                    if ((mask & (1 << i)) != 0) {
                        subset.add(nums[i]);
                    }
                }
                Collections.sort(subset);
                seen.add(subset);
            }
            return new ArrayList<>(seen);
        }
    }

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
