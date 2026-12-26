/*
 * ============================================================
 * [必做] 0055. Jump Game
 * 难度：Medium
 * 链接：https://leetcode.com/problems/jump-game/
 * 模块：15 贪心与区间
 * 题型标签：贪心 · 最远覆盖
 * ============================================================
 *
 * 做题前先写 3 行（写在下面，不要只放在脑子里）：
 * 1) 暴力：从下标 0 出发 DFS/BFS 尝试所有可跳步数，看能否到达末尾。指数级。
 * 2) 优化：贪心维护当前能到达的最远下标 maxReach；遍历中若 i > maxReach 说明断开，否则
 *    maxReach = max(maxReach, i + nums[i])，一旦覆盖到末尾即可返回 true。
 * 3) 复杂度：时间 O(n) / 空间 O(1)
 *
 * 不变量：处理完下标 i 后，maxReach 是 [0..i] 中任意位置起跳能达到的最远下标。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m15_greedy_intervals;

public class Q01_LeetCode_0055_Jump_Game {

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public boolean canJump(int[] nums) {
            int maxReach = 0;
            for (int i = 0; i < nums.length; i++) {
                // 当前位置已经超出此前所有位置能覆盖的范围，无法到达
                if (i > maxReach) {
                    return false;
                }
                // 从 i 起跳后可覆盖的最远下标
                maxReach = Math.max(maxReach, i + nums[i]);
                if (maxReach >= nums.length - 1) {
                    return true;
                }
            }
            return true;
        }
    }

    public static void main(String[] args) {
        Solution solution = new Solution();
        int passed = 0, failed = 0;

        // 题面示例
        boolean r1 = solution.canJump(new int[]{2, 3, 1, 1, 4});
        passed += r1 ? 1 : 0; failed += r1 ? 0 : 1;
        System.out.printf("%-36s actual=%-5b expected=%-5b %s%n", "[2,3,1,1,4]", r1, true, r1 ? "PASS" : "FAIL");

        boolean r2 = solution.canJump(new int[]{3, 2, 1, 0, 4});
        passed += !r2 ? 1 : 0; failed += !r2 ? 0 : 1;
        System.out.printf("%-36s actual=%-5b expected=%-5b %s%n", "[3,2,1,0,4]", r2, false, !r2 ? "PASS" : "FAIL");

        // 边界：单元素（已在终点）、空数组、起点为 0、跳到 0 后卡住
        boolean r3 = solution.canJump(new int[]{0});
        passed += r3 ? 1 : 0; failed += r3 ? 0 : 1;
        System.out.printf("%-36s actual=%-5b expected=%-5b %s%n", "[0] 单元素", r3, true, r3 ? "PASS" : "FAIL");

        boolean r4 = solution.canJump(new int[]{});
        passed += r4 ? 1 : 0; failed += r4 ? 0 : 1;
        System.out.printf("%-36s actual=%-5b expected=%-5b %s%n", "[] 空数组", r4, true, r4 ? "PASS" : "FAIL");

        boolean r5 = solution.canJump(new int[]{0, 1});
        passed += !r5 ? 1 : 0; failed += !r5 ? 0 : 1;
        System.out.printf("%-36s actual=%-5b expected=%-5b %s%n", "[0,1] 起点跳不动", r5, false, !r5 ? "PASS" : "FAIL");

        boolean r6 = solution.canJump(new int[]{2, 0, 0});
        passed += r6 ? 1 : 0; failed += r6 ? 0 : 1;
        System.out.printf("%-36s actual=%-5b expected=%-5b %s%n", "[2,0,0] 一步到末尾", r6, true, r6 ? "PASS" : "FAIL");

        boolean r7 = solution.canJump(new int[]{1, 1, 1});
        passed += r7 ? 1 : 0; failed += r7 ? 0 : 1;
        System.out.printf("%-36s actual=%-5b expected=%-5b %s%n", "[1,1,1] 逐个跳", r7, true, r7 ? "PASS" : "FAIL");

        boolean r8 = solution.canJump(new int[]{1, 0, 1});
        passed += !r8 ? 1 : 0; failed += !r8 ? 0 : 1;
        System.out.printf("%-36s actual=%-5b expected=%-5b %s%n", "[1,0,1] 被 0 卡住", r8, false, !r8 ? "PASS" : "FAIL");

        // 暴力解法：同一批用例再跑一遍
        BruteForce brute = new BruteForce();

        boolean b1 = brute.canJump(new int[]{2, 3, 1, 1, 4});
        passed += b1 ? 1 : 0;
        failed += b1 ? 0 : 1;
        System.out.printf("%-36s actual=%-5b expected=%-5b %s%n", "[暴力] [2,3,1,1,4]", b1, true, b1 ? "PASS" : "FAIL");

        boolean b2 = brute.canJump(new int[]{3, 2, 1, 0, 4});
        passed += !b2 ? 1 : 0;
        failed += !b2 ? 0 : 1;
        System.out.printf("%-36s actual=%-5b expected=%-5b %s%n", "[暴力] [3,2,1,0,4]", b2, false, !b2 ? "PASS" : "FAIL");

        boolean b3 = brute.canJump(new int[]{0});
        passed += b3 ? 1 : 0;
        failed += b3 ? 0 : 1;
        System.out.printf("%-36s actual=%-5b expected=%-5b %s%n", "[暴力] [0] 单元素", b3, true, b3 ? "PASS" : "FAIL");

        boolean b4 = brute.canJump(new int[]{});
        passed += b4 ? 1 : 0;
        failed += b4 ? 0 : 1;
        System.out.printf("%-36s actual=%-5b expected=%-5b %s%n", "[暴力] [] 空数组", b4, true, b4 ? "PASS" : "FAIL");

        boolean b5 = brute.canJump(new int[]{0, 1});
        passed += !b5 ? 1 : 0;
        failed += !b5 ? 0 : 1;
        System.out.printf("%-36s actual=%-5b expected=%-5b %s%n", "[暴力] [0,1] 起点跳不动", b5, false, !b5 ? "PASS" : "FAIL");

        boolean b6 = brute.canJump(new int[]{2, 0, 0});
        passed += b6 ? 1 : 0;
        failed += b6 ? 0 : 1;
        System.out.printf("%-36s actual=%-5b expected=%-5b %s%n", "[暴力] [2,0,0] 一步到末尾", b6, true, b6 ? "PASS" : "FAIL");

        boolean b7 = brute.canJump(new int[]{1, 1, 1});
        passed += b7 ? 1 : 0;
        failed += b7 ? 0 : 1;
        System.out.printf("%-36s actual=%-5b expected=%-5b %s%n", "[暴力] [1,1,1] 逐个跳", b7, true, b7 ? "PASS" : "FAIL");

        boolean b8 = brute.canJump(new int[]{1, 0, 1});
        passed += !b8 ? 1 : 0;
        failed += !b8 ? 0 : 1;
        System.out.printf("%-36s actual=%-5b expected=%-5b %s%n", "[暴力] [1,0,1] 被 0 卡住", b8, false, !b8 ? "PASS" : "FAIL");

        System.out.println(failed == 0 ? "ALL PASS (" + passed + "/" + passed + ")"
                : "FAILED: " + failed + " / " + (passed + failed) + " cases");
    }

    // 暴力解法：从下标 0 出发 dfs 尝试所有可跳步数，标记访问避免重复。
    // 时间 O(n^2) / 空间 O(n)。
    static class BruteForce {
        public boolean canJump(int[] nums) {
            if (nums == null || nums.length == 0) {
                return true;
            }
            boolean[] visited = new boolean[nums.length];
            return dfs(nums, 0, visited);
        }

        private boolean dfs(int[] nums, int pos, boolean[] visited) {
            if (pos >= nums.length - 1) {
                return true;
            }
            if (visited[pos]) {
                return false;
            }
            visited[pos] = true;
            for (int step = 1; step <= nums[pos]; step++) {
                if (dfs(nums, pos + step, visited)) {
                    return true;
                }
            }
            return false;
        }
    }
}
