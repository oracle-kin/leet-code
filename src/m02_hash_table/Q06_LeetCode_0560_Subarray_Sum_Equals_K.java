/*
 * ============================================================
 * [必做] 0560. Subarray Sum Equals K
 * 难度：Medium
 * 链接：https://leetcode.com/problems/subarray-sum-equals-k/
 * 模块：02 哈希表
 * 题型标签：前缀和 + HashMap
 * ============================================================
 *
 * 做题前先写 3 行（写在下面，不要只放在脑子里）：
 * 1) 暴力：枚举左右端点 i、j，内层累加 nums[i..j] 求和；
 *          时间 O(n³) / 空间 O(1)。只枚举端点、用前缀和求区间和可降到 O(n²)。
 * 2) 优化：设 prefix[i] = nums[0..i-1] 之和，则子数组 (j, i] 的和为
 *          prefix[i] - prefix[j]。要求它等于 k，等价于 prefix[j] = prefix[i] - k。
 *          边扫边用 HashMap 记录「前缀和 → 出现次数」，对每个 i
 *          累加 map 中 prefix[i] - k 的次数。时间 O(n) / 空间 O(n)。
 * 3) 复杂度：时间 O(n)（哈希平均 O(1) 查找/插入，最坏 O(n²)）/ 空间 O(n)。
 *
 * 不变量：扫描到下标 i 时，map 里恰好是 prefix[0..i] 的频次表，
 *        且不含 prefix[i+1] 及其之后的值（靠「先查后存」保证）。
 *        因此 count += freq(prefix[i+1] - k) 统计的正是所有 j ≤ i 的合法子数组。
 * 坑：
 *  - 必须统计「出现次数」而不是「是否存在」：相同前缀和会出现多次（如 [0,0]）。
 *  - 必须先查后存：否则 k == 0 时当前前缀会与自己配对，凭空多出一个子数组。
 *  - 初始化 map.put(0, 1)：空前缀，用来处理从下标 0 开始的子数组。
 *  - 数组含负数时窗口和不再单调，不能用滑动窗口，只能前缀和 + 哈希。
 *  - 本题 n ≤ 2·10⁴、|nums[i]| ≤ 1000，前缀和绝对值 ≤ 2·10⁷，int 安全；
 *    若数值范围更大需改用 long 存前缀和。答案最多 n(n+1)/2 ≈ 2·10⁸，int 也够。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m02_hash_table;

import java.util.HashMap;
import java.util.Map;

public class Q06_LeetCode_0560_Subarray_Sum_Equals_K {

    public static void main(String[] args) {
        Solution solution = new Solution();

        // 题面示例
        check(solution.subarraySum(new int[]{1, 1, 1}, 2), 2, "[1,1,1], k=2");
        check(solution.subarraySum(new int[]{1, 2, 3}, 3), 2, "[1,2,3], k=3");
        check(solution.subarraySum(new int[]{3, 4, 7, 2, -3, 1, 4, 2}, 7), 4,
                "题面长例, k=7");

        // 边界
        check(solution.subarraySum(new int[]{1}, 0), 0, "单元素不匹配");
        check(solution.subarraySum(new int[]{1}, 1), 1, "单元素匹配");
        check(solution.subarraySum(new int[]{0}, 0), 1, "单个 0, k=0");
        check(solution.subarraySum(new int[]{0, 0, 0, 0}, 0), 10, "全 0, k=0（重复前缀和）");
        check(solution.subarraySum(new int[]{1, -1, 0}, 0), 3, "含负数与 0");
        check(solution.subarraySum(new int[]{-1, -1, 1}, 0), 1, "全负数附近 k=0");
        check(solution.subarraySum(new int[]{1, 2, 1, 2, 1}, 3), 4, "交替值多解");
        check(solution.subarraySum(new int[]{-3, -2, -1}, -3), 2, "全负数");
        check(solution.subarraySum(new int[]{1000, -1000, 1000}, 1000), 3, "正负相消");

        // 暴力解法：同一批用例再跑一遍
        BruteForce brute = new BruteForce();
        check(brute.subarraySum(new int[]{1, 1, 1}, 2), 2, "[暴力] [1,1,1], k=2");
        check(brute.subarraySum(new int[]{1, 2, 3}, 3), 2, "[暴力] [1,2,3], k=3");
        check(brute.subarraySum(new int[]{3, 4, 7, 2, -3, 1, 4, 2}, 7), 4,
                "[暴力] 题面长例, k=7");
        check(brute.subarraySum(new int[]{1}, 0), 0, "[暴力] 单元素不匹配");
        check(brute.subarraySum(new int[]{1}, 1), 1, "[暴力] 单元素匹配");
        check(brute.subarraySum(new int[]{0}, 0), 1, "[暴力] 单个 0, k=0");
        check(brute.subarraySum(new int[]{0, 0, 0, 0}, 0), 10, "[暴力] 全 0, k=0（重复前缀和）");
        check(brute.subarraySum(new int[]{1, -1, 0}, 0), 3, "[暴力] 含负数与 0");
        check(brute.subarraySum(new int[]{-1, -1, 1}, 0), 1, "[暴力] 全负数附近 k=0");
        check(brute.subarraySum(new int[]{1, 2, 1, 2, 1}, 3), 4, "[暴力] 交替值多解");
        check(brute.subarraySum(new int[]{-3, -2, -1}, -3), 2, "[暴力] 全负数");
        check(brute.subarraySum(new int[]{1000, -1000, 1000}, 1000), 3, "[暴力] 正负相消");
    }

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public int subarraySum(int[] nums, int k) {
            // 前缀和 -> 出现次数（注意是次数，不是是否存在）
            Map<Integer, Integer> prefixCount = new HashMap<>();
            // 空前缀：sum == k 的子数组会命中它
            prefixCount.put(0, 1);

            int sum = 0;
            int count = 0;
            for (int x : nums) {
                sum += x;

                // 结束于当前位置、和为 k 的子数组数 = 此前出现过 sum - k 的次数。
                // 先查：此时 map 里只有 j < 当前下标的前缀，不会把自己算进去。
                count += prefixCount.getOrDefault(sum - k, 0);

                // 后存：把当前前缀和加入频次表，供后面的位置使用。
                prefixCount.merge(sum, 1, Integer::sum);
            }
            return count;
        }
    }

    // 暴力解法：枚举左右端点 i、j，内层累加 nums[i..j] 求和；时间 O(n³) / 空间 O(1)
    static class BruteForce {
        public int subarraySum(int[] nums, int k) {
            int count = 0;
            for (int i = 0; i < nums.length; i++) {
                for (int j = i; j < nums.length; j++) {
                    int sum = 0;
                    for (int p = i; p <= j; p++) {
                        sum += nums[p];
                    }
                    if (sum == k) {
                        count++;
                    }
                }
            }
            return count;
        }
    }

    private static void check(int actual, int expected, String label) {
        System.out.printf("%-28s actual=%-4d expected=%-4d %s%n",
                label, actual, expected, actual == expected ? "PASS" : "FAIL");
    }

}
