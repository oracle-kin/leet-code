/*
 * ============================================================
 * [必做] 0015. 3Sum
 * 难度：Medium
 * 链接：https://leetcode.com/problems/3sum/
 * 模块：03 双指针
 * 题型标签：排序 + 固定 + 对撞 · 去重
 * ============================================================
 *
 * 做题前先写 3 行（写在下面，不要只放在脑子里）：
 * 1) 暴力：三重循环枚举 i < j < k，判断 nums[i] + nums[j] + nums[k] == 0，用 Set 去重；
 *          时间 O(n³) / 空间 O(n)（去重集合）。
 * 2) 优化：先排序，固定最小数 nums[i]，再用左右双指针对撞找另外两数之和 = -nums[i]；
 *          和 < 0 时 j++，和 > 0 时 k--；找到解后跳过重复值；时间 O(n²) / 空间 O(log n)（排序栈）。
 * 3) 复杂度：时间 O(n²)（排序 O(n log n) + 两层枚举/双指针 O(n²)）/ 空间 O(log n)（不计返回结果）。
 *
 * 不变量：排序后固定 nums[i] 作为三元组的最小值，j、k 在 (i, n-1] 内对撞；
 *         nums[j] 右移和变大、nums[k] 左移和变小，因此可以根据当前和单向收缩。
 * 坑：
 *  - i > 0 且 nums[i] == nums[i - 1] 时跳过，否则同一组三元组会重复；
 *  - nums[i] > 0 时最小数已为正，三数和不可能为 0，直接 break；
 *  - 找到解后要先把 j、k 指向的重复值跳过，再同时 j++ / k--；
 *  - 双指针循环条件严格为 j < k；长度 < 3 直接返回空列表。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m03_two_pointers;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Q03_LeetCode_0015_3Sum {

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public List<List<Integer>> threeSum(int[] nums) {
            List<List<Integer>> result = new ArrayList<>();
            if (nums == null || nums.length < 3) {
                return result;
            }
            Arrays.sort(nums); // 排序后相同值相邻，便于对撞与去重
            int n = nums.length;

            for (int i = 0; i < n - 2; i++) {
                if (nums[i] > 0) {
                    break; // 最小数已为正，三数和必大于 0
                }
                if (i > 0 && nums[i] == nums[i - 1]) {
                    continue; // 跳过重复的最小值
                }

                int j = i + 1;
                int k = n - 1;
                while (j < k) {
                    int sum = nums[i] + nums[j] + nums[k];
                    if (sum == 0) {
                        result.add(Arrays.asList(nums[i], nums[j], nums[k]));
                        // 跳过重复的 j、k，避免同一三元组重复加入
                        while (j < k && nums[j] == nums[j + 1]) {
                            j++;
                        }
                        while (j < k && nums[k] == nums[k - 1]) {
                            k--;
                        }
                        j++;
                        k--;
                    } else if (sum < 0) {
                        j++; // 和太小，左指针右移增大和
                    } else {
                        k--; // 和太大，右指针左移减小和
                    }
                }
            }
            return result;
        }
    }

    public static void main(String[] args) {
        Solution solution = new Solution();

        // 题面示例
        check(solution.threeSum(new int[] {-1, 0, 1, 2, -1, -4}),
                List.of(List.of(-1, -1, 2), List.of(-1, 0, 1)), "题面示例 1");
        check(solution.threeSum(new int[] {0, 1, 1}), List.of(), "题面示例 2");
        check(solution.threeSum(new int[] {0, 0, 0}), List.of(List.of(0, 0, 0)), "题面示例 3");

        // 边界
        check(solution.threeSum(new int[] {}), List.of(), "空数组");
        check(solution.threeSum(new int[] {1, -1}), List.of(), "长度 2");
        check(solution.threeSum(new int[] {1, 2, 3}), List.of(), "全正数");
        check(solution.threeSum(new int[] {-1, -2, -3}), List.of(), "全负数");
        check(solution.threeSum(new int[] {0, 0, 0, 0}), List.of(List.of(0, 0, 0)), "多个 0 去重");
        check(solution.threeSum(new int[] {-2, 0, 0, 2, 2}),
                List.of(List.of(-2, 0, 2)), "含重复解");
        check(solution.threeSum(new int[] {-2, 0, 0, 0, 2}),
                List.of(List.of(-2, 0, 2), List.of(0, 0, 0)), "中间多个 0");
        check(solution.threeSum(new int[] {-1, -1, -1, 2, 2}),
                List.of(List.of(-1, -1, 2)), "重复负数");
        check(solution.threeSum(new int[] {-4, -2, -2, -2, 0, 1, 2, 2, 2, 3, 3, 4, 4, 6, 6}),
                List.of(List.of(-4, -2, 6), List.of(-4, 0, 4), List.of(-4, 1, 3),
                        List.of(-4, 2, 2), List.of(-2, -2, 4), List.of(-2, 0, 2)), "多解混合");

        // 暴力解法：同一批用例再跑一遍（三元组顺序无关）
        BruteForce brute = new BruteForce();
        check(brute.threeSum(new int[]{-1, 0, 1, 2, -1, -4}),
                List.of(List.of(-1, -1, 2), List.of(-1, 0, 1)), "[暴力] 题面示例 1");
        check(brute.threeSum(new int[]{0, 1, 1}), List.of(), "[暴力] 题面示例 2");
        check(brute.threeSum(new int[]{0, 0, 0}), List.of(List.of(0, 0, 0)), "[暴力] 题面示例 3");
        check(brute.threeSum(new int[]{}), List.of(), "[暴力] 空数组");
        check(brute.threeSum(new int[]{1, -1}), List.of(), "[暴力] 长度 2");
        check(brute.threeSum(new int[]{1, 2, 3}), List.of(), "[暴力] 全正数");
        check(brute.threeSum(new int[]{-1, -2, -3}), List.of(), "[暴力] 全负数");
        check(brute.threeSum(new int[]{0, 0, 0, 0}), List.of(List.of(0, 0, 0)), "[暴力] 多个 0 去重");
        check(brute.threeSum(new int[]{-2, 0, 0, 2, 2}),
                List.of(List.of(-2, 0, 2)), "[暴力] 含重复解");
        check(brute.threeSum(new int[]{-2, 0, 0, 0, 2}),
                List.of(List.of(-2, 0, 2), List.of(0, 0, 0)), "[暴力] 中间多个 0");
        check(brute.threeSum(new int[]{-1, -1, -1, 2, 2}),
                List.of(List.of(-1, -1, 2)), "[暴力] 重复负数");
        check(brute.threeSum(new int[]{-4, -2, -2, -2, 0, 1, 2, 2, 2, 3, 3, 4, 4, 6, 6}),
                List.of(List.of(-4, -2, 6), List.of(-4, 0, 4), List.of(-4, 1, 3),
                        List.of(-4, 2, 2), List.of(-2, -2, 4), List.of(-2, 0, 2)), "[暴力] 多解混合");

        summary();
    }

    private static int passed = 0;
    private static int failed = 0;

    // 暴力解法：三重循环枚举 i < j < k，用 Set 对三元组去重；时间 O(n³) / 空间 O(n)
    static class BruteForce {
        public List<List<Integer>> threeSum(int[] nums) {
            if (nums == null || nums.length < 3) {
                return new ArrayList<>();
            }
            java.util.Set<List<Integer>> seen = new java.util.HashSet<>();
            for (int i = 0; i < nums.length - 2; i++) {
                for (int j = i + 1; j < nums.length - 1; j++) {
                    for (int k = j + 1; k < nums.length; k++) {
                        if ((long) nums[i] + nums[j] + nums[k] == 0) {
                            List<Integer> triple = new ArrayList<>(
                                    Arrays.asList(nums[i], nums[j], nums[k]));
                            Collections.sort(triple);
                            seen.add(triple);
                        }
                    }
                }
            }
            return new ArrayList<>(seen);
        }
    }

    // 三元组顺序无关：组内排序、组间按字典序排序后再比较
    private static List<List<Integer>> normalize(List<List<Integer>> triples) {
        List<List<Integer>> normalized = new ArrayList<>();
        for (List<Integer> triple : triples) {
            List<Integer> copy = new ArrayList<>(triple);
            Collections.sort(copy);
            normalized.add(copy);
        }
        normalized.sort((a, b) -> {
            for (int i = 0; i < Math.min(a.size(), b.size()); i++) {
                int cmp = Integer.compare(a.get(i), b.get(i));
                if (cmp != 0) {
                    return cmp;
                }
            }
            return Integer.compare(a.size(), b.size());
        });
        return normalized;
    }

    private static void check(List<List<Integer>> actual, List<List<Integer>> expected, String label) {
        List<List<Integer>> a = normalize(actual);
        List<List<Integer>> e = normalize(expected);
        boolean ok = a.equals(e);
        System.out.printf("%-18s actual=%-46s expected=%-46s %s%n",
                label, a, e, ok ? "PASS" : "FAIL");
        if (ok) {
            passed++;
        } else {
            failed++;
        }
    }

    private static void summary() {
        System.out.println(failed == 0
                ? "ALL PASS (" + passed + " cases)"
                : "FAILED " + failed + " / " + (passed + failed) + " cases");
    }
}
