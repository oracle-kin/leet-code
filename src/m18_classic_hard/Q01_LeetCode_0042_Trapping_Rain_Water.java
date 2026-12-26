/*
 * ============================================================
 * [必做] 0042. Trapping Rain Water
 * 难度：Hard
 * 链接：https://leetcode.com/problems/trapping-rain-water/
 * 模块：18 经典hard
 * 题型标签：双指针/单调栈 · 接雨水
 * ============================================================
 *
 * 做题前先写 3 行（写在下面，不要只放在脑子里）：
 * 1) 暴力：对每个位置 i 向左右扫描求 maxLeft/maxRight，该格接水量为
 *    min(maxLeft, maxRight) - height[i]；时间 O(n²) / 空间 O(1)。
 * 2) 优化：双指针从两端相向而行，维护 leftMax/rightMax；哪边最大值更小就结算哪边，
 *    因为该侧当前柱子能接的水只由较小一侧的 max 决定（另一侧至少更高）。
 * 3) 复杂度：时间 O(n) / 空间 O(1)
 *
 * 不变量：leftMax = max(height[0..left])，rightMax = max(height[right..n-1])；
 * 当 leftMax < rightMax 时，位置 left 的水位由 leftMax 决定，可立即结算。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m18_classic_hard;

public class Q01_LeetCode_0042_Trapping_Rain_Water {

    public static void main(String[] args) {
        Solution solution = new Solution();
        BruteForce brute = new BruteForce();
        int passed = 0, failed = 0;

        // 题面示例
        if (check(solution.trap(new int[]{0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1}),
                6, "[0,1,0,2,1,0,1,3,2,1,2,1]")) passed++; else failed++;
        if (check(solution.trap(new int[]{4, 2, 0, 3, 2, 5}),
                9, "[4,2,0,3,2,5]")) passed++; else failed++;

        // 边界：空、单柱、两柱、全 0、全等高、V 形、单调
        if (check(solution.trap(new int[]{}), 0, "[] 空数组")) passed++; else failed++;
        if (check(solution.trap(new int[]{5}), 0, "[5] 单柱")) passed++; else failed++;
        if (check(solution.trap(new int[]{1, 2}), 0, "[1,2] 两柱")) passed++; else failed++;
        if (check(solution.trap(new int[]{0, 0, 0}), 0, "[0,0,0] 全 0")) passed++; else failed++;
        if (check(solution.trap(new int[]{3, 3, 3}), 0, "[3,3,3] 全等高")) passed++; else failed++;
        if (check(solution.trap(new int[]{5, 0, 5}), 5, "[5,0,5] V 形")) passed++; else failed++;
        if (check(solution.trap(new int[]{5, 4, 3, 2, 1}), 0, "[5,4,3,2,1] 单调递减")) passed++; else failed++;
        if (check(solution.trap(new int[]{2, 0, 2, 0, 2}), 4, "[2,0,2,0,2] 两个凹槽")) passed++; else failed++;

        // 暴力解法：同一批用例再跑一遍
        if (check(brute.trap(new int[]{0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1}),
                6, "[暴力] [0,1,0,2,1,0,1,3,2,1,2,1]")) passed++;
        else failed++;
        if (check(brute.trap(new int[]{4, 2, 0, 3, 2, 5}),
                9, "[暴力] [4,2,0,3,2,5]")) passed++;
        else failed++;
        if (check(brute.trap(new int[]{}), 0, "[暴力] [] 空数组")) passed++;
        else failed++;
        if (check(brute.trap(new int[]{5}), 0, "[暴力] [5] 单柱")) passed++;
        else failed++;
        if (check(brute.trap(new int[]{1, 2}), 0, "[暴力] [1,2] 两柱")) passed++;
        else failed++;
        if (check(brute.trap(new int[]{0, 0, 0}), 0, "[暴力] [0,0,0] 全 0")) passed++;
        else failed++;
        if (check(brute.trap(new int[]{3, 3, 3}), 0, "[暴力] [3,3,3] 全等高")) passed++;
        else failed++;
        if (check(brute.trap(new int[]{5, 0, 5}), 5, "[暴力] [5,0,5] V 形")) passed++;
        else failed++;
        if (check(brute.trap(new int[]{5, 4, 3, 2, 1}), 0, "[暴力] [5,4,3,2,1] 单调递减")) passed++;
        else failed++;
        if (check(brute.trap(new int[]{2, 0, 2, 0, 2}), 4, "[暴力] [2,0,2,0,2] 两个凹槽")) passed++;
        else failed++;

        System.out.println(failed == 0 ? "ALL PASS (" + passed + "/" + passed + ")"
                : "FAILED: " + failed + " / " + (passed + failed) + " cases");
    }

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public int trap(int[] height) {
            if (height == null || height.length < 3) {
                return 0;
            }
            int left = 0, right = height.length - 1;
            int leftMax = height[left], rightMax = height[right];
            int water = 0;
            while (left < right) {
                if (leftMax < rightMax) {
                    // 左侧上限更小：left+1 处的水位由 leftMax 决定
                    left++;
                    leftMax = Math.max(leftMax, height[left]);
                    water += leftMax - height[left];
                } else {
                    // 右侧上限更小：right-1 处的水位由 rightMax 决定
                    right--;
                    rightMax = Math.max(rightMax, height[right]);
                    water += rightMax - height[right];
                }
            }
            return water;
        }
    }

    // 暴力解法：对每个位置 i 向左右扫描求 maxLeft/maxRight，累加 min(maxLeft, maxRight) - height[i]。
    // 时间 O(n²) / 空间 O(1)。
    static class BruteForce {
        public int trap(int[] height) {
            if (height == null || height.length < 3) {
                return 0;
            }
            int water = 0;
            for (int i = 1; i < height.length - 1; i++) {
                int maxLeft = 0, maxRight = 0;
                for (int j = 0; j <= i; j++) {
                    maxLeft = Math.max(maxLeft, height[j]);
                }
                for (int j = i; j < height.length; j++) {
                    maxRight = Math.max(maxRight, height[j]);
                }
                water += Math.min(maxLeft, maxRight) - height[i];
            }
            return water;
        }
    }

    private static boolean check(int actual, int expected, String label) {
        boolean ok = actual == expected;
        System.out.printf("%-34s actual=%-3d expected=%-3d %s%n",
                label, actual, expected, ok ? "PASS" : "FAIL");
        return ok;
    }
}
