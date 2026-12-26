/*
 * ============================================================
 * [必做] 0167. Two Sum II - Input Array Is Sorted
 * 难度：Medium
 * 链接：https://leetcode.com/problems/two-sum-ii-input-array-is-sorted/
 * 模块：03 双指针
 * 题型标签：有序 · 对撞
 * ============================================================
 *
 * 做题前先写 3 行（写在下面，不要只放在脑子里）：
 * 1) 暴力：双重循环枚举所有 (i, j)，i < j，找到和为 target 的一对；
 *          时间 O(n²) / 空间 O(1)。
 * 2) 优化：数组已升序，左右对撞指针；sum == target 返回，
 *          sum > target 说明右端太大 → right--，sum < target 说明左端太小 → left++；
 *          时间 O(n) / 空间 O(1)。
 * 3) 复杂度：时间 O(n)（left/right 合计最多走 n 步）/ 空间 O(1)。
 *
 * 不变量：答案始终在区间 [left, right] 内；每轮至少安全排除一个端点。
 * 坑：
 *  - 返回值是 1-indexed，要写 left + 1、right + 1；
 *  - 循环条件 left < right（不能 left <= right，否则可能同一个元素用两次）；
 *  - sum 只算一次存成变量，避免比较三个分支重复计算；
 *  - 题目保证有且仅有一个解，循环外 return 只为编译通过；
 *  - 一般数据下 int 求和够用（本题 values 在 [-1000, 1000]），若值域大可改 long 防溢出。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m03_two_pointers;

import java.util.Arrays;

public class Q02_LeetCode_0167_Two_Sum_II_Input_Array_Is_Sorted {

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public int[] twoSum(int[] numbers, int target) {
            int left = 0;
            int right = numbers.length - 1;

            while (left < right) {
                // sum 只算一次；有序数组两端和与 target 比较即可排除一端
                int sum = numbers[left] + numbers[right];
                if (sum == target) {
                    // 题目要求 1-indexed
                    return new int[] { left + 1, right + 1 };
                } else if (sum > target) {
                    // 右端太大：right 与其右侧元素配 left 都只会更大
                    right--;
                } else {
                    // 左端太小：left 与其左侧元素配 right 都只会更小
                    left++;
                }
            }

            // 题面保证有唯一解，不会走到这里；仅为满足编译要求
            return new int[] { -1, -1 };
        }
    }

    public static void main(String[] args) {
        Solution solution = new Solution();

        // 题面示例
        check(solution.twoSum(new int[] {2, 7, 11, 15}, 9), new int[] {1, 2}, "题面示例 1");
        check(solution.twoSum(new int[] {2, 3, 4}, 6), new int[] {1, 3}, "题面示例 2");
        check(solution.twoSum(new int[] {-1, 0}, -1), new int[] {1, 2}, "题面示例 3");

        // 边界
        check(solution.twoSum(new int[] {0, 0, 3, 4}, 0), new int[] {1, 2}, "含两个 0");
        check(solution.twoSum(new int[] {1, 2, 3, 4, 4, 9, 56, 90}, 8), new int[] {4, 5}, "重复元素相邻");
        check(solution.twoSum(new int[] {-5, -3, -1, 2, 4}, 1), new int[] {2, 5}, "含负数");
        check(solution.twoSum(new int[] {1, 2}, 3), new int[] {1, 2}, "最小长度 2");

        // 暴力解法：同一批用例再跑一遍
        BruteForce brute = new BruteForce();
        check(brute.twoSum(new int[]{2, 7, 11, 15}, 9), new int[]{1, 2}, "[暴力] 题面示例 1");
        check(brute.twoSum(new int[]{2, 3, 4}, 6), new int[]{1, 3}, "[暴力] 题面示例 2");
        check(brute.twoSum(new int[]{-1, 0}, -1), new int[]{1, 2}, "[暴力] 题面示例 3");
        check(brute.twoSum(new int[]{0, 0, 3, 4}, 0), new int[]{1, 2}, "[暴力] 含两个 0");
        check(brute.twoSum(new int[]{1, 2, 3, 4, 4, 9, 56, 90}, 8), new int[]{4, 5}, "[暴力] 重复元素相邻");
        check(brute.twoSum(new int[]{-5, -3, -1, 2, 4}, 1), new int[]{2, 5}, "[暴力] 含负数");
        check(brute.twoSum(new int[]{1, 2}, 3), new int[]{1, 2}, "[暴力] 最小长度 2");
    }

    // 暴力解法：双重循环枚举所有 (i, j)，i < j，找到和为 target 的一对；时间 O(n²) / 空间 O(1)
    static class BruteForce {
        public int[] twoSum(int[] numbers, int target) {
            for (int i = 0; i < numbers.length; i++) {
                for (int j = i + 1; j < numbers.length; j++) {
                    if (numbers[i] + numbers[j] == target) {
                        // 题目要求 1-indexed
                        return new int[]{i + 1, j + 1};
                    }
                }
            }
            return new int[]{-1, -1};
        }
    }

    private static void check(int[] actual, int[] expected, String label) {
        boolean pass = Arrays.equals(actual, expected);
        System.out.printf("%-20s actual=%-10s expected=%-10s %s%n",
                label, Arrays.toString(actual), Arrays.toString(expected), pass ? "PASS" : "FAIL");
    }

}
