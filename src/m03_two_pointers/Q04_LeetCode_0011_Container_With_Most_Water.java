/*
 * ============================================================
 * [必做] 0011. Container With Most Water
 * 难度：Medium
 * 链接：https://leetcode.com/problems/container-with-most-water/
 * 模块：03 双指针
 * 题型标签：对撞 · 移动短板
 * ============================================================
 *
 * 做题前先写 3 行（写在下面，不要只放在脑子里）：
 * 1) 暴力：枚举所有 (i, j)，i < j，面积 = min(h[i], h[j]) * (j - i)，取最大值；
 *          时间 O(n²) / 空间 O(1)。
 * 2) 优化：左右对撞指针，每轮用两端柱子算面积并更新 max，然后移动较短的一侧；
 *          时间 O(n) / 空间 O(1)。
 * 3) 复杂度：时间 O(n)（左右指针合计最多走 n 步）/ 空间 O(1)。
 *
 * 不变量：当前区间 [left, right] 外已排除的柱子不可能是更优解的一端，答案仍在区间内。
 * 为什么只移动短板：宽 (right - left) 变小，高度受短边限制不会超过当前短板，
 *                  所以移动长边后面积必不增，长边这一端可以安全排除。
 * 坑：
 *  - 循环条件 left < right（同一根柱子不能两边复用）；
 *  - 先算面积再移动指针，顺序反了会漏掉当前这一对；
 *  - 两边高度相等时移动哪边都行，面积不会变大；
 *  - 高度含 0、全部相等等边界都正常返回 0 / 正确值。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m03_two_pointers;

public class Q04_LeetCode_0011_Container_With_Most_Water {

    public static void main(String[] args) {
        Solution solution = new Solution();

        // 题面示例
        check(solution.maxArea(new int[] {1, 8, 6, 2, 5, 4, 8, 3, 7}), 49, "题面示例 1");
        check(solution.maxArea(new int[] {1, 1}), 1, "题面示例 2");

        // 边界
        check(solution.maxArea(new int[] {0, 0}), 0, "全为 0");
        check(solution.maxArea(new int[] {0, 5}), 0, "一边为 0");
        check(solution.maxArea(new int[] {4, 3, 2, 1, 4}), 16, "对称两端最高");
        check(solution.maxArea(new int[] {1, 2, 1}), 2, "中间高两端低");
        check(solution.maxArea(new int[] {2, 2, 2, 2}), 6, "全部相等");
        check(solution.maxArea(new int[] {1, 100, 100, 1}), 100, "相邻两根高柱");

        // 暴力解法：同一批用例再跑一遍
        BruteForce brute = new BruteForce();
        check(brute.maxArea(new int[]{1, 8, 6, 2, 5, 4, 8, 3, 7}), 49, "[暴力] 题面示例 1");
        check(brute.maxArea(new int[]{1, 1}), 1, "[暴力] 题面示例 2");
        check(brute.maxArea(new int[]{0, 0}), 0, "[暴力] 全为 0");
        check(brute.maxArea(new int[]{0, 5}), 0, "[暴力] 一边为 0");
        check(brute.maxArea(new int[]{4, 3, 2, 1, 4}), 16, "[暴力] 对称两端最高");
        check(brute.maxArea(new int[]{1, 2, 1}), 2, "[暴力] 中间高两端低");
        check(brute.maxArea(new int[]{2, 2, 2, 2}), 6, "[暴力] 全部相等");
        check(brute.maxArea(new int[]{1, 100, 100, 1}), 100, "[暴力] 相邻两根高柱");
    }

    static class Solution {

        // 优化：对撞指针 + 移动短板，O(n) / O(1)
        public int maxArea(int[] height) {
            int left = 0;
            int right = height.length - 1;
            int max = 0;

            while (left < right) {
                // 面积由较短一侧决定
                int h = Math.min(height[left], height[right]);
                max = Math.max(max, h * (right - left));

                // 移动较短一侧：长边一侧不可能再给出更大面积
                if (height[left] < height[right]) {
                    left++;
                } else {
                    right--;
                }
            }
            return max;
        }
    }

    // 暴力解法：枚举所有 (i, j)，面积 = min(h[i], h[j]) * (j - i)，取最大值；时间 O(n²) / 空间 O(1)
    static class BruteForce {
        public int maxArea(int[] height) {
            int max = 0;
            for (int i = 0; i < height.length; i++) {
                for (int j = i + 1; j < height.length; j++) {
                    int area = Math.min(height[i], height[j]) * (j - i);
                    max = Math.max(max, area);
                }
            }
            return max;
        }
    }

    private static void check(int actual, int expected, String label) {
        System.out.printf("%-24s actual=%-5d expected=%-5d %s%n",
                label, actual, expected, actual == expected ? "PASS" : "FAIL");
    }

}
