/*
 * ============================================================
 * [必做] 0287. Find the Duplicate Number
 * 难度：Medium
 * 链接：https://leetcode.com/problems/find-the-duplicate-number/
 * 模块：17 高频混合
 * 题型标签：环检测 · 重复数
 * ============================================================
 *
 * 做题前先写 3 行：
 * 1) 暴力：排序后找相邻相等 / HashSet 判重 → O(n log n) 或 O(n) 时间，会修改数组或 O(n) 空间。
 * 2) 优化：把下标 i -> nums[i] 看成有向图；值域 [1,n] 且 n+1 个点，必存在环，环入口就是重复数。
 *          用 Floyd 龟兔赛跑：快慢指针相遇后，一个从 nums[0] 重新出发，与慢指针同速再次相遇处即入口。
 * 3) 复杂度：时间 O(n) / 空间 O(1)，不修改数组。
 *
 * 不变量：快指针每次走两步、慢指针一步；相遇点满足「从起点到入口距离」与「相遇点到入口距离」同余；
 *        因此两指针同速再次相遇必在环入口，即重复数。
 * 坑：初始都从 nums[0] 而不是 0 开始（0 不在值域内，也没有指向 0 的边）；
 *     必须用 do-while 先走一步，否则初始相等直接结束；题目保证只有一个重复数且值在 [1,n]。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m17_high_frequency_mixed;

import java.util.HashSet;
import java.util.Set;

public class Q08_LeetCode_0287_Find_the_Duplicate_Number {

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public int findDuplicate(int[] nums) {
            // 第一阶段：龟兔赛跑，找到环内相遇点
            int slow = nums[0];
            int fast = nums[0];
            do {
                slow = nums[slow];
                fast = nums[nums[fast]];
            } while (slow != fast);

            // 第二阶段：一个从头出发，一个从相遇点出发，同速前进，相遇即环入口（重复值）
            int ptr1 = nums[0];
            int ptr2 = slow;
            while (ptr1 != ptr2) {
                ptr1 = nums[ptr1];
                ptr2 = nums[ptr2];
            }
            return ptr1;
        }
    }

    public static void main(String[] args) {
        Solution solution = new Solution();

        // 题面示例
        check(solution.findDuplicate(new int[]{1, 3, 4, 2, 2}), 2, "示例 [1,3,4,2,2]");
        check(solution.findDuplicate(new int[]{3, 1, 3, 4, 2}), 3, "示例 [3,1,3,4,2]");

        // 边界：最小长度、重复值在首/尾、多次重复、自环、重复值较大
        check(solution.findDuplicate(new int[]{1, 1}), 1, "最小 [1,1]");
        check(solution.findDuplicate(new int[]{1, 2, 2}), 2, "重复在末尾 [1,2,2]");
        check(solution.findDuplicate(new int[]{2, 2, 2, 2, 2}), 2, "全部相同");
        check(solution.findDuplicate(new int[]{1, 4, 4, 2, 4}), 4, "重复 3 次");
        check(solution.findDuplicate(new int[]{2, 5, 9, 6, 9, 3, 8, 9, 7, 1}), 9, "重复 9");
        check(solution.findDuplicate(new int[]{1, 3, 2, 3}), 3, "尾部自环 [1,3,2,3]");
        check(solution.findDuplicate(new int[]{4, 3, 1, 4, 2}), 4, "重复 4");

        // 暴力解法：同一批用例再跑一遍
        BruteForce brute = new BruteForce();
        check(brute.findDuplicate(new int[]{1, 3, 4, 2, 2}), 2, "[暴力] 示例 [1,3,4,2,2]");
        check(brute.findDuplicate(new int[]{3, 1, 3, 4, 2}), 3, "[暴力] 示例 [3,1,3,4,2]");
        check(brute.findDuplicate(new int[]{1, 1}), 1, "[暴力] 最小 [1,1]");
        check(brute.findDuplicate(new int[]{1, 2, 2}), 2, "[暴力] 重复在末尾 [1,2,2]");
        check(brute.findDuplicate(new int[]{2, 2, 2, 2, 2}), 2, "[暴力] 全部相同");
        check(brute.findDuplicate(new int[]{1, 4, 4, 2, 4}), 4, "[暴力] 重复 3 次");
        check(brute.findDuplicate(new int[]{2, 5, 9, 6, 9, 3, 8, 9, 7, 1}), 9, "[暴力] 重复 9");
        check(brute.findDuplicate(new int[]{1, 3, 2, 3}), 3, "[暴力] 尾部自环 [1,3,2,3]");
        check(brute.findDuplicate(new int[]{4, 3, 1, 4, 2}), 4, "[暴力] 重复 4");

        summary();
    }

    private static int passed = 0;
    private static int failed = 0;

    // 暴力解法：HashSet 判重，首次遇到已存在的数即为重复数（不修改数组）。
    // 时间 O(n) / 空间 O(n)。
    static class BruteForce {
        public int findDuplicate(int[] nums) {
            Set<Integer> seen = new HashSet<>();
            for (int num : nums) {
                if (!seen.add(num)) {
                    return num;
                }
            }
            return -1;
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
