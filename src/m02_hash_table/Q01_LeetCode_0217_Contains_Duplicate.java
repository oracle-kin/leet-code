/*
 * ============================================================
 * [必做] 0217. Contains Duplicate
 * 难度：Easy
 * 链接：https://leetcode.com/problems/contains-duplicate/
 * 模块：02 哈希表
 * 题型标签：HashSet · 存在性
 * ============================================================
 *
 * 做题前先写 3 行（写在下面，不要只放在脑子里）：
 * 1) 暴力：两两比较，相等即返回 true。时间 O(n²) / 空间 O(1)。
 * 2) 优化：HashSet 边遍历边加入，add 失败说明已出现过。时间 O(n) / 空间 O(n)。
 * 3) 复杂度：时间 O(n) / 空间 O(n)。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m02_hash_table;

import java.util.HashSet;
import java.util.Set;

public class Q01_LeetCode_0217_Contains_Duplicate {

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public boolean containsDuplicate(int[] nums) {
            Set<Integer> set = new HashSet<>();
            for (int x : nums) {
                // 添加失败 = 已存在 = 有重复
                if (!set.add(x)) {
                    // 题目要求检查是否有重复元素
                    return true;
                }
            }
            return false;
        }
    }

    public static void main(String[] args) {
        Solution solution = new Solution();

        // 题面示例
        check(solution.containsDuplicate(new int[]{1, 2, 3, 1}), true, "[1,2,3,1]");
        check(solution.containsDuplicate(new int[]{1, 2, 3, 4}), false, "[1,2,3,4]");
        check(solution.containsDuplicate(new int[]{1, 1, 1, 3, 3, 4, 3, 2, 4, 2}), true, "[1,1,1,3,3,4,3,2,4,2]");

        // 边界
        check(solution.containsDuplicate(new int[]{}), false, "空数组");
        check(solution.containsDuplicate(new int[]{7}), false, "单元素");
        check(solution.containsDuplicate(new int[]{-1, -1}), true, "负数重复");
        check(solution.containsDuplicate(new int[]{0, Integer.MIN_VALUE, Integer.MAX_VALUE}), false, "极值不重复");
    }

    private static void check(boolean actual, boolean expected, String label) {
        System.out.printf("%-32s actual=%-5b expected=%-5b %s%n",
                label, actual, expected, actual == expected ? "PASS" : "FAIL");
    }
}
