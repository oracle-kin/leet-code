/*
 * ============================================================
 * [必做] 0133. Clone Graph
 * 难度：Medium
 * 链接：https://leetcode.com/problems/clone-graph/
 * 模块：12 图论
 * 题型标签：图 DFS · 克隆
 * ============================================================
 *
 * 做题前先写 3 行（写在下面，不要只放在脑子里）：
 * 1) 暴力：先按节点值创建所有新节点，再遍历原图逐条复制邻接边；环要特殊处理 → O(V+E)
 * 2) 优化：HashMap 记录「原节点 → 克隆节点」；DFS 时先把新节点写入 map 再递归邻居，遇环直接复用
 * 3) 复杂度：时间 O(V+E) / 空间 O(V)（HashMap 与递归栈）
 *
 * 不变量：map 中每个原节点对应唯一克隆节点；进入递归前先登记自身，避免环导致无限递归。
 * 坑：node == null 返回 null；不能直接复用原 Node 引用；邻接表顺序不影响图的等价性。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m12_graph;

import java.util.*;

public class Q02_LeetCode_0133_Clone_Graph {

    private static int passed = 0;
    private static int failed = 0;

    static class Node {
        public int val;
        public List<Node> neighbors;
        public Node() {
            val = 0;
            neighbors = new ArrayList<>();
        }
        public Node(int _val) {
            val = _val;
            neighbors = new ArrayList<>();
        }
        public Node(int _val, List<Node> _neighbors) {
            val = _val;
            neighbors = _neighbors;
        }
    }

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public Node cloneGraph(Node node) {
            if (node == null) {
                return null;
            }
            return clone(node, new HashMap<>());
        }

        private Node clone(Node node, Map<Node, Node> oldToNew) {
            Node cached = oldToNew.get(node);
            if (cached != null) {
                return cached;
            }
            Node copy = new Node(node.val);
            // 先登记再递归邻居，遇到环时能直接拿到已创建的克隆节点
            oldToNew.put(node, copy);
            for (Node neighbor : node.neighbors) {
                copy.neighbors.add(clone(neighbor, oldToNew));
            }
            return copy;
        }
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        check("null node", null, s.cloneGraph(null));
        checkGraph("single node", new int[][]{{}});
        checkGraph("two-node edge", new int[][]{{2}, {1}});
        checkGraph("example 4-node cycle", new int[][]{{2, 4}, {1, 3}, {2, 4}, {1, 3}});
        checkGraph("path 3 nodes", new int[][]{{2}, {1, 3}, {2}});

        // 暴力解法：同一批用例再跑一遍（每次构造全新输入图，验证深拷贝）
        check("[暴力] null node", null, new BruteForce().cloneGraph(null));
        checkGraphBrute("[暴力] single node", new int[][]{{}});
        checkGraphBrute("[暴力] two-node edge", new int[][]{{2}, {1}});
        checkGraphBrute("[暴力] example 4-node cycle", new int[][]{{2, 4}, {1, 3}, {2, 4}, {1, 3}});
        checkGraphBrute("[暴力] path 3 nodes", new int[][]{{2}, {1, 3}, {2}});

        System.out.println(failed == 0 ? "ALL PASS (" + passed + " cases)" : "FAILED " + failed + ", passed " + passed);
    }

    private static void checkGraphBrute(String name, int[][] adj) {
        Node original = buildGraph(adj);
        Node cloned = new BruteForce().cloneGraph(original);
        check(name, original, cloned);
    }

    private static void checkGraph(String name, int[][] adj) {
        Node original = buildGraph(adj);
        Node cloned = new Solution().cloneGraph(original);
        check(name, original, cloned);
    }

    // 暴力解法：先按节点值创建所有新节点，再遍历原图逐条复制邻接边；用 map 处理环。
    // 时间 O(V+E) / 空间 O(V)。
    static class BruteForce {
        public Node cloneGraph(Node node) {
            if (node == null) {
                return null;
            }
            Map<Node, Node> oldToNew = new IdentityHashMap<>();
            List<Node> originalNodes = new ArrayList<>();
            ArrayDeque<Node> queue = new ArrayDeque<>();

            oldToNew.put(node, new Node(node.val));
            queue.offer(node);
            while (!queue.isEmpty()) {
                Node cur = queue.poll();
                originalNodes.add(cur);
                for (Node nb : cur.neighbors) {
                    if (!oldToNew.containsKey(nb)) {
                        oldToNew.put(nb, new Node(nb.val));
                        queue.offer(nb);
                    }
                }
            }

            // 所有新节点已创建，再逐条复制邻接边（环直接指向已创建的新节点）
            for (Node cur : originalNodes) {
                Node copy = oldToNew.get(cur);
                for (Node nb : cur.neighbors) {
                    copy.neighbors.add(oldToNew.get(nb));
                }
            }
            return oldToNew.get(node);
        }
    }

    private static Node buildGraph(int[][] adj) {
        if (adj.length == 0) {
            return null;
        }
        Node[] nodes = new Node[adj.length + 1];
        for (int i = 1; i <= adj.length; i++) {
            nodes[i] = new Node(i);
        }
        for (int i = 1; i <= adj.length; i++) {
            for (int nb : adj[i - 1]) {
                nodes[i].neighbors.add(nodes[nb]);
            }
        }
        return nodes[1];
    }

    // 校验：节点值集合一致、每个克隆节点是独立新对象、邻接结构相同（忽略顺序）
    private static void check(String name, Node original, Node cloned) {
        boolean ok = verify(original, cloned);
        if (ok) passed++; else failed++;
        System.out.println((ok ? "PASS" : "FAIL") + " " + name);
    }

    private static boolean verify(Node original, Node cloned) {
        if (original == null) {
            return cloned == null;
        }
        if (cloned == null) {
            return false;
        }
        Map<Integer, Node> origMap = collect(original);
        Map<Integer, Node> cloneMap = collect(cloned);
        if (origMap == null || cloneMap == null || !origMap.keySet().equals(cloneMap.keySet())) {
            return false;
        }
        Set<Node> origIdentities = Collections.newSetFromMap(new IdentityHashMap<>());
        origIdentities.addAll(origMap.values());
        Set<Node> cloneIdentities = Collections.newSetFromMap(new IdentityHashMap<>());
        for (Node c : cloneMap.values()) {
            // 克隆节点必须彼此不同，且不能是原图节点的引用
            if (!cloneIdentities.add(c) || origIdentities.contains(c)) {
                return false;
            }
        }
        for (Map.Entry<Integer, Node> entry : origMap.entrySet()) {
            Node o = entry.getValue();
            Node c = cloneMap.get(entry.getKey());
            if (c == null || o == c || o.val != c.val) {
                return false;
            }
            if (o.neighbors.size() != c.neighbors.size()) {
                return false;
            }
            int[] origNbs = new int[o.neighbors.size()];
            int[] cloneNbs = new int[c.neighbors.size()];
            for (int i = 0; i < origNbs.length; i++) {
                Node nb = o.neighbors.get(i);
                if (nb == null || !origIdentities.contains(nb)) {
                    return false;
                }
                origNbs[i] = nb.val;
            }
            for (int i = 0; i < cloneNbs.length; i++) {
                Node nb = c.neighbors.get(i);
                // 克隆节点的邻居也必须是克隆节点
                if (nb == null || !cloneIdentities.contains(nb)) {
                    return false;
                }
                cloneNbs[i] = nb.val;
            }
            Arrays.sort(origNbs);
            Arrays.sort(cloneNbs);
            if (!Arrays.equals(origNbs, cloneNbs)) {
                return false;
            }
        }
        return true;
    }

    private static Map<Integer, Node> collect(Node root) {
        Map<Integer, Node> byVal = new LinkedHashMap<>();
        Set<Node> visited = Collections.newSetFromMap(new IdentityHashMap<>());
        ArrayDeque<Node> queue = new ArrayDeque<>();
        queue.offer(root);
        visited.add(root);
        while (!queue.isEmpty()) {
            Node cur = queue.poll();
            if (byVal.containsKey(cur.val)) {
                return null; // 重复节点值，非合法简单图
            }
            byVal.put(cur.val, cur);
            for (Node nb : cur.neighbors) {
                if (nb != null && visited.add(nb)) {
                    queue.offer(nb);
                }
            }
        }
        return byVal;
    }
}
