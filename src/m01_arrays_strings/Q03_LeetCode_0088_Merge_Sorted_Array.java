/*
 * ============================================================
 * [必做] 0088. Merge Sorted Array
 * 难度：Easy
 * 链接：https://leetcode.com/problems/merge-sorted-array/
 * 模块：01 数组与字符串
 * 题型标签：逆向双指针 · 合并
 * ============================================================
 *
 * 做题前 3 行（答案已填，建议先自己写再对照）：
 * 1) 暴力：把 nums2 追加到 nums1 末尾再排序 → O((m+n)log(m+n))
 * 2) 优化：nums1 后 n 个位置是空的，从后往前放较大值，不覆盖未处理数据 → O(m+n)
 * 3) 复杂度：时间 O(m+n) / 空间 O(1)
 *
 * 不变量：nums1[write+1, m+n) 已排好序，且是当前所有元素中最大的一段。
 * 边界/坑：n = 0 直接结束；m = 0 时 nums1 的 0 占位会被 nums2 覆盖；
 *          nums2 先放完即可停，nums1 剩余部分本来就在正确位置。
 * 追问/变种：21（合并两个有序链表）、977（有序数组的平方，同样逆向填）、
 *          若要求返回新数组则正序双指针 O(m+n) / O(m+n)。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m01_arrays_strings;

import java.util.Arrays;

public class Q03_LeetCode_0088_Merge_Sorted_Array {

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public void merge(int[] nums1, int m, int[] nums2, int n) {
            int i = m - 1;          // nums1 有效部分的末尾
            int j = n - 1;          // nums2 的末尾
            int write = m + n - 1;  // 写入位置，从后往前

            // 从较短的数组开始，如果它使用完了，剩下的就都是有序的了
            while (j >= 0) {
                if (i >= 0 && nums1[i] > nums2[j]) {
                    // 消耗1个nums1数组元素
                    nums1[write--] = nums1[i--];
                } else {
                    // 消耗1个nums2数组元素
                    nums1[write--] = nums2[j--];
                }
            }
        }
    }

    public static void main(String[] args) {
        Solution s = new Solution();

        int[] a = {1, 2, 3, 0, 0, 0};
        s.merge(a, 3, new int[]{2, 5, 6}, 3);
        check(a, new int[]{1, 2, 2, 3, 5, 6});

        int[] b = {1};
        s.merge(b, 1, new int[]{}, 0);
        check(b, new int[]{1});

        int[] c = {0};
        s.merge(c, 0, new int[]{1}, 1);
        check(c, new int[]{1});

        int[] d = {4, 5, 6, 0, 0, 0};
        s.merge(d, 3, new int[]{1, 2, 3}, 3);
        check(d, new int[]{1, 2, 3, 4, 5, 6});

        // 暴力解法：同一批用例再跑一遍（使用全新输入）
        BruteForce brute = new BruteForce();
        int[] ba = {1, 2, 3, 0, 0, 0};
        brute.merge(ba, 3, new int[]{2, 5, 6}, 3);
        check(ba, new int[]{1, 2, 2, 3, 5, 6}, "[暴力] 1,2,3 + 2,5,6");

        int[] bb = {1};
        brute.merge(bb, 1, new int[]{}, 0);
        check(bb, new int[]{1}, "[暴力] n=0");

        int[] bc = {0};
        brute.merge(bc, 0, new int[]{1}, 1);
        check(bc, new int[]{1}, "[暴力] m=0");

        int[] bd = {4, 5, 6, 0, 0, 0};
        brute.merge(bd, 3, new int[]{1, 2, 3}, 3);
        check(bd, new int[]{1, 2, 3, 4, 5, 6}, "[暴力] 4,5,6 + 1,2,3");
    }

    private static void check(int[] actual, int[] expected, String label) {
        System.out.println(label + " "
                + (Arrays.equals(actual, expected) ? "PASS" : "FAIL")
                + " actual=" + Arrays.toString(actual)
                + " expected=" + Arrays.toString(expected));
    }

    private static void check(int[] actual, int[] expected) {
        System.out.println((Arrays.equals(actual, expected) ? "PASS" : "FAIL")
                + " actual=" + Arrays.toString(actual)
                + " expected=" + Arrays.toString(expected));
    }

    // 暴力解法：把 nums2 追加到 nums1 末尾，再对前 m+n 个元素整体排序。
    // 时间 O((m+n)log(m+n)) / 空间 O(1)（忽略排序栈空间）。
    static class BruteForce {
        public void merge(int[] nums1, int m, int[] nums2, int n) {
            for (int i = 0; i < n; i++) {
                nums1[m + i] = nums2[i];
            }
            Arrays.sort(nums1, 0, m + n);
        }
    }
}
