/*
 * ============================================================
 * [必做] 0547. Number of Provinces
 * 难度：Medium
 * 链接：https://leetcode.com/problems/number-of-provinces/
 * 模块：12 图论
 * 题型标签：连通分量 · DFS/并查集
 * ============================================================
 *
 * 做题前先写 3 行（写在下面，不要只放在脑子里）：
 * 1) 暴力：枚举所有城市对，用 BFS/DFS 求连通分量个数 → O(n²)
 * 2) 优化：遍历城市，遇到未访问点省份数 +1 并 DFS 标记整个连通块；邻接矩阵本身 O(n²)
 * 3) 复杂度：时间 O(n²) / 空间 O(n)（visited 与递归栈）
 *
 * 不变量：visited[i] 为 true 表示城市 i 已归入某个已计数的省份；每次从新起点 DFS 覆盖整块。
 * 坑：isConnected 是对称矩阵；对角线 isConnected[i][i] 不重复计数；只扩展值为 1 的边。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m12_graph;

public class Q05_LeetCode_0547_Number_of_Provinces {

    private static int passed = 0;
    private static int failed = 0;

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public int findCircleNum(int[][] isConnected) {
            int n = isConnected.length;
            if (n == 0) {
                return 0;
            }
            boolean[] visited = new boolean[n];
            int provinces = 0;
            for (int i = 0; i < n; i++) {
                if (!visited[i]) {
                    provinces++;
                    dfs(i, isConnected, visited);
                }
            }
            return provinces;
        }

        private void dfs(int city, int[][] isConnected, boolean[] visited) {
            visited[city] = true;
            for (int next = 0; next < isConnected.length; next++) {
                if (isConnected[city][next] == 1 && !visited[next]) {
                    dfs(next, isConnected, visited);
                }
            }
        }
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        check("example1", s.findCircleNum(new int[][]{
                {1, 1, 0}, {1, 1, 0}, {0, 0, 1}
        }), 2);
        check("example2", s.findCircleNum(new int[][]{
                {1, 0, 0}, {0, 1, 0}, {0, 0, 1}
        }), 3);
        check("two provinces of size 2", s.findCircleNum(new int[][]{
                {1, 0, 0, 1}, {0, 1, 1, 0}, {0, 1, 1, 0}, {1, 0, 0, 1}
        }), 2);
        check("single city", s.findCircleNum(new int[][]{{1}}), 1);
        check("all connected 4", s.findCircleNum(new int[][]{
                {1, 1, 1, 1}, {1, 1, 1, 1}, {1, 1, 1, 1}, {1, 1, 1, 1}
        }), 1);
        check("three cities all connected", s.findCircleNum(new int[][]{
                {1, 1, 1}, {1, 1, 1}, {1, 1, 1}
        }), 1);

        // 暴力解法：同一批用例再跑一遍
        BruteForce brute = new BruteForce();
        check("[暴力] example1", brute.findCircleNum(new int[][]{
                {1, 1, 0}, {1, 1, 0}, {0, 0, 1}
        }), 2);
        check("[暴力] example2", brute.findCircleNum(new int[][]{
                {1, 0, 0}, {0, 1, 0}, {0, 0, 1}
        }), 3);
        check("[暴力] two provinces of size 2", brute.findCircleNum(new int[][]{
                {1, 0, 0, 1}, {0, 1, 1, 0}, {0, 1, 1, 0}, {1, 0, 0, 1}
        }), 2);
        check("[暴力] single city", brute.findCircleNum(new int[][]{{1}}), 1);
        check("[暴力] all connected 4", brute.findCircleNum(new int[][]{
                {1, 1, 1, 1}, {1, 1, 1, 1}, {1, 1, 1, 1}, {1, 1, 1, 1}
        }), 1);
        check("[暴力] three cities all connected", brute.findCircleNum(new int[][]{
                {1, 1, 1}, {1, 1, 1}, {1, 1, 1}
        }), 1);

        System.out.println(failed == 0 ? "ALL PASS (" + passed + " cases)" : "FAILED " + failed + ", passed " + passed);
    }

    // 暴力解法：对每个未访问城市用 BFS 遍历整个连通块，统计连通分量个数。
    // 时间 O(n²) / 空间 O(n)。
    static class BruteForce {
        public int findCircleNum(int[][] isConnected) {
            int n = isConnected.length;
            if (n == 0) {
                return 0;
            }
            boolean[] visited = new boolean[n];
            int[] queue = new int[n];
            int provinces = 0;
            for (int i = 0; i < n; i++) {
                if (visited[i]) {
                    continue;
                }
                provinces++;
                visited[i] = true;
                int head = 0, tail = 0;
                queue[tail++] = i;
                while (head < tail) {
                    int cur = queue[head++];
                    for (int next = 0; next < n; next++) {
                        if (isConnected[cur][next] == 1 && !visited[next]) {
                            visited[next] = true;
                            queue[tail++] = next;
                        }
                    }
                }
            }
            return provinces;
        }
    }

    private static void check(String name, int actual, int expected) {
        boolean ok = actual == expected;
        if (ok) passed++; else failed++;
        System.out.println((ok ? "PASS" : "FAIL") + " " + name + " actual=" + actual + " expected=" + expected);
    }
}
