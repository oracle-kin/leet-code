/*
 * ============================================================
 * [必做] 0041. First Missing Positive
 * 难度：Hard
 * 链接：https://leetcode.com/problems/first-missing-positive/
 * 模块：17 高频混合
 * 题型标签：原地哈希 · 下标映射
 * ============================================================
 *
 * 做题前先写 3 行：
 * 1) 暴力：HashSet 存所有正整数，从 1 递增检查缺失 → O(n) 时间 / O(n) 空间。
 * 2) 优化：原地哈希：长度为 n 的数组只能容纳 1..n；把值 v ∈ [1,n] 交换到下标 v-1 处，
 *          使 nums[v-1] == v；再从前往后找第一个 nums[i] != i+1，否则答案是 n+1。
 * 3) 复杂度：时间 O(n)（每次交换至少让一个元素归位，总交换 O(n)）/ 空间 O(1)。
 *
 * 不变量：迭代结束时，所有本应在数组内的值 v（1<=v<=n）若存在于原数组，都满足 nums[v-1]==v。
 * 坑：while 交换条件要排除越界值（<=0 或 >n）和「目标位置已经是相同值」（重复值），否则死循环；
 *     答案可能是 n+1（1..n 全齐）；空数组在约束外但可返回 1。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m17_high_frequency_mixed;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class Q12_LeetCode_0041_First_Missing_Positive {

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public int firstMissingPositive(int[] nums) {
            int n = nums.length;
            for (int i = 0; i < n; i++) {
                // 把 nums[i] 归位到下标 nums[i]-1；用 while 处理换回来的新值
                while (nums[i] >= 1 && nums[i] <= n && nums[nums[i] - 1] != nums[i]) {
                    int target = nums[i] - 1;
                    int tmp = nums[i];
                    nums[i] = nums[target];
                    nums[target] = tmp;
                }
            }
            // 第一个没有正确归位的位置 i，对应的正整数 i+1 就是缺失值
            for (int i = 0; i < n; i++) {
                if (nums[i] != i + 1) {
                    return i + 1;
                }
            }
            // 1..n 全部出现，答案是 n+1
            return n + 1;
        }
    }

    public static void main(String[] args) {
        Solution solution = new Solution();

        // 题面示例
        check(solution, new int[]{1, 2, 0}, 3, new int[]{1, 2, 0}, "示例 [1,2,0]");
        check(solution, new int[]{3, 4, -1, 1}, 2, new int[]{1, -1, 3, 4}, "示例 [3,4,-1,1]");
        check(solution, new int[]{7, 8, 9, 11, 12}, 1, new int[]{7, 8, 9, 11, 12}, "示例 全大于 n");

        // 边界：负数、0、重复、1..n 全齐、单元素、逆序
        check(solution, new int[]{-1, -2}, 1, new int[]{-1, -2}, "全负数");
        check(solution, new int[]{0}, 1, new int[]{0}, "单 0");
        check(solution, new int[]{1}, 2, new int[]{1}, "单 1 -> 缺 2");
        check(solution, new int[]{2}, 1, new int[]{2}, "单 2 -> 缺 1");
        check(solution, new int[]{1, 1}, 2, new int[]{1, 1}, "重复 [1,1]");
        check(solution, new int[]{2, 2}, 1, new int[]{2, 2}, "重复 [2,2]");
        check(solution, new int[]{1, 2, 3, 4, 5}, 6, new int[]{1, 2, 3, 4, 5}, "1..n 全齐 -> n+1");
        check(solution, new int[]{5, 4, 3, 2, 1}, 6, new int[]{1, 2, 3, 4, 5}, "逆序全齐");
        check(solution, new int[]{3, 1, 2}, 4, new int[]{1, 2, 3}, "乱序全齐");
        check(solution, new int[]{2, 1, 3}, 4, new int[]{1, 2, 3}, "相邻交换全齐");
        check(solution, new int[]{1, 2, 0, 4}, 3, new int[]{1, 2, 0, 4}, "缺 3");
        check(solution, new int[]{2, 0, 1}, 3, new int[]{1, 2, 0}, "含 0 乱序 [2,0,1]");
        check(solution, new int[]{-1, 4, 2, 1, 3}, 5, new int[]{1, 2, 3, 4, -1}, "含负数的全齐");
        check(solution, new int[]{2, 2, 2}, 1, new int[]{2, 2, 2}, "全重复 2");

        // 暴力解法：同一批用例再跑一遍（暴力版不修改数组，仅校验返回值）
        BruteForce brute = new BruteForce();
        check(brute, new int[]{1, 2, 0}, 3, "[暴力] 示例 [1,2,0]");
        check(brute, new int[]{3, 4, -1, 1}, 2, "[暴力] 示例 [3,4,-1,1]");
        check(brute, new int[]{7, 8, 9, 11, 12}, 1, "[暴力] 示例 全大于 n");
        check(brute, new int[]{-1, -2}, 1, "[暴力] 全负数");
        check(brute, new int[]{0}, 1, "[暴力] 单 0");
        check(brute, new int[]{1}, 2, "[暴力] 单 1 -> 缺 2");
        check(brute, new int[]{2}, 1, "[暴力] 单 2 -> 缺 1");
        check(brute, new int[]{1, 1}, 2, "[暴力] 重复 [1,1]");
        check(brute, new int[]{2, 2}, 1, "[暴力] 重复 [2,2]");
        check(brute, new int[]{1, 2, 3, 4, 5}, 6, "[暴力] 1..n 全齐 -> n+1");
        check(brute, new int[]{5, 4, 3, 2, 1}, 6, "[暴力] 逆序全齐");
        check(brute, new int[]{3, 1, 2}, 4, "[暴力] 乱序全齐");
        check(brute, new int[]{2, 1, 3}, 4, "[暴力] 相邻交换全齐");
        check(brute, new int[]{1, 2, 0, 4}, 3, "[暴力] 缺 3");
        check(brute, new int[]{2, 0, 1}, 3, "[暴力] 含 0 乱序 [2,0,1]");
        check(brute, new int[]{-1, 4, 2, 1, 3}, 5, "[暴力] 含负数的全齐");
        check(brute, new int[]{2, 2, 2}, 1, "[暴力] 全重复 2");

        summary();
    }

    private static int passed = 0;
    private static int failed = 0;

    /**
     * 暴力解法不修改数组，只校验返回值。
     */
    private static void check(BruteForce brute, int[] input, int expected, String label) {
        int actual = brute.firstMissingPositive(input.clone());
        boolean ok = actual == expected;
        if (ok) passed++;
        else failed++;
        System.out.printf("%-32s result=%-3d (exp %-3d) %s%n",
                label, actual, expected, ok ? "PASS" : "FAIL");
    }

    /** 校验返回值，并同时校验原地交换后的数组内容。 */
    private static void check(Solution solution, int[] input, int expected,
                              int[] expectedArr, String label) {
        int[] actualArr = input.clone();
        int actual = solution.firstMissingPositive(actualArr);
        boolean ok = actual == expected && Arrays.equals(actualArr, expectedArr);
        if (ok) passed++; else failed++;
        System.out.printf("%-32s result=%-3d (exp %-3d) arr=%-20s %s%n",
                label, actual, expected, Arrays.toString(actualArr), ok ? "PASS" : "FAIL");
        if (!ok) {
            System.out.println("  expected arr=" + Arrays.toString(expectedArr));
        }
    }

    // 暴力解法：HashSet 存所有正整数，从 1 开始递增检查缺失值（不修改原数组）。
    // 时间 O(n) / 空间 O(n)。
    static class BruteForce {
        public int firstMissingPositive(int[] nums) {
            Set<Integer> present = new HashSet<>();
            for (int num : nums) {
                if (num > 0) {
                    present.add(num);
                }
            }
            int candidate = 1;
            while (present.contains(candidate)) {
                candidate++;
            }
            return candidate;
        }
    }

    private static void summary() {
        System.out.println(failed == 0 ? "ALL PASS (" + passed + " cases)"
                : "FAILURES: " + failed + " failed / " + (passed + failed) + " cases");
    }
}
