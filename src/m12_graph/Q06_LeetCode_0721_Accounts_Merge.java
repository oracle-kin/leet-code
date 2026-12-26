/*
 * ============================================================
 * [必做] 0721. Accounts Merge
 * 难度：Medium
 * 链接：https://leetcode.com/problems/accounts-merge/
 * 模块：12 图论
 * 题型标签：并查集 · 数据合并
 * ============================================================
 *
 * 做题前先写 3 行（写在下面，不要只放在脑子里）：
 * 1) 暴力：两两账户比较是否有共同邮箱并连边，再 DFS 求连通分量合并邮箱 → O(A²·E)
 * 2) 优化：并查集按账户合并：邮箱→首次出现的账户下标；遍历账户内邮箱，重复出现的与当前账户 union
 * 3) 复杂度：时间 O(E·α(A) + E log E)（E 为邮箱总数，A 为账户数） / 空间 O(E + A)
 *
 * 不变量：相同邮箱必然在同一集合；同一账户内所有邮箱 union 到同一根；同名但无共同邮箱不合并。
 * 坑：每组首元素是账户名，其余邮箱必须按字典序排序；组间顺序任意（测试会归一化比较）。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m12_graph;

import java.util.*;

public class Q06_LeetCode_0721_Accounts_Merge {

    private static int passed = 0;
    private static int failed = 0;

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public List<List<String>> accountsMerge(List<List<String>> accounts) {
            int n = accounts.size();
            int[] parent = new int[n];
            int[] rank = new int[n];
            for (int i = 0; i < n; i++) {
                parent[i] = i;
            }

            // 每个邮箱第一次出现的账户下标
            Map<String, Integer> emailOwner = new HashMap<>();
            for (int i = 0; i < n; i++) {
                List<String> account = accounts.get(i);
                for (int j = 1; j < account.size(); j++) {
                    String email = account.get(j);
                    Integer prev = emailOwner.putIfAbsent(email, i);
                    if (prev != null) {
                        // 同一个邮箱出现在多个账户：合并这两个账户
                        union(parent, rank, i, prev);
                    }
                }
            }

            // 按并查集根节点收集该账户集合中的所有邮箱
            Map<Integer, Set<String>> groups = new HashMap<>();
            for (int i = 0; i < n; i++) {
                int root = find(parent, i);
                groups.computeIfAbsent(root, k -> new HashSet<>())
                        .addAll(accounts.get(i).subList(1, accounts.get(i).size()));
            }

            List<List<String>> res = new ArrayList<>();
            for (Map.Entry<Integer, Set<String>> entry : groups.entrySet()) {
                List<String> emails = new ArrayList<>(entry.getValue());
                Collections.sort(emails);
                List<String> group = new ArrayList<>(emails.size() + 1);
                group.add(accounts.get(entry.getKey()).get(0));
                group.addAll(emails);
                res.add(group);
            }
            // 让输出稳定（LeetCode 不要求组间顺序）
            res.sort((a, b) -> compareGroup(a, b));
            return res;
        }

        private int compareGroup(List<String> a, List<String> b) {
            int len = Math.min(a.size(), b.size());
            for (int i = 0; i < len; i++) {
                int c = a.get(i).compareTo(b.get(i));
                if (c != 0) {
                    return c;
                }
            }
            return Integer.compare(a.size(), b.size());
        }

        private int find(int[] parent, int x) {
            if (parent[x] != x) {
                parent[x] = find(parent, parent[x]);
            }
            return parent[x];
        }

        private void union(int[] parent, int[] rank, int a, int b) {
            int ra = find(parent, a), rb = find(parent, b);
            if (ra == rb) {
                return;
            }
            if (rank[ra] < rank[rb]) {
                int t = ra;
                ra = rb;
                rb = t;
            }
            parent[rb] = ra;
            if (rank[ra] == rank[rb]) {
                rank[ra]++;
            }
        }
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        check("example1", s.accountsMerge(List.of(
                List.of("John", "johnsmith@mail.com", "john_newyork@mail.com"),
                List.of("John", "johnsmith@mail.com", "john00@mail.com"),
                List.of("Mary", "mary@mail.com"),
                List.of("John", "johnnybravo@mail.com")
        )), List.of(
                List.of("John", "johnsmith@mail.com", "john_newyork@mail.com", "john00@mail.com"),
                List.of("John", "johnnybravo@mail.com"),
                List.of("Mary", "mary@mail.com")
        ));

        check("example2 five separate accounts", s.accountsMerge(List.of(
                List.of("Gabe", "Gabe0@m.co", "Gabe3@m.co", "Gabe1@m.co"),
                List.of("Kevin", "Kevin3@m.co", "Kevin5@m.co", "Kevin8@m.co"),
                List.of("Ethan", "Ethan5@m.co", "Ethan4@m.co", "Ethan0@m.co"),
                List.of("Hanzo", "Hanzo3@m.co", "Hanzo1@m.co", "Hanzo2@m.co"),
                List.of("Fern", "Fern5@m.co", "Fern1@m.co", "Fern0@m.co")
        )), List.of(
                List.of("Gabe", "Gabe0@m.co", "Gabe3@m.co", "Gabe1@m.co"),
                List.of("Kevin", "Kevin3@m.co", "Kevin5@m.co", "Kevin8@m.co"),
                List.of("Ethan", "Ethan5@m.co", "Ethan4@m.co", "Ethan0@m.co"),
                List.of("Hanzo", "Hanzo3@m.co", "Hanzo1@m.co", "Hanzo2@m.co"),
                List.of("Fern", "Fern5@m.co", "Fern1@m.co", "Fern0@m.co")
        ));

        check("same name no shared email stays separate", s.accountsMerge(List.of(
                List.of("John", "a@m.co"),
                List.of("John", "b@m.co")
        )), List.of(
                List.of("John", "a@m.co"),
                List.of("John", "b@m.co")
        ));

        check("chain merge", s.accountsMerge(List.of(
                List.of("A", "e1@m", "e2@m"),
                List.of("A", "e2@m", "e3@m"),
                List.of("A", "e3@m", "e4@m")
        )), List.of(
                List.of("A", "e1@m", "e2@m", "e3@m", "e4@m")
        ));

        check("non-adjacent shared email", s.accountsMerge(List.of(
                List.of("A", "x@m", "y@m"),
                List.of("A", "z@m", "x@m")
        )), List.of(
                List.of("A", "x@m", "y@m", "z@m")
        ));

        check("duplicate single-email account", s.accountsMerge(List.of(
                List.of("A", "x@m"),
                List.of("A", "x@m")
        )), List.of(
                List.of("A", "x@m")
        ));

        check("single account unsorted emails", s.accountsMerge(List.of(
                List.of("Mary", "c@m", "a@m", "b@m")
        )), List.of(
                List.of("Mary", "a@m", "b@m", "c@m")
        ));

        // 暴力解法：同一批用例再跑一遍
        BruteForce brute = new BruteForce();
        check("[暴力] example1", brute.accountsMerge(List.of(
                List.of("John", "johnsmith@mail.com", "john_newyork@mail.com"),
                List.of("John", "johnsmith@mail.com", "john00@mail.com"),
                List.of("Mary", "mary@mail.com"),
                List.of("John", "johnnybravo@mail.com")
        )), List.of(
                List.of("John", "johnsmith@mail.com", "john_newyork@mail.com", "john00@mail.com"),
                List.of("John", "johnnybravo@mail.com"),
                List.of("Mary", "mary@mail.com")
        ));

        check("[暴力] example2 five separate accounts", brute.accountsMerge(List.of(
                List.of("Gabe", "Gabe0@m.co", "Gabe3@m.co", "Gabe1@m.co"),
                List.of("Kevin", "Kevin3@m.co", "Kevin5@m.co", "Kevin8@m.co"),
                List.of("Ethan", "Ethan5@m.co", "Ethan4@m.co", "Ethan0@m.co"),
                List.of("Hanzo", "Hanzo3@m.co", "Hanzo1@m.co", "Hanzo2@m.co"),
                List.of("Fern", "Fern5@m.co", "Fern1@m.co", "Fern0@m.co")
        )), List.of(
                List.of("Gabe", "Gabe0@m.co", "Gabe3@m.co", "Gabe1@m.co"),
                List.of("Kevin", "Kevin3@m.co", "Kevin5@m.co", "Kevin8@m.co"),
                List.of("Ethan", "Ethan5@m.co", "Ethan4@m.co", "Ethan0@m.co"),
                List.of("Hanzo", "Hanzo3@m.co", "Hanzo1@m.co", "Hanzo2@m.co"),
                List.of("Fern", "Fern5@m.co", "Fern1@m.co", "Fern0@m.co")
        ));

        check("[暴力] same name no shared email stays separate", brute.accountsMerge(List.of(
                List.of("John", "a@m.co"),
                List.of("John", "b@m.co")
        )), List.of(
                List.of("John", "a@m.co"),
                List.of("John", "b@m.co")
        ));

        check("[暴力] chain merge", brute.accountsMerge(List.of(
                List.of("A", "e1@m", "e2@m"),
                List.of("A", "e2@m", "e3@m"),
                List.of("A", "e3@m", "e4@m")
        )), List.of(
                List.of("A", "e1@m", "e2@m", "e3@m", "e4@m")
        ));

        check("[暴力] non-adjacent shared email", brute.accountsMerge(List.of(
                List.of("A", "x@m", "y@m"),
                List.of("A", "z@m", "x@m")
        )), List.of(
                List.of("A", "x@m", "y@m", "z@m")
        ));

        check("[暴力] duplicate single-email account", brute.accountsMerge(List.of(
                List.of("A", "x@m"),
                List.of("A", "x@m")
        )), List.of(
                List.of("A", "x@m")
        ));

        check("[暴力] single account unsorted emails", brute.accountsMerge(List.of(
                List.of("Mary", "c@m", "a@m", "b@m")
        )), List.of(
                List.of("Mary", "a@m", "b@m", "c@m")
        ));

        System.out.println(failed == 0 ? "ALL PASS (" + passed + " cases)" : "FAILED " + failed + ", passed " + passed);
    }

    // 暴力解法：两两账户比较是否有共同邮箱并连边，再对连通分量收集、排序所有邮箱。
    // 时间 O(A²·E) / 空间 O(A + E)。
    static class BruteForce {
        public List<List<String>> accountsMerge(List<List<String>> accounts) {
            int n = accounts.size();
            List<List<Integer>> adj = new ArrayList<>(n);
            for (int i = 0; i < n; i++) {
                adj.add(new ArrayList<>());
            }
            for (int i = 0; i < n; i++) {
                for (int j = i + 1; j < n; j++) {
                    if (shareEmail(accounts.get(i), accounts.get(j))) {
                        adj.get(i).add(j);
                        adj.get(j).add(i);
                    }
                }
            }

            boolean[] visited = new boolean[n];
            List<List<String>> res = new ArrayList<>();
            ArrayDeque<Integer> queue = new ArrayDeque<>();
            for (int i = 0; i < n; i++) {
                if (visited[i]) {
                    continue;
                }
                Set<String> emails = new HashSet<>();
                visited[i] = true;
                queue.offer(i);
                while (!queue.isEmpty()) {
                    int cur = queue.poll();
                    List<String> account = accounts.get(cur);
                    for (int k = 1; k < account.size(); k++) {
                        emails.add(account.get(k));
                    }
                    for (int next : adj.get(cur)) {
                        if (!visited[next]) {
                            visited[next] = true;
                            queue.offer(next);
                        }
                    }
                }
                List<String> merged = new ArrayList<>(emails);
                Collections.sort(merged);
                List<String> group = new ArrayList<>(merged.size() + 1);
                group.add(accounts.get(i).get(0));
                group.addAll(merged);
                res.add(group);
            }
            return res;
        }

        private boolean shareEmail(List<String> a, List<String> b) {
            for (int i = 1; i < a.size(); i++) {
                for (int j = 1; j < b.size(); j++) {
                    if (a.get(i).equals(b.get(j))) {
                        return true;
                    }
                }
            }
            return false;
        }
    }

    // 归一化：组内邮箱排序、组间排序后再比较
    private static List<List<String>> normalize(List<List<String>> groups) {
        List<List<String>> res = new ArrayList<>();
        for (List<String> g : groups) {
            List<String> emails = new ArrayList<>(g.subList(1, g.size()));
            Collections.sort(emails);
            List<String> ng = new ArrayList<>();
            ng.add(g.get(0));
            ng.addAll(emails);
            res.add(ng);
        }
        res.sort((a, b) -> compareGroup(a, b));
        return res;
    }

    private static int compareGroup(List<String> a, List<String> b) {
        int len = Math.min(a.size(), b.size());
        for (int i = 0; i < len; i++) {
            int c = a.get(i).compareTo(b.get(i));
            if (c != 0) {
                return c;
            }
        }
        return Integer.compare(a.size(), b.size());
    }

    private static void check(String name, List<List<String>> actual, List<List<String>> expected) {
        List<List<String>> a = normalize(actual);
        List<List<String>> e = normalize(expected);
        boolean ok = a.equals(e);
        if (ok) passed++; else failed++;
        System.out.println((ok ? "PASS" : "FAIL") + " " + name + " actual=" + a + " expected=" + e);
    }
}
