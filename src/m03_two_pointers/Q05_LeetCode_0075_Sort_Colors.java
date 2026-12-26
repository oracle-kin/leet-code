/*
 * ============================================================
 * [必做] 0075. Sort Colors
 * 难度：Medium
 * 链接：https://leetcode.com/problems/sort-colors/
 * 模块：03 双指针
 * 题型标签：三指针 · 荷兰国旗
 * ============================================================
 *
 * 做题前先写 3 行（写在下面，不要只放在脑子里）：
 * 1) 暴力：统计 0、1、2 的个数，再按个数依次重写原数组；
 *          时间 O(n) / 空间 O(1)（两趟）。
 * 2) 优化：荷兰国旗三指针 low / mid / high，一趟扫描：
 *          [0, low) 全 0，[low, mid) 全 1，[mid, high] 待处理，(high, n-1] 全 2；
 *          时间 O(n) / 空间 O(1)。
 * 3) 复杂度：时间 O(n)（每个元素最多被处理一次）/ 空间 O(1)。
 *
 * 不变量：任意时刻四段区间拼起来覆盖整个数组：
 *  - [0, low)       全是 0
 *  - [low, mid)     全是 1
 *  - [mid, high]    待处理未知区
 *  - (high, n - 1]  全是 2
 * 三个分支：
 *  - nums[mid] == 0：与 low 交换，low++、mid++（换到 mid 处的原 low 只能是 1，可前进）；
 *  - nums[mid] == 1：mid++；
 *  - nums[mid] == 2：与 high 交换，high--，mid 不动（换过来的是未看过的元素）。
 * 坑：
 *  - 循环条件 mid <= high（未知区为空时结束）；
 *  - 2 换到 high 后 mid 不能自增；
 *  - 全 0、全 1、全 2、空数组都要正常。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m03_two_pointers;

import java.util.Arrays;

public class Q05_LeetCode_0075_Sort_Colors {

    static class Solution {
        // 一趟写法：荷兰国旗三指针，O(n) / O(1)
        public void sortColors(int[] nums) {
            int low = 0;                     // [0, low)      全是 0
            int mid = 0;                     // [low, mid)    全是 1
            int high = nums.length - 1;      // (high, n - 1] 全是 2
                                             // [mid, high]   待处理未知区

            while (mid <= high) {
                if (nums[mid] == 0) {
                    swap(nums, low, mid);    // 0 放到 0 区尾部
                    low++;
                    mid++;                   // 换到 mid 的原 low 处只能是 1（或自交换），可前进
                } else if (nums[mid] == 1) {
                    mid++;                   // 1 天然属于 [low, mid) 尾部
                } else {                     // nums[mid] == 2
                    swap(nums, mid, high);   // 2 甩到 2 区头部
                    high--;
                    // mid 不自增：从 high 换过来的元素还没看过，下一轮继续判断
                }
            }
        }

        private void swap(int[] nums, int i, int j) {
            int temp = nums[i];
            nums[i] = nums[j];
            nums[j] = temp;
        }
    }

    public static void main(String[] args) {
        Solution solution = new Solution();

        // 题面示例
        check(solution, new int[] {2, 0, 2, 1, 1, 0}, new int[] {0, 0, 1, 1, 2, 2}, "题面示例 1");
        check(solution, new int[] {2, 0, 1}, new int[] {0, 1, 2}, "题面示例 2");

        // 边界
        check(solution, new int[] {0}, new int[] {0}, "单元素 0");
        check(solution, new int[] {1}, new int[] {1}, "单元素 1");
        check(solution, new int[] {2}, new int[] {2}, "单元素 2");
        check(solution, new int[] {}, new int[] {}, "空数组");
        check(solution, new int[] {2, 2, 2}, new int[] {2, 2, 2}, "全 2");
        check(solution, new int[] {1, 1, 1}, new int[] {1, 1, 1}, "全 1");
        check(solution, new int[] {0, 0, 0}, new int[] {0, 0, 0}, "全 0");
        check(solution, new int[] {2, 1, 0}, new int[] {0, 1, 2}, "逆序");
        check(solution, new int[] {1, 0}, new int[] {0, 1}, "两个元素");
        check(solution, new int[] {2, 1, 0, 2, 1, 0}, new int[] {0, 0, 1, 1, 2, 2}, "重复多色");

        // 暴力解法：同一批用例再跑一遍（输入需重新构造，helper 内部已 clone）
        BruteForce brute = new BruteForce();
        check(brute, new int[]{2, 0, 2, 1, 1, 0}, new int[]{0, 0, 1, 1, 2, 2}, "[暴力] 题面示例 1");
        check(brute, new int[]{2, 0, 1}, new int[]{0, 1, 2}, "[暴力] 题面示例 2");
        check(brute, new int[]{0}, new int[]{0}, "[暴力] 单元素 0");
        check(brute, new int[]{1}, new int[]{1}, "[暴力] 单元素 1");
        check(brute, new int[]{2}, new int[]{2}, "[暴力] 单元素 2");
        check(brute, new int[]{}, new int[]{}, "[暴力] 空数组");
        check(brute, new int[]{2, 2, 2}, new int[]{2, 2, 2}, "[暴力] 全 2");
        check(brute, new int[]{1, 1, 1}, new int[]{1, 1, 1}, "[暴力] 全 1");
        check(brute, new int[]{0, 0, 0}, new int[]{0, 0, 0}, "[暴力] 全 0");
        check(brute, new int[]{2, 1, 0}, new int[]{0, 1, 2}, "[暴力] 逆序");
        check(brute, new int[]{1, 0}, new int[]{0, 1}, "[暴力] 两个元素");
        check(brute, new int[]{2, 1, 0, 2, 1, 0}, new int[]{0, 0, 1, 1, 2, 2}, "[暴力] 重复多色");
    }

    private static void check(BruteForce brute, int[] input, int[] expected, String label) {
        int[] actual = input.clone();
        brute.sortColors(actual);
        System.out.printf("%-20s actual=%-20s expected=%-20s %s%n",
                label, Arrays.toString(actual), Arrays.toString(expected),
                Arrays.equals(actual, expected) ? "PASS" : "FAIL");
    }

    private static void check(Solution solution, int[] input, int[] expected, String label) {
        int[] actual = input.clone();
        solution.sortColors(actual);
        System.out.printf("%-20s actual=%-20s expected=%-20s %s%n",
                label, Arrays.toString(actual), Arrays.toString(expected),
                Arrays.equals(actual, expected) ? "PASS" : "FAIL");
    }

    // 暴力解法：统计 0、1、2 的个数，再按个数依次重写原数组；时间 O(n) / 空间 O(1)
    static class BruteForce {
        public void sortColors(int[] nums) {
            int count0 = 0;
            int count1 = 0;
            int count2 = 0;
            for (int x : nums) {
                if (x == 0) {
                    count0++;
                } else if (x == 1) {
                    count1++;
                } else {
                    count2++;
                }
            }
            int idx = 0;
            for (int i = 0; i < count0; i++) {
                nums[idx++] = 0;
            }
            for (int i = 0; i < count1; i++) {
                nums[idx++] = 1;
            }
            for (int i = 0; i < count2; i++) {
                nums[idx++] = 2;
            }
        }
    }

}
