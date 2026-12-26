/*
 * ============================================================
 * [必做] 0283. Move Zeroes
 * 难度：Easy
 * 链接：https://leetcode.com/problems/move-zeroes/
 * 模块：01 数组与字符串
 * 题型标签：读写指针 · 原地移动
 * ============================================================
 *
 * 做题前 3 行（答案已填，建议先自己写再对照）：
 * 1) 暴力：新建数组先放非零再补零，最后拷回 → O(n) / O(n)
 * 2) 优化：原地读写指针，把非零值换到前面；零被挤到后面 → O(n) / O(1)
 * 3) 复杂度：时间 O(n) / 空间 O(1)
 *
 * 不变量：nums[0..slow) 全是非零且保持原有相对顺序；nums[slow..fast] 全为 0。
 * 边界/坑：空数组；全 0；没有 0；不要在循环里再单独“补零”，交换已隐式完成。
 * 追问/变种：27（删除指定值后不要求顺序）、26（去重）、1089（复写零，需从后往前）。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m01_arrays_strings;

import java.util.Arrays;

public class Q02_LeetCode_0283_Move_Zeroes {

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public void moveZeroes(int[] nums) {
            int slow = 0; // [0, slow) 已放好非零元素
            for (int fast = 0; fast < nums.length; fast++) {
                if (nums[fast] != 0) {
                    // nums[slow]不一定不是0，因此先交换成不是0的，再向后移动1格
                    int tmp = nums[slow];
                    nums[slow] = nums[fast];
                    nums[fast] = tmp;
                    // 先发生交换，然后再向后移动1格
                    slow++;
                }
            }
        }
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        int[] a = {0, 1, 0, 3, 12};
        s.moveZeroes(a);
        check(a, new int[]{1, 3, 12, 0, 0});

        int[] b = {0};
        s.moveZeroes(b);
        check(b, new int[]{0});

        int[] c = {1, 2, 3};
        s.moveZeroes(c);
        check(c, new int[]{1, 2, 3});

        int[] d = {};
        s.moveZeroes(d);
        check(d, new int[]{});

        // 暴力解法：同一批用例再跑一遍（使用全新输入）
        BruteForce brute = new BruteForce();
        int[] ba = {0, 1, 0, 3, 12};
        brute.moveZeroes(ba);
        check(ba, new int[]{1, 3, 12, 0, 0}, "[暴力] 0,1,0,3,12");

        int[] bb = {0};
        brute.moveZeroes(bb);
        check(bb, new int[]{0}, "[暴力] 单元素 0");

        int[] bc = {1, 2, 3};
        brute.moveZeroes(bc);
        check(bc, new int[]{1, 2, 3}, "[暴力] 无 0");

        int[] bd = {};
        brute.moveZeroes(bd);
        check(bd, new int[]{}, "[暴力] 空数组");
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

    // 暴力解法：新建数组先放非零元素，剩余位置补零，最后拷贝回原数组。
    // 时间 O(n) / 空间 O(n)。
    static class BruteForce {
        public void moveZeroes(int[] nums) {
            int[] result = new int[nums.length];
            int idx = 0;
            for (int x : nums) {
                if (x != 0) {
                    result[idx++] = x;
                }
            }
            // result 剩余位置默认就是 0
            for (int i = 0; i < nums.length; i++) {
                nums[i] = result[i];
            }
        }
    }
}
