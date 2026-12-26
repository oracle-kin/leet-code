/*
 * ============================================================
 * [必做] 0079. Word Search
 * 难度：Medium
 * 链接：https://leetcode.com/problems/word-search/
 * 模块：11 回溯
 * 题型标签：网格 · 单词搜索
 * ============================================================
 *
 * 做题前先写 3 行（写在下面，不要只放在脑子里）：
 * 1) 暴力：从每个格子出发 DFS 匹配单词，访问中的格子不能重复走；用 visited 标记后回溯
 * 2) 优化：原地把当前匹配字符改为 '#' 表示已用，四方向搜索完再恢复原字符；找到即短路
 * 3) 复杂度：时间 O(m·n·4^L)（L = word 长度，每个起点最多四向展开） / 空间 O(L) 递归栈
 *
 * 不变量：dfs(r,c,i) 入口处 board[r][c] == word.charAt(i)；返回前恢复 board[r][c]。
 * 坑：必须恢复现场（只临时修改棋盘）；index 到末尾直接返回 true，无需再标记。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m11_backtracking;

import java.util.Arrays;

public class Q08_LeetCode_0079_Word_Search {

    private static int passed = 0;
    private static int failed = 0;

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public boolean exist(char[][] board, String word) {
            if (word == null || word.isEmpty()) {
                return true;
            }
            if (board == null || board.length == 0 || board[0].length == 0) {
                return false;
            }
            for (int r = 0; r < board.length; r++) {
                for (int c = 0; c < board[0].length; c++) {
                    if (dfs(board, word, r, c, 0)) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean dfs(char[][] board, String word, int r, int c, int index) {
            if (r < 0 || r >= board.length || c < 0 || c >= board[0].length
                    || board[r][c] != word.charAt(index)) {
                return false;
            }
            if (index == word.length() - 1) {
                return true;
            }
            char saved = board[r][c];
            board[r][c] = '#'; // 防止同一路径重复使用该格子
            boolean found = dfs(board, word, r + 1, c, index + 1)
                    || dfs(board, word, r - 1, c, index + 1)
                    || dfs(board, word, r, c + 1, index + 1)
                    || dfs(board, word, r, c - 1, index + 1);
            board[r][c] = saved; // 回溯恢复，允许其他路径使用
            return found;
        }
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        char[][] example = {
                {'A', 'B', 'C', 'E'},
                {'S', 'F', 'C', 'S'},
                {'A', 'D', 'E', 'E'}
        };
        check("example ABCCED", example, "ABCCED", true);
        check("example SEE", example, "SEE", true);
        check("example ABCB", example, "ABCB", false);
        check("single cell A", new char[][]{{'A'}}, "A", true);
        check("single cell B not A", new char[][]{{'A'}}, "B", false);
        check("single cell word too long", new char[][]{{'A'}}, "AA", false);
        check("2x2 cdba", new char[][]{{'a', 'b'}, {'c', 'd'}}, "cdba", true);
        check("2x2 abcd(no diagonal)", new char[][]{{'a', 'b'}, {'c', 'd'}}, "abcd", false);
        check("2x2 acdb", new char[][]{{'a', 'b'}, {'c', 'd'}}, "acdb", true);
        check("cannot reuse cell aa", new char[][]{{'a', 'a'}}, "aa", true);
        check("cannot reuse cell aaa", new char[][]{{'a', 'a'}}, "aaa", false);
        check("empty word", new char[][]{{'a'}}, "", true);
        check("empty board", new char[][]{}, "a", false);

        // 暴力解法：同一批用例再跑一遍
        BruteForce brute = new BruteForce();
        check(brute, "example ABCCED", boardOf("ABCE", "SFCS", "ADEE"), "ABCCED", true);
        check(brute, "example SEE", boardOf("ABCE", "SFCS", "ADEE"), "SEE", true);
        check(brute, "example ABCB", boardOf("ABCE", "SFCS", "ADEE"), "ABCB", false);
        check(brute, "single cell A", boardOf("A"), "A", true);
        check(brute, "single cell B not A", boardOf("A"), "B", false);
        check(brute, "single cell word too long", boardOf("A"), "AA", false);
        check(brute, "2x2 cdba", boardOf("ab", "cd"), "cdba", true);
        check(brute, "2x2 abcd(no diagonal)", boardOf("ab", "cd"), "abcd", false);
        check(brute, "2x2 acdb", boardOf("ab", "cd"), "acdb", true);
        check(brute, "cannot reuse cell aa", boardOf("aa"), "aa", true);
        check(brute, "cannot reuse cell aaa", boardOf("aa"), "aaa", false);
        check(brute, "empty word", boardOf("a"), "", true);
        check(brute, "empty board", new char[][]{}, "a", false);

        System.out.println(failed == 0 ? "ALL PASS (" + passed + " cases)" : "FAILED " + failed + ", passed " + passed);
    }

    private static char[][] boardOf(String... rows) {
        char[][] board = new char[rows.length][];
        for (int i = 0; i < rows.length; i++) {
            board[i] = rows[i].toCharArray();
        }
        return board;
    }

    private static void check(String name, char[][] board, String word, boolean expected) {
        char[][] before = copy(board);
        boolean actual = new Solution().exist(board, word);
        boolean restored = Arrays.deepEquals(before, board);
        boolean ok = actual == expected && restored;
        if (ok) passed++; else failed++;
        System.out.println((ok ? "PASS" : "FAIL") + " " + name + " word=\"" + word
                + "\" actual=" + actual + " expected=" + expected + " boardRestored=" + restored);
    }

    private static char[][] copy(char[][] board) {
        char[][] res = new char[board.length][];
        for (int i = 0; i < board.length; i++) {
            res[i] = board[i].clone();
        }
        return res;
    }

    private static void check(BruteForce brute, String name, char[][] board, String word, boolean expected) {
        char[][] before = copy(board);
        boolean actual = brute.exist(board, word);
        boolean restored = Arrays.deepEquals(before, board);
        boolean ok = actual == expected && restored;
        if (ok) passed++;
        else failed++;
        System.out.println((ok ? "PASS" : "FAIL") + " [暴力] " + name + " word=\"" + word
                + "\" actual=" + actual + " expected=" + expected + " boardRestored=" + restored);
    }

    // 暴力解法：从每个格子出发，用 visited 标记已用格子做 DFS 匹配；时间 O(m·n·4^L) / 空间 O(m·n)
    static class BruteForce {
        private static final int[][] DIRS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

        public boolean exist(char[][] board, String word) {
            if (word == null || word.isEmpty()) {
                return true;
            }
            if (board == null || board.length == 0 || board[0].length == 0) {
                return false;
            }
            int rows = board.length, cols = board[0].length;
            boolean[][] visited = new boolean[rows][cols];
            for (int r = 0; r < rows; r++) {
                for (int c = 0; c < cols; c++) {
                    if (dfs(board, word, r, c, 0, visited)) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean dfs(char[][] board, String word, int r, int c, int index, boolean[][] visited) {
            if (r < 0 || r >= board.length || c < 0 || c >= board[0].length
                    || visited[r][c] || board[r][c] != word.charAt(index)) {
                return false;
            }
            if (index == word.length() - 1) {
                return true;
            }
            visited[r][c] = true;
            for (int[] d : DIRS) {
                if (dfs(board, word, r + d[0], c + d[1], index + 1, visited)) {
                    visited[r][c] = false;
                    return true;
                }
            }
            visited[r][c] = false;
            return false;
        }
    }
}
