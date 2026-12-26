/*
 * ============================================================
 * [必做] 0128. Longest Consecutive Sequence
 * 难度：Medium
 * 链接：https://leetcode.com/problems/longest-consecutive-sequence/
 * 模块：02 哈希表
 * 题型标签：HashSet · 连续序列
 * ============================================================
 *
 * 做题前先写 3 行（写在下面，不要只放在脑子里）：
 * 1) 暴力：排序后扫一遍数连续段，时间 O(n log n) / 空间 O(1)（不计排序栈）；
 *          或者对每个 x 都向后找 x+1、x+2…，时间 O(n²) / 空间 O(n)。
 * 2) 优化：把所有数放进 HashSet；只从「序列起点」x 开始扩展，
 *          即 set 中不存在 x-1 时才以 x 为起点统计长度。
 *          时间 O(n) / 空间 O(n)。
 * 3) 复杂度（摊销分析，不是"每个起点扫一遍"）：
 *          - 外层：每个不同的值做 1 次起点判断，共 n 次；
 *          - 成功扩展：各连续段互不重叠，Σ(段长-1) = n - 段数 ≤ n 次；
 *          - 失败检查：每段结束时 1 次，共 段数 ≤ n 次。
 *          总操作 ≤ 3n，故时间 O(n) / 空间 O(n)。
 *          反例：若去掉 x-1 判断、每个元素都向后展开，[1..n] 需
 *          n + (n-1) + … + 1 = n(n+1)/2，退化 O(n²)。
 *
 * 不变量：只有当 x-1 不在 set 中时，x 才可能是某段连续序列的第一个元素；
 *        从起点一路 +1 扩展，得到的长度就是该段完整长度。
 * 坑：数组可能为空；元素重复（遍历 set 而不是原数组，避免重复扩展）；
 *    只从起点扩展，否则每个元素都可能被重复扫，退化回 O(n²)。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m02_hash_table;

import java.util.HashSet;
import java.util.Set;

public class Q05_LeetCode_0128_Longest_Consecutive_Sequence {

    public static void main(String[] args) {
        Solution solution = new Solution();

        // 题面示例
        check(solution.longestConsecutive(new int[]{100, 4, 200, 1, 3, 2}), 4, "[100,4,200,1,3,2]");
        check(solution.longestConsecutive(new int[]{0, 3, 7, 2, 5, 8, 4, 6, 0, 1}), 9,
                "[0,3,7,2,5,8,4,6,0,1]");

        // 边界
        check(solution.longestConsecutive(new int[]{}), 0, "空数组");
        check(solution.longestConsecutive(new int[]{5}), 1, "单个元素");
        check(solution.longestConsecutive(new int[]{1, 2, 0, 1}), 3, "含重复元素");
        check(solution.longestConsecutive(new int[]{1, 1, 1, 1}), 1, "全部重复");
        check(solution.longestConsecutive(new int[]{-1, -2, -3, 0}), 4, "含负数与 0");
        check(solution.longestConsecutive(new int[]{-5, -4, -3}), 3, "全负数");
        check(solution.longestConsecutive(new int[]{2, 4, 6, 8}), 1, "全部不连续");
        check(solution.longestConsecutive(new int[]{Integer.MAX_VALUE, Integer.MIN_VALUE}), 1,
                "int 极值不相邻");
        check(solution.longestConsecutive(new int[]{Integer.MAX_VALUE - 1, Integer.MAX_VALUE}), 2,
                "int 上边界连续");

        // 暴力解法：同一批用例再跑一遍
        BruteForce brute = new BruteForce();
        check(brute.longestConsecutive(new int[]{100, 4, 200, 1, 3, 2}), 4, "[暴力] [100,4,200,1,3,2]");
        check(brute.longestConsecutive(new int[]{0, 3, 7, 2, 5, 8, 4, 6, 0, 1}), 9,
                "[暴力] [0,3,7,2,5,8,4,6,0,1]");
        check(brute.longestConsecutive(new int[]{}), 0, "[暴力] 空数组");
        check(brute.longestConsecutive(new int[]{5}), 1, "[暴力] 单个元素");
        check(brute.longestConsecutive(new int[]{1, 2, 0, 1}), 3, "[暴力] 含重复元素");
        check(brute.longestConsecutive(new int[]{1, 1, 1, 1}), 1, "[暴力] 全部重复");
        check(brute.longestConsecutive(new int[]{-1, -2, -3, 0}), 4, "[暴力] 含负数与 0");
        check(brute.longestConsecutive(new int[]{-5, -4, -3}), 3, "[暴力] 全负数");
        check(brute.longestConsecutive(new int[]{2, 4, 6, 8}), 1, "[暴力] 全部不连续");
        check(brute.longestConsecutive(new int[]{Integer.MAX_VALUE, Integer.MIN_VALUE}), 1,
                "[暴力] int 极值不相邻");
        check(brute.longestConsecutive(new int[]{Integer.MAX_VALUE - 1, Integer.MAX_VALUE}), 2,
                "[暴力] int 上边界连续");
    }

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public int longestConsecutive(int[] nums) {
            // 先去重入集合：后续存在性判断 O(1)
            Set<Integer> set = new HashSet<>();
            for (int x : nums) {
                set.add(x);
            }

            int best = 0;
            // 遍历 set 而不是 nums：重复元素不会重复作为起点
            for (int x : set) {
                // 只有 x-1 不存在时，x 才是序列起点；否则跳过，交给真正的起点去扩展。
                // 这一行是 O(n) 的关键：每段只有起点进入 while，避免同一段被重复扫描。
                if (set.contains(x - 1)) {
                    continue;
                }

                int cur = x;
                int len = 1;
                // 从起点一路 +1 扩展；cur == MAX_VALUE 时已是最后一个 int，不必再找后继。
                // 摊销：各段互不重叠，所有成功的 cur++ 合计 ≤ n；失败检查每段仅 1 次，共 ≤ n。
                while (cur != Integer.MAX_VALUE && set.contains(cur + 1)) {
                    cur++;
                    len++;
                }
                best = Math.max(best, len);
            }
            return best;
        }
    }

    // 暴力解法：排序后扫一遍数连续段；时间 O(n log n) / 空间 O(n)
    static class BruteForce {
        public int longestConsecutive(int[] nums) {
            if (nums.length == 0) {
                return 0;
            }
            int[] sorted = nums.clone();
            java.util.Arrays.sort(sorted);
            int best = 1;
            int cur = 1;
            for (int i = 1; i < sorted.length; i++) {
                if (sorted[i] == sorted[i - 1]) {
                    continue;
                }
                if ((long) sorted[i] == (long) sorted[i - 1] + 1) {
                    cur++;
                } else {
                    cur = 1;
                }
                best = Math.max(best, cur);
            }
            return best;
        }
    }

    private static void check(int actual, int expected, String label) {
        System.out.printf("%-24s actual=%-3d expected=%-3d %s%n",
                label, actual, expected, actual == expected ? "PASS" : "FAIL");
    }

}
