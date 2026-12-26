/*
 * ============================================================
 * [必做] 0169. Majority Element
 * 难度：Easy
 * 链接：https://leetcode.com/problems/majority-element/
 * 模块：17 高频混合
 * 题型标签：Boyer-Moore 投票 · 众数
 * ============================================================
 *
 * 做题前先写 3 行：
 * 1) 暴力：HashMap 统计频次，取次数 > n/2 的键 → O(n) 时间 / O(n) 空间；或排序取中间元素 O(n log n)。
 * 2) 优化：Boyer-Moore 投票：维护候选 candidate 与抵消计数 count；相同则 count++，不同则 count--，
 *          count 归零时换候选。众数出现次数 > n/2，成对抵消后一定剩下它。
 * 3) 复杂度：时间 O(n) / 空间 O(1)。
 *
 * 不变量：把数组分成若干「两两不同元素抵消」的对，未被抵消的候选只可能是众数；
 *        因为其他元素总数 < n/2，抵消不掉超过一半的众数，最终 candidate 必为众数。
 * 坑：只有出现次数严格 > n/2 才保证正确；count==0 时先重置候选再投票；单元素直接返回。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m17_high_frequency_mixed;

import java.util.HashMap;
import java.util.Map;

public class Q11_LeetCode_0169_Majority_Element {

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public int majorityElement(int[] nums) {
            int candidate = 0;
            int count = 0;
            for (int num : nums) {
                if (count == 0) {
                    // 之前的候选被全部抵消，换当前元素作为新候选
                    candidate = num;
                }
                count += (num == candidate) ? 1 : -1;
            }
            return candidate;
        }
    }

    public static void main(String[] args) {
        Solution solution = new Solution();

        // 题面示例
        check(solution.majorityElement(new int[]{3, 2, 3}), 3, "示例 [3,2,3]");
        check(solution.majorityElement(new int[]{2, 2, 1, 1, 1, 2, 2}), 2, "示例 [2,2,1,1,1,2,2]");

        // 边界：单元素、全相同、众数在开头/结尾、负数
        check(solution.majorityElement(new int[]{1}), 1, "单元素 [1]");
        check(solution.majorityElement(new int[]{7, 7, 7, 7}), 7, "全相同");
        check(solution.majorityElement(new int[]{1, 1, 2}), 1, "众数在开头");
        check(solution.majorityElement(new int[]{2, 1, 1}), 1, "众数在结尾");
        check(solution.majorityElement(new int[]{6, 5, 5}), 5, "长度 3 众数 5");
        check(solution.majorityElement(new int[]{-1, -1, 2}), -1, "负数众数");
        check(solution.majorityElement(new int[]{9, 9, 9, 1, 1, 1, 9}), 9, "抵消后重新累积");
        check(solution.majorityElement(new int[]{7, 7, 8, 8, 8}), 8, "长度 5 众数在后");

        // 暴力解法：同一批用例再跑一遍
        BruteForce brute = new BruteForce();
        check(brute.majorityElement(new int[]{3, 2, 3}), 3, "[暴力] 示例 [3,2,3]");
        check(brute.majorityElement(new int[]{2, 2, 1, 1, 1, 2, 2}), 2, "[暴力] 示例 [2,2,1,1,1,2,2]");
        check(brute.majorityElement(new int[]{1}), 1, "[暴力] 单元素 [1]");
        check(brute.majorityElement(new int[]{7, 7, 7, 7}), 7, "[暴力] 全相同");
        check(brute.majorityElement(new int[]{1, 1, 2}), 1, "[暴力] 众数在开头");
        check(brute.majorityElement(new int[]{2, 1, 1}), 1, "[暴力] 众数在结尾");
        check(brute.majorityElement(new int[]{6, 5, 5}), 5, "[暴力] 长度 3 众数 5");
        check(brute.majorityElement(new int[]{-1, -1, 2}), -1, "[暴力] 负数众数");
        check(brute.majorityElement(new int[]{9, 9, 9, 1, 1, 1, 9}), 9, "[暴力] 抵消后重新累积");
        check(brute.majorityElement(new int[]{7, 7, 8, 8, 8}), 8, "[暴力] 长度 5 众数在后");

        summary();
    }

    private static int passed = 0;
    private static int failed = 0;

    // 暴力解法：HashMap 统计每个元素出现次数，返回次数 > n/2 的元素。
    // 时间 O(n) / 空间 O(n)。
    static class BruteForce {
        public int majorityElement(int[] nums) {
            Map<Integer, Integer> count = new HashMap<>();
            for (int num : nums) {
                count.put(num, count.getOrDefault(num, 0) + 1);
            }
            for (Map.Entry<Integer, Integer> entry : count.entrySet()) {
                if (entry.getValue() > nums.length / 2) {
                    return entry.getKey();
                }
            }
            return -1;
        }
    }

    private static void check(int actual, int expected, String label) {
        boolean ok = actual == expected;
        if (ok) passed++; else failed++;
        System.out.printf("%-36s actual=%-6d expected=%-6d %s%n",
                label, actual, expected, ok ? "PASS" : "FAIL");
    }

    private static void summary() {
        System.out.println(failed == 0 ? "ALL PASS (" + passed + " cases)"
                : "FAILURES: " + failed + " failed / " + (passed + failed) + " cases");
    }
}
