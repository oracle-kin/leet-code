/*
 * ============================================================
 * [必做] 0152. Maximum Product Subarray
 * 难度：Medium
 * 链接：https://leetcode.com/problems/maximum-product-subarray/
 * 模块：13 动态规划一
 * 题型标签：状态机 · 最大乘积
 * ============================================================
 *
 * 做题前先写 3 行（写在下面，不要只放在脑子里）：
 * 1) 暴力：枚举所有子数组求乘积，O(n^2)
 * 2) 优化：同时维护以 i 结尾的最大积与最小积（负数乘最小积会变最大），滚动更新
 * 3) 复杂度：时间 O(n) / 空间 O(1)
 *
 * 不变量：maxProd/minProd 分别表示以 nums[i-1] 结尾的子数组乘积的最大/最小值。
 * 边界/坑：元素可为负，不能只留最大值；0 会归零但自身可作为新起点；全负时答案是最大的单个负数或偶数长度乘积。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m13_dynamic_programming_1;

public class Q08_LeetCode_0152_Maximum_Product_Subarray {

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public int maxProduct(int[] nums) {
            if (nums == null || nums.length == 0) {
                return 0;
            }
            int maxProd = nums[0]; // 以当前元素结尾的最大积
            int minProd = nums[0]; // 以当前元素结尾的最小积
            int ans = nums[0];
            for (int i = 1; i < nums.length; i++) {
                int cur = nums[i];
                int prevMax = maxProd;
                int prevMin = minProd;
                // 负负得正：最大积也可能来自“之前的最小积 * 当前负数”
                maxProd = Math.max(cur, Math.max(prevMax * cur, prevMin * cur));
                minProd = Math.min(cur, Math.min(prevMax * cur, prevMin * cur));
                ans = Math.max(ans, maxProd);
            }
            return ans;
        }
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        check("示例1 [2,3,-2,4]", s.maxProduct(new int[]{2, 3, -2, 4}), 6);
        check("示例2 [-2,0,-1]", s.maxProduct(new int[]{-2, 0, -1}), 0);
        check("负负得正 [-2,3,-4]", s.maxProduct(new int[]{-2, 3, -4}), 24);
        check("单元素 [0]", s.maxProduct(new int[]{0}), 0);
        check("单元素 [-2]", s.maxProduct(new int[]{-2}), -2);
        check("全负 [-1,-2,-3]", s.maxProduct(new int[]{-1, -2, -3}), 6);
        check("零分隔 [0,2]", s.maxProduct(new int[]{0, 2}), 2);
        check("零分隔 [2,0,3]", s.maxProduct(new int[]{2, 0, 3}), 3);
        check("综合 [2,-5,-2,-4,3]", s.maxProduct(new int[]{2, -5, -2, -4, 3}), 24);
        check("九个 -10 边界",
                s.maxProduct(new int[]{-10, -10, -10, -10, -10, -10, -10, -10, -10}), 100000000);

        // 暴力解法：同一批用例再跑一遍
        BruteForce brute = new BruteForce();
        check("[暴力] 示例1 [2,3,-2,4]", brute.maxProduct(new int[]{2, 3, -2, 4}), 6);
        check("[暴力] 示例2 [-2,0,-1]", brute.maxProduct(new int[]{-2, 0, -1}), 0);
        check("[暴力] 负负得正 [-2,3,-4]", brute.maxProduct(new int[]{-2, 3, -4}), 24);
        check("[暴力] 单元素 [0]", brute.maxProduct(new int[]{0}), 0);
        check("[暴力] 单元素 [-2]", brute.maxProduct(new int[]{-2}), -2);
        check("[暴力] 全负 [-1,-2,-3]", brute.maxProduct(new int[]{-1, -2, -3}), 6);
        check("[暴力] 零分隔 [0,2]", brute.maxProduct(new int[]{0, 2}), 2);
        check("[暴力] 零分隔 [2,0,3]", brute.maxProduct(new int[]{2, 0, 3}), 3);
        check("[暴力] 综合 [2,-5,-2,-4,3]", brute.maxProduct(new int[]{2, -5, -2, -4, 3}), 24);
        check("[暴力] 九个 -10 边界",
                brute.maxProduct(new int[]{-10, -10, -10, -10, -10, -10, -10, -10, -10}), 100000000);
        printSummary();
    }

    // 暴力解法：枚举所有子数组 [i..j] 并累乘，记录最大乘积。
    // 时间 O(n²) / 空间 O(1)。
    static class BruteForce {
        public int maxProduct(int[] nums) {
            if (nums == null || nums.length == 0) {
                return 0;
            }
            int best = nums[0];
            for (int i = 0; i < nums.length; i++) {
                int prod = 1;
                for (int j = i; j < nums.length; j++) {
                    prod *= nums[j];
                    best = Math.max(best, prod);
                }
            }
            return best;
        }
    }

    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, int actual, int expected) {
        boolean ok = actual == expected;
        if (ok) {
            passed++;
        } else {
            failed++;
        }
        System.out.println((ok ? "PASS" : "FAIL") + " | " + name + " | actual=" + actual
                + (ok ? "" : " expected=" + expected));
    }

    private static void printSummary() {
        System.out.println("SUMMARY: " + (failed == 0 ? "ALL PASS" : failed + " FAILED")
                + " (" + passed + "/" + (passed + failed) + ")");
        if (failed > 0) {
            System.exit(1);
        }
    }
}
