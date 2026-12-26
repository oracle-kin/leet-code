/*
 * ============================================================
 * [必做] 0001. Two Sum
 * 难度：Easy
 * 链接：https://leetcode.com/problems/two-sum/
 * 模块：02 哈希表
 * 题型标签：HashMap · 补数
 * ============================================================
 *
 * 做题前先写 3 行（写在下面，不要只放在脑子里）：
 * 1) 暴力：固定 i，再对每个 j > i 检查 nums[i] + nums[j] == target。
 *          时间 O(n²) / 空间 O(1)。
 * 2) 优化：边遍历边把「值 → 下标」存进 HashMap；对当前 nums[i]，
 *          先查补数 target - nums[i] 是否出现过，出现过即返回。
 *          每个元素只扫一次，时间 O(n) / 空间 O(n)。
 * 3) 复杂度：时间 O(n) / 空间 O(n)。
 *
 * 不变量：map 中只保存当前下标之前出现过的元素（值 → 下标），
 *        因此查到的补数下标一定 != 当前下标，不会重复使用同一元素。
 * 坑：必须先查后存；题目保证恰好一个答案；返回下标而不是值。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m02_hash_table;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class Q03_LeetCode_0001_Two_Sum {

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public int[] twoSum(int[] nums, int target) {
            // 值 -> 下标
            Map<Integer, Integer> seen = new HashMap<>();

            for (int i = 0; i < nums.length; i++) {
                int need = target - nums[i];

                // 先查：补数在之前出现过，说明找到了答案
                if (seen.containsKey(need)) {
                    return new int[]{seen.get(need), i};
                }

                // 后存：保留当前元素下标，供后续元素查找
                seen.put(nums[i], i);
            }

            // 题目保证有解；这里仅为编译
            return new int[]{-1, -1};
        }
    }

    public static void main(String[] args) {
        Solution solution = new Solution();
        BruteForce brute = new BruteForce();

        // 题面示例
        check(solution.twoSum(new int[]{2, 7, 11, 15}, 9), new int[]{0, 1}, "[2,7,11,15], 9");
        check(solution.twoSum(new int[]{3, 2, 4}, 6), new int[]{1, 2}, "[3,2,4], 6");
        check(solution.twoSum(new int[]{3, 3}, 6), new int[]{0, 1}, "[3,3], 6");

        // 边界
        check(solution.twoSum(new int[]{-3, 4, 3, 90}, 0), new int[]{0, 2}, "负数 + 相消为 0");
        check(solution.twoSum(new int[]{0, 4, 3, 0}, 0), new int[]{0, 3}, "含 0 的两数之和");
        check(solution.twoSum(new int[]{-1, -2, -3, -4, -5}, -8), new int[]{2, 4}, "全负数");
        check(solution.twoSum(new int[]{1, 2}, 3), new int[]{0, 1}, "最短数组（n=2）");
        check(solution.twoSum(new int[]{5, 75, 25}, 100), new int[]{1, 2}, "大数 + 小数");

        // 暴力解法：同一批用例再跑一遍
        check(brute.twoSum(new int[]{2, 7, 11, 15}, 9), new int[]{0, 1}, "[暴力] [2,7,11,15], 9");
        check(brute.twoSum(new int[]{3, 2, 4}, 6), new int[]{1, 2}, "[暴力] [3,2,4], 6");
        check(brute.twoSum(new int[]{3, 3}, 6), new int[]{0, 1}, "[暴力] [3,3], 6");
        check(brute.twoSum(new int[]{-3, 4, 3, 90}, 0), new int[]{0, 2}, "[暴力] 负数 + 相消为 0");
        check(brute.twoSum(new int[]{0, 4, 3, 0}, 0), new int[]{0, 3}, "[暴力] 含 0 的两数之和");
        check(brute.twoSum(new int[]{-1, -2, -3, -4, -5}, -8), new int[]{2, 4}, "[暴力] 全负数");
        check(brute.twoSum(new int[]{1, 2}, 3), new int[]{0, 1}, "[暴力] 最短数组（n=2）");
        check(brute.twoSum(new int[]{5, 75, 25}, 100), new int[]{1, 2}, "[暴力] 大数 + 小数");
    }

    // 暴力解法：固定 i，枚举所有 j > i，检查 nums[i] + nums[j] == target。
    // 时间 O(n²) / 空间 O(1)。
    static class BruteForce {
        public int[] twoSum(int[] nums, int target) {
            for (int i = 0; i < nums.length; i++) {
                for (int j = i + 1; j < nums.length; j++) {
                    if (nums[i] + nums[j] == target) {
                        return new int[]{i, j};
                    }
                }
            }
            return new int[]{-1, -1};
        }
    }

    private static void check(int[] actual, int[] expected, String label) {
        // 答案下标顺序不唯一，排序后比较
        int[] a = actual.clone();
        int[] e = expected.clone();
        Arrays.sort(a);
        Arrays.sort(e);
        boolean pass = Arrays.equals(a, e);
        System.out.printf("%-28s actual=%-10s expected=%-10s %s%n",
                label, Arrays.toString(actual), Arrays.toString(expected), pass ? "PASS" : "FAIL");
    }

}
