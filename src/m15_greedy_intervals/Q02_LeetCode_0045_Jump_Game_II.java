/*
 * ============================================================
 * [必做] 0045. Jump Game II
 * 难度：Medium
 * 链接：https://leetcode.com/problems/jump-game-ii/
 * 模块：15 贪心与区间
 * 题型标签：贪心 · 最少步数
 * ============================================================
 *
 * 做题前先写 3 行（写在下面，不要只放在脑子里）：
 * 1) 暴力：BFS/DFS 枚举每层所有可达位置，找最早到达末尾的层数；最坏指数级。
 * 2) 优化：把每跳可达范围看成一层区间；在 [0, currentEnd] 内扫描时记录下一层最远边界
 *    farthest，扫到 currentEnd 时必须再跳一步，然后进入下一层。
 * 3) 复杂度：时间 O(n) / 空间 O(1)
 *
 * 不变量：跳 jumps 步后能到达的最远下标是 currentEnd；farthest 是再多跳一步的最远下标。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m15_greedy_intervals;

public class Q02_LeetCode_0045_Jump_Game_II {

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public int jump(int[] nums) {
            int jumps = 0;
            int currentEnd = 0; // 当前跳数能到达的最远下标
            int farthest = 0;   // 从当前层任意位置多跳一步能到达的最远下标
            // 题目保证一定能到达末尾；到 n-1 的前一个位置即可停
            for (int i = 0; i < nums.length - 1; i++) {
                farthest = Math.max(farthest, i + nums[i]);
                if (i == currentEnd) {
                    jumps++;
                    currentEnd = farthest;
                }
            }
            return jumps;
        }
    }

    public static void main(String[] args) {
        Solution solution = new Solution();
        int passed = 0, failed = 0;

        // 题面示例
        int r1 = solution.jump(new int[]{2, 3, 1, 1, 4});
        passed += r1 == 2 ? 1 : 0; failed += r1 == 2 ? 0 : 1;
        System.out.printf("%-36s actual=%-3d expected=%-3d %s%n", "[2,3,1,1,4]", r1, 2, r1 == 2 ? "PASS" : "FAIL");

        int r2 = solution.jump(new int[]{2, 3, 0, 1, 4});
        passed += r2 == 2 ? 1 : 0; failed += r2 == 2 ? 0 : 1;
        System.out.printf("%-36s actual=%-3d expected=%-3d %s%n", "[2,3,0,1,4]", r2, 2, r2 == 2 ? "PASS" : "FAIL");

        // 边界：单元素、空数组、全 1、一步到位
        int r3 = solution.jump(new int[]{0});
        passed += r3 == 0 ? 1 : 0; failed += r3 == 0 ? 0 : 1;
        System.out.printf("%-36s actual=%-3d expected=%-3d %s%n", "[0] 单元素", r3, 0, r3 == 0 ? "PASS" : "FAIL");

        int r4 = solution.jump(new int[]{});
        passed += r4 == 0 ? 1 : 0; failed += r4 == 0 ? 0 : 1;
        System.out.printf("%-36s actual=%-3d expected=%-3d %s%n", "[] 空数组", r4, 0, r4 == 0 ? "PASS" : "FAIL");

        int r5 = solution.jump(new int[]{1});
        passed += r5 == 0 ? 1 : 0; failed += r5 == 0 ? 0 : 1;
        System.out.printf("%-36s actual=%-3d expected=%-3d %s%n", "[1] 单元素", r5, 0, r5 == 0 ? "PASS" : "FAIL");

        int r6 = solution.jump(new int[]{2, 0, 0});
        passed += r6 == 1 ? 1 : 0; failed += r6 == 1 ? 0 : 1;
        System.out.printf("%-36s actual=%-3d expected=%-3d %s%n", "[2,0,0]", r6, 1, r6 == 1 ? "PASS" : "FAIL");

        int r7 = solution.jump(new int[]{1, 1, 1});
        passed += r7 == 2 ? 1 : 0; failed += r7 == 2 ? 0 : 1;
        System.out.printf("%-36s actual=%-3d expected=%-3d %s%n", "[1,1,1]", r7, 2, r7 == 2 ? "PASS" : "FAIL");

        int r8 = solution.jump(new int[]{1, 2, 1, 1});
        passed += r8 == 2 ? 1 : 0; failed += r8 == 2 ? 0 : 1;
        System.out.printf("%-36s actual=%-3d expected=%-3d %s%n", "[1,2,1,1]", r8, 2, r8 == 2 ? "PASS" : "FAIL");

        int r9 = solution.jump(new int[]{5, 1, 1, 1, 1, 1});
        passed += r9 == 1 ? 1 : 0; failed += r9 == 1 ? 0 : 1;
        System.out.printf("%-36s actual=%-3d expected=%-3d %s%n", "[5,1,1,1,1,1]", r9, 1, r9 == 1 ? "PASS" : "FAIL");

        System.out.println(failed == 0 ? "ALL PASS (" + passed + "/" + passed + ")"
                : "FAILED: " + failed + " / " + (passed + failed) + " cases");
    }
}
