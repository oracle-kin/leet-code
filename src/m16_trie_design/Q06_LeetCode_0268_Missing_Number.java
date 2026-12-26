/*
 * ============================================================
 * [选做] 0268. Missing Number
 * 难度：Easy
 * 链接：https://leetcode.com/problems/missing-number/
 * 模块：16 Trie与设计
 * 题型标签：位运算 · XOR / 求和
 * ============================================================
 *
 * 做题前先写 3 行：
 * 1) 暴力：排序后检查 nums[i] == i，首个不等即答案，否则 n → O(n log n)。
 * 2) 优化：XOR 法：把 0..n 与数组元素全部异或，成对出现的下标/值抵消，剩缺失值；
 *          等价于求和法 n(n+1)/2 - sum(nums)。取 XOR 法避免大 n 溢出。
 * 3) 复杂度：时间 O(n) / 空间 O(1)。
 *
 * 不变量：设答案 ans = n 初始；遍历 i 后 ans = (0..n 与 nums[0..i] 的异或)；
 *        因为 nums 恰好缺少 ans，其余数各出现一次，最终所有非缺失值抵消。
 * 坑：答案可能是 n（数组包含 0..n-1），所以初始值必须包含 n；n=1 时缺 0 返回 0。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m16_trie_design;

import java.util.Arrays;

public class Q06_LeetCode_0268_Missing_Number {

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public int missingNumber(int[] nums) {
            int n = nums.length;
            // 初始值放 n，保证「缺 n」的情况也能得到 n
            int missing = n;
            for (int i = 0; i < n; i++) {
                // 下标 i 本身也属于 0..n-1 的完整集合
                missing ^= i ^ nums[i];
            }
            return missing;
        }
    }

    public static void main(String[] args) {
        Solution solution = new Solution();

        // 题面示例
        check(solution.missingNumber(new int[]{3, 0, 1}), 2, "示例 [3,0,1]");
        check(solution.missingNumber(new int[]{0, 1}), 2, "示例 缺 n [0,1]");
        check(solution.missingNumber(new int[]{9, 6, 4, 2, 3, 5, 7, 0, 1}), 8, "示例 [9,6,4,2,3,5,7,0,1]");

        // 边界：缺 0、缺 n、单元素、顺序/逆序
        check(solution.missingNumber(new int[]{1}), 0, "单元素缺 0");
        check(solution.missingNumber(new int[]{0}), 1, "单元素缺 n");
        check(solution.missingNumber(new int[]{1, 2}), 0, "缺 0 [1,2]");
        check(solution.missingNumber(new int[]{0, 1, 2, 3, 4, 5, 6, 7, 8, 9}), 10, "缺 n=10");
        check(solution.missingNumber(new int[]{0, 1, 2, 4, 5}), 3, "缺中间值 3");
        check(solution.missingNumber(new int[]{5, 4, 3, 2, 1, 0, 6}), 7, "逆序缺 7");
        check(solution.missingNumber(new int[]{2, 0, 3}), 1, "缺 1 [2,0,3]");

        // 暴力解法：同一批用例再跑一遍
        BruteForce brute = new BruteForce();
        check(brute.missingNumber(new int[]{3, 0, 1}), 2, "[暴力] 示例 [3,0,1]");
        check(brute.missingNumber(new int[]{0, 1}), 2, "[暴力] 示例 缺 n [0,1]");
        check(brute.missingNumber(new int[]{9, 6, 4, 2, 3, 5, 7, 0, 1}), 8, "[暴力] 示例 [9,6,4,2,3,5,7,0,1]");
        check(brute.missingNumber(new int[]{1}), 0, "[暴力] 单元素缺 0");
        check(brute.missingNumber(new int[]{0}), 1, "[暴力] 单元素缺 n");
        check(brute.missingNumber(new int[]{1, 2}), 0, "[暴力] 缺 0 [1,2]");
        check(brute.missingNumber(new int[]{0, 1, 2, 3, 4, 5, 6, 7, 8, 9}), 10, "[暴力] 缺 n=10");
        check(brute.missingNumber(new int[]{0, 1, 2, 4, 5}), 3, "[暴力] 缺中间值 3");
        check(brute.missingNumber(new int[]{5, 4, 3, 2, 1, 0, 6}), 7, "[暴力] 逆序缺 7");
        check(brute.missingNumber(new int[]{2, 0, 3}), 1, "[暴力] 缺 1 [2,0,3]");

        summary();
    }

    private static int passed = 0;
    private static int failed = 0;

    // 暴力解法：复制数组排序后检查 sorted[i] == i，首个不等即答案，否则为 n（不修改原数组）。
    // 时间 O(n log n) / 空间 O(n)。
    static class BruteForce {
        public int missingNumber(int[] nums) {
            int[] sorted = nums.clone();
            Arrays.sort(sorted);
            for (int i = 0; i < sorted.length; i++) {
                if (sorted[i] != i) {
                    return i;
                }
            }
            return sorted.length;
        }
    }

    private static void check(int actual, int expected, String label) {
        boolean ok = actual == expected;
        if (ok) passed++; else failed++;
        System.out.printf("%-36s actual=%-4d expected=%-4d %s%n",
                label, actual, expected, ok ? "PASS" : "FAIL");
    }

    private static void summary() {
        System.out.println(failed == 0 ? "ALL PASS (" + passed + " cases)"
                : "FAILURES: " + failed + " failed / " + (passed + failed) + " cases");
    }
}
