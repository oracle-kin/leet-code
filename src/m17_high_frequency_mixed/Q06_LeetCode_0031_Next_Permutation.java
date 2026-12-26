/*
 * ============================================================
 * [必做] 0031. Next Permutation
 * 难度：Medium
 * 链接：https://leetcode.com/problems/next-permutation/
 * 模块：17 高频混合
 * 题型标签：下一个排列 · 原地
 * ============================================================
 *
 * 做题前先写 3 行：
 * 1) 暴力：生成所有排列并排序，找下一个 → O(n! * n)。
 * 2) 优化：从右找最靠右的「下降点」i（nums[i] < nums[i+1]）；在右侧找最靠右且大于 nums[i] 的 j 交换；
 *          再把 i+1 之后的后缀反转成升序（原本是降序）。若不存在下降点，整体反转即最小排列。
 * 3) 复杂度：时间 O(n) / 空间 O(1)。
 *
 * 不变量：i 右侧是降序（最大排列）；i 是能通过交换让序列变大的最右位置；
 *        交换后后缀仍为降序，反转得到最小升序后缀，即紧邻的下一个排列。
 * 坑：必须找「最靠右」的更大元素 j，才能保证增幅最小；有重复元素时用严格 > / <；
 *     完全降序时 i<0，整体反转；n<=1 直接返回。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m17_high_frequency_mixed;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Q06_LeetCode_0031_Next_Permutation {

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public void nextPermutation(int[] nums) {
            int n = nums.length;
            if (n <= 1) {
                return;
            }
            // 1. 从右往左找第一个下降点 i：nums[i] < nums[i+1]
            int i = n - 2;
            while (i >= 0 && nums[i] >= nums[i + 1]) {
                i--;
            }
            if (i >= 0) {
                // 2. 在右侧降序区间中找最靠右的、严格大于 nums[i] 的元素
                int j = n - 1;
                while (nums[j] <= nums[i]) {
                    j--;
                }
                swap(nums, i, j);
            }
            // 3. 把 i+1 之后的后缀反转成升序；若 i<0 则反转整个数组
            reverse(nums, i + 1, n - 1);
        }

        private void swap(int[] a, int i, int j) {
            int tmp = a[i];
            a[i] = a[j];
            a[j] = tmp;
        }

        private void reverse(int[] a, int l, int r) {
            while (l < r) {
                swap(a, l++, r--);
            }
        }
    }

    public static void main(String[] args) {
        Solution solution = new Solution();

        // 题面示例
        check(solution, new int[]{1, 2, 3}, new int[]{1, 3, 2}, "示例 [1,2,3]");
        check(solution, new int[]{3, 2, 1}, new int[]{1, 2, 3}, "示例 [3,2,1] 最大回最小");
        check(solution, new int[]{1, 1, 5}, new int[]{1, 5, 1}, "示例 [1,1,5]");

        // 边界：单元素、重复元素、部分降序、非末尾交换
        check(solution, new int[]{1}, new int[]{1}, "单元素");
        check(solution, new int[]{1, 1, 1}, new int[]{1, 1, 1}, "全相等");
        check(solution, new int[]{1, 5, 1}, new int[]{5, 1, 1}, "中间下降点 [1,5,1]");
        check(solution, new int[]{2, 3, 1}, new int[]{3, 1, 2}, "尾部降序 [2,3,1]");
        check(solution, new int[]{1, 3, 2}, new int[]{2, 1, 3}, "需交换后反转 [1,3,2]");
        check(solution, new int[]{1, 2, 2}, new int[]{2, 1, 2}, "重复 [1,2,2]");
        check(solution, new int[]{2, 2, 1}, new int[]{1, 2, 2}, "重复 [2,2,1]");
        check(solution, new int[]{4, 5, 1, 2, 3}, new int[]{4, 5, 1, 3, 2}, "局部 [4,5,1,2,3]");
        check(solution, new int[]{4, 5, 2, 3, 1}, new int[]{4, 5, 3, 1, 2}, "连续下一个");
        check(solution, new int[]{1, 4, 3, 2}, new int[]{2, 1, 3, 4}, "交换首元素后整体反转后缀");

        // 暴力解法：同一批用例再跑一遍
        BruteForce brute = new BruteForce();
        check(brute, new int[]{1, 2, 3}, new int[]{1, 3, 2}, "[暴力] 示例 [1,2,3]");
        check(brute, new int[]{3, 2, 1}, new int[]{1, 2, 3}, "[暴力] 示例 [3,2,1] 最大回最小");
        check(brute, new int[]{1, 1, 5}, new int[]{1, 5, 1}, "[暴力] 示例 [1,1,5]");
        check(brute, new int[]{1}, new int[]{1}, "[暴力] 单元素");
        check(brute, new int[]{1, 1, 1}, new int[]{1, 1, 1}, "[暴力] 全相等");
        check(brute, new int[]{1, 5, 1}, new int[]{5, 1, 1}, "[暴力] 中间下降点 [1,5,1]");
        check(brute, new int[]{2, 3, 1}, new int[]{3, 1, 2}, "[暴力] 尾部降序 [2,3,1]");
        check(brute, new int[]{1, 3, 2}, new int[]{2, 1, 3}, "[暴力] 需交换后反转 [1,3,2]");
        check(brute, new int[]{1, 2, 2}, new int[]{2, 1, 2}, "[暴力] 重复 [1,2,2]");
        check(brute, new int[]{2, 2, 1}, new int[]{1, 2, 2}, "[暴力] 重复 [2,2,1]");
        check(brute, new int[]{4, 5, 1, 2, 3}, new int[]{4, 5, 1, 3, 2}, "[暴力] 局部 [4,5,1,2,3]");
        check(brute, new int[]{4, 5, 2, 3, 1}, new int[]{4, 5, 3, 1, 2}, "[暴力] 连续下一个");
        check(brute, new int[]{1, 4, 3, 2}, new int[]{2, 1, 3, 4}, "[暴力] 交换首元素后整体反转后缀");

        summary();
    }

    private static int passed = 0;
    private static int failed = 0;

    private static void check(BruteForce brute, int[] input, int[] expected, String label) {
        int[] actual = input.clone();
        brute.nextPermutation(actual);
        boolean ok = Arrays.equals(actual, expected);
        if (ok) passed++;
        else failed++;
        System.out.printf("%-34s actual=%-18s expected=%-18s %s%n",
                label, Arrays.toString(actual), Arrays.toString(expected), ok ? "PASS" : "FAIL");
    }

    private static void check(Solution solution, int[] input, int[] expected, String label) {
        int[] actual = input.clone();
        solution.nextPermutation(actual);
        boolean ok = Arrays.equals(actual, expected);
        if (ok) passed++; else failed++;
        System.out.printf("%-34s actual=%-18s expected=%-18s %s%n",
                label, Arrays.toString(actual), Arrays.toString(expected), ok ? "PASS" : "FAIL");
    }

    // 暴力解法：递归生成全部排列，从中选字典序大于当前排列的最小者；不存在则回到最小排列。
    // 时间 O(n!·n) / 空间 O(n!·n)。
    static class BruteForce {
        public void nextPermutation(int[] nums) {
            int n = nums.length;
            if (n <= 1) {
                return;
            }
            List<int[]> all = new ArrayList<>();
            permute(nums.clone(), 0, all);

            int[] best = null;
            for (int[] p : all) {
                if (compare(p, nums) > 0 && (best == null || compare(p, best) < 0)) {
                    best = p;
                }
            }
            if (best == null) {
                for (int[] p : all) {
                    if (best == null || compare(p, best) < 0) {
                        best = p;
                    }
                }
            }
            System.arraycopy(best, 0, nums, 0, n);
        }

        private void permute(int[] arr, int idx, List<int[]> all) {
            if (idx == arr.length) {
                all.add(arr.clone());
                return;
            }
            for (int i = idx; i < arr.length; i++) {
                swap(arr, idx, i);
                permute(arr, idx + 1, all);
                swap(arr, idx, i);
            }
        }

        private void swap(int[] a, int i, int j) {
            int tmp = a[i];
            a[i] = a[j];
            a[j] = tmp;
        }

        private int compare(int[] a, int[] b) {
            for (int i = 0; i < a.length; i++) {
                if (a[i] != b[i]) {
                    return Integer.compare(a[i], b[i]);
                }
            }
            return 0;
        }
    }

    private static void summary() {
        System.out.println(failed == 0 ? "ALL PASS (" + passed + " cases)"
                : "FAILURES: " + failed + " failed / " + (passed + failed) + " cases");
    }
}
