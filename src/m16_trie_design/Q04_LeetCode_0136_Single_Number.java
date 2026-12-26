/*
 * ============================================================
 * [必做] 0136. Single Number
 * 难度：Easy
 * 链接：https://leetcode.com/problems/single-number/
 * 模块：16 Trie与设计
 * 题型标签：位运算 · XOR
 * ============================================================
 *
 * 做题前先写 3 行：
 * 1) 暴力：HashMap 计数或排序后找出现一次的数 → 时间 O(n) / O(n log n)，空间 O(n) 或排序栈。
 * 2) 优化：所有元素异或；相同数异或为 0，0 与任何数异或不变，交换/结合律保证只留下落单的数。
 * 3) 复杂度：时间 O(n) / 空间 O(1)。
 *
 * 不变量：遍历到第 i 个元素后，xor 等于 nums[0..i] 中出现奇数次的元素异或和；
 *        本题只有目标数出现奇数次（1 次），其余均出现偶数次（2 次）。
 * 坑：不要用「异或 + 下标」等多余技巧；负数同样适用；单元素直接返回自身。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m16_trie_design;

import java.util.HashMap;
import java.util.Map;

public class Q04_LeetCode_0136_Single_Number {

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public int singleNumber(int[] nums) {
            int xor = 0;
            for (int num : nums) {
                // a ^ a = 0；0 ^ a = a；异或满足交换律与结合律
                xor ^= num;
            }
            return xor;
        }
    }

    public static void main(String[] args) {
        Solution solution = new Solution();

        // 题面示例
        check(solution.singleNumber(new int[]{2, 2, 1}), 1, "示例 [2,2,1]");
        check(solution.singleNumber(new int[]{4, 1, 2, 1, 2}), 4, "示例 [4,1,2,1,2]");

        // 边界：单元素、目标在首/尾、0 与负数、极值
        check(solution.singleNumber(new int[]{1}), 1, "单元素 [1]");
        check(solution.singleNumber(new int[]{7, 3, 3}), 7, "目标在开头");
        check(solution.singleNumber(new int[]{3, 3, 7}), 7, "目标在结尾");
        check(solution.singleNumber(new int[]{0, 1, 1}), 0, "目标为 0");
        check(solution.singleNumber(new int[]{-1, -1, 5}), 5, "负数对 + 正数");
        check(solution.singleNumber(new int[]{-3, 2, -3}), 2, "负数对夹目标");
        check(solution.singleNumber(new int[]{Integer.MIN_VALUE, 0, 0}), Integer.MIN_VALUE, "Integer.MIN_VALUE");
        check(solution.singleNumber(new int[]{Integer.MAX_VALUE, -1, -1}), Integer.MAX_VALUE, "Integer.MAX_VALUE");

        // 暴力解法：同一批用例再跑一遍
        BruteForce brute = new BruteForce();
        check(brute.singleNumber(new int[]{2, 2, 1}), 1, "[暴力] 示例 [2,2,1]");
        check(brute.singleNumber(new int[]{4, 1, 2, 1, 2}), 4, "[暴力] 示例 [4,1,2,1,2]");
        check(brute.singleNumber(new int[]{1}), 1, "[暴力] 单元素 [1]");
        check(brute.singleNumber(new int[]{7, 3, 3}), 7, "[暴力] 目标在开头");
        check(brute.singleNumber(new int[]{3, 3, 7}), 7, "[暴力] 目标在结尾");
        check(brute.singleNumber(new int[]{0, 1, 1}), 0, "[暴力] 目标为 0");
        check(brute.singleNumber(new int[]{-1, -1, 5}), 5, "[暴力] 负数对 + 正数");
        check(brute.singleNumber(new int[]{-3, 2, -3}), 2, "[暴力] 负数对夹目标");
        check(brute.singleNumber(new int[]{Integer.MIN_VALUE, 0, 0}), Integer.MIN_VALUE, "[暴力] Integer.MIN_VALUE");
        check(brute.singleNumber(new int[]{Integer.MAX_VALUE, -1, -1}), Integer.MAX_VALUE, "[暴力] Integer.MAX_VALUE");

        summary();
    }

    private static int passed = 0;
    private static int failed = 0;

    // 暴力解法：HashMap 统计每个数出现次数，再找出次数为 1 的数。
    // 时间 O(n) / 空间 O(n)。
    static class BruteForce {
        public int singleNumber(int[] nums) {
            Map<Integer, Integer> count = new HashMap<>();
            for (int num : nums) {
                count.put(num, count.getOrDefault(num, 0) + 1);
            }
            for (int num : nums) {
                if (count.get(num) == 1) {
                    return num;
                }
            }
            return -1;
        }
    }

    private static void check(int actual, int expected, String label) {
        boolean ok = actual == expected;
        if (ok) passed++; else failed++;
        System.out.printf("%-36s actual=%-12d expected=%-12d %s%n",
                label, actual, expected, ok ? "PASS" : "FAIL");
    }

    private static void summary() {
        System.out.println(failed == 0 ? "ALL PASS (" + passed + " cases)"
                : "FAILURES: " + failed + " failed / " + (passed + failed) + " cases");
    }
}
