/*
 * ============================================================
 * [拓展] 0611. Valid Triangle Number
 * 难度：Medium
 * 链接：https://leetcode.com/problems/valid-triangle-number/
 * 模块：03 双指针
 * 题型标签：排序 + 固定最大边 + 对撞 · 计数
 * ============================================================
 *
 * 做题前先写 3 行（写在下面，不要只放在脑子里）：
 * 1) 暴力：三重循环枚举 (i, j, k)，判断 nums[i] + nums[j] > nums[k]；
 *          时间 O(n³) / 空间 O(1)。
 * 2) 优化：排序后固定最大边 nums[i]（从后往前），在 [0, i-1] 内对撞双指针：
 *          - nums[left] + nums[right] > nums[i]：left..right-1 与 right 配对都合法，
 *            counter += right - left，然后 right--；
 *          - 否则 left++。
 *          时间 O(n²) / 空间 O(1)（排序栈 O(log n)）。
 * 3) 复杂度：时间 O(n log n) + O(n²) = O(n²) / 空间 O(1)。
 *
 * 不变量：固定 nums[i] 后，[left, right] 之外已处理完；命中时因数组有序，
 *         [left, right-1] 中任一元素 nums[j] >= nums[left]，故与 nums[right]
 *         之和都 > nums[i]，一次计入 right - left 对。
 * 坑：
 *  - 条件是严格 >（退化三角形如 [1,1,2] 不计）；
 *  - 数的是下标对，重复值不需要去重；
 *  - nums[left] == 0 时不可能命中（若命中则 nums[right] > nums[i]，与 right < i 矛盾）；
 *  - 长度 < 3 时外层循环不执行，返回 0；
 *  - 循环条件 left < right（同一元素不能重复用）。
 *
 * 首刷：2026-12-25，看答案后写出 · L1；D+1（12-26）未写出对撞 while 循环 · 未通过，重置 D+1（12-27）。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m03_two_pointers;

import java.util.Arrays;

public class Q08_LeetCode_0611_Valid_Triangle_Number {

    static class Solution {
        // 排序 + 固定最大边 + 对撞双指针，O(n²) / O(1)
        public int triangleNumber(int[] nums) {
            Arrays.sort(nums);
            int counter = 0;

            // 固定最大边 nums[i]，从大到小遍历；i < 2 时凑不出三条边
            for (int i = nums.length - 1; i >= 2; i--) {
                int left = 0;
                int right = i - 1;

                while (left < right) {
                    // 用差值判断，避免叫 sum 产生误导
                    int diff = nums[left] + nums[right] - nums[i];
                    if (diff > 0) {
                        // 有序：nums[left..right-1] 任一个与 nums[right] 配对都合法
                        counter += right - left;
                        right--;
                    } else {
                        // 最大的 nums[right] 都不够，说明 nums[left] 太小
                        left++;
                    }
                }
            }

            return counter;
        }
    }

    public static void main(String[] args) {
        Solution solution = new Solution();

        // 题面示例
        check(solution, new int[] {2, 2, 3, 4}, 3, "题面示例 1");
        check(solution, new int[] {4, 2, 3, 4}, 4, "题面示例 2");

        // 边界
        check(solution, new int[] {}, 0, "空数组");
        check(solution, new int[] {1}, 0, "单元素");
        check(solution, new int[] {1, 2}, 0, "两个元素");
        check(solution, new int[] {0, 0, 0}, 0, "全 0");
        check(solution, new int[] {1, 1, 2}, 0, "退化三角形");
        check(solution, new int[] {0, 0, 1, 1}, 0, "含 0 无有效");
        check(solution, new int[] {1, 1, 1}, 1, "全等三角形");
        check(solution, new int[] {2, 2, 2, 2}, 4, "重复值全合法");
        check(solution, new int[] {1000, 1000, 1000}, 1, "最大值");

        // 暴力解法：同一批用例再跑一遍（输入需重新构造，helper 内部已 clone）
        BruteForce brute = new BruteForce();
        check(brute, new int[]{2, 2, 3, 4}, 3, "[暴力] 题面示例 1");
        check(brute, new int[]{4, 2, 3, 4}, 4, "[暴力] 题面示例 2");
        check(brute, new int[]{}, 0, "[暴力] 空数组");
        check(brute, new int[]{1}, 0, "[暴力] 单元素");
        check(brute, new int[]{1, 2}, 0, "[暴力] 两个元素");
        check(brute, new int[]{0, 0, 0}, 0, "[暴力] 全 0");
        check(brute, new int[]{1, 1, 2}, 0, "[暴力] 退化三角形");
        check(brute, new int[]{0, 0, 1, 1}, 0, "[暴力] 含 0 无有效");
        check(brute, new int[]{1, 1, 1}, 1, "[暴力] 全等三角形");
        check(brute, new int[]{2, 2, 2, 2}, 4, "[暴力] 重复值全合法");
        check(brute, new int[]{1000, 1000, 1000}, 1, "[暴力] 最大值");
    }

    private static void check(BruteForce brute, int[] input, int expected, String label) {
        int actual = brute.triangleNumber(input.clone());
        System.out.printf("%-20s actual=%-6d expected=%-6d %s%n",
                label, actual, expected, actual == expected ? "PASS" : "FAIL");
    }

    private static void check(Solution solution, int[] input, int expected, String label) {
        int actual = solution.triangleNumber(input.clone());
        System.out.printf("%-20s actual=%-6d expected=%-6d %s%n",
                label, actual, expected, actual == expected ? "PASS" : "FAIL");
    }

    // 暴力解法：三重循环枚举三条边，判断任意两边之和大于第三边；时间 O(n³) / 空间 O(1)
    static class BruteForce {
        public int triangleNumber(int[] nums) {
            int count = 0;
            for (int i = 0; i < nums.length - 2; i++) {
                for (int j = i + 1; j < nums.length - 1; j++) {
                    for (int k = j + 1; k < nums.length; k++) {
                        long a = nums[i];
                        long b = nums[j];
                        long c = nums[k];
                        if (a + b > c && a + c > b && b + c > a) {
                            count++;
                        }
                    }
                }
            }
            return count;
        }
    }

}
