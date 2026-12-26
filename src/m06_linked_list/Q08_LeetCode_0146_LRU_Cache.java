/*
 * ============================================================
 * [必做] 0146. LRU Cache
 * 难度：Medium
 * 链接：https://leetcode.com/problems/lru-cache/
 * 模块：06 链表
 * 题型标签：设计 · HashMap + 双向链表
 * ============================================================
 *
 * 做题前先写 3 行（答案已填，建议先自己写再对照）：
 * 1) 暴力：HashMap 存值 + 额外记录访问时间戳，淘汰时线性找最久未用的 key → 淘汰 O(n)
 * 2) 优化：HashMap 存 key → 双向链表节点；链表头部放最近使用、尾部放最久未使用；
 *          get/put 都把节点移到头部，超容量淘汰尾部 → O(1)
 * 3) 复杂度：时间 get/put 均 O(1) / 空间 O(capacity)
 *
 * 不变量：head.next 是最近使用的节点，tail.prev 是最久未使用的节点；哨兵不存数据。
 * 坑：put 已存在的 key 是更新值并移到头部，不能新增节点；先加节点再判断超容量。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m06_linked_list;

import java.util.HashMap;
import java.util.Map;

public class Q08_LeetCode_0146_LRU_Cache {

    // 提交到 LeetCode 时，把 LRUCache 类取出并去掉 static；本地调试保留外层包装。
    static class LRUCache {

        // 双向链表节点：prev 指向更近使用的一侧，next 指向更久使用的一侧
        private static class Node {
            int key;
            int value;
            Node prev;
            Node next;

            Node(int key, int value) {
                this.key = key;
                this.value = value;
            }
        }

        private final int capacity;
        private final Map<Integer, Node> map = new HashMap<>();
        private final Node head = new Node(0, 0); // 哨兵：最近使用端
        private final Node tail = new Node(0, 0); // 哨兵：最久未使用端

        public LRUCache(int capacity) {
            this.capacity = capacity;
            head.next = tail;
            tail.prev = head;
        }

        public int get(int key) {
            Node node = map.get(key);
            if (node == null) {
                return -1;
            }
            // 访问后变为最近使用
            moveToFront(node);
            return node.value;
        }

        public void put(int key, int value) {
            Node node = map.get(key);
            if (node != null) {
                // 已存在：更新值并刷新为最近使用
                node.value = value;
                moveToFront(node);
                return;
            }
            // 不存在：新建节点插到头部
            node = new Node(key, value);
            addToFront(node);
            map.put(key, node);

            // 超出容量：淘汰尾部最久未使用的节点
            if (map.size() > capacity) {
                Node lru = tail.prev;
                remove(lru);
                map.remove(lru.key);
            }
        }

        private void addToFront(Node node) {
            node.prev = head;
            node.next = head.next;
            head.next.prev = node;
            head.next = node;
        }

        private void remove(Node node) {
            node.prev.next = node.next;
            node.next.prev = node.prev;
        }

        private void moveToFront(Node node) {
            remove(node);
            addToFront(node);
        }
    }

    public static void main(String[] args) {
        // 题面示例
        LRUCache cache = new LRUCache(2);
        cache.put(1, 1);
        cache.put(2, 2);
        check("示例 get(1)", cache.get(1), 1);   // 1 变为最近使用
        cache.put(3, 3);                        // 淘汰 2
        check("示例 get(2)", cache.get(2), -1);
        cache.put(4, 4);                        // 淘汰 1
        check("示例 get(1)", cache.get(1), -1);
        check("示例 get(3)", cache.get(3), 3);
        check("示例 get(4)", cache.get(4), 4);

        // 容量为 1：重复 put 同一 key 只更新不淘汰自己
        LRUCache one = new LRUCache(1);
        one.put(1, 10);
        one.put(2, 20);                         // 淘汰 1
        check("容量1 get(1)", one.get(1), -1);
        check("容量1 get(2)", one.get(2), 20);
        one.put(2, 200);                        // 更新 2
        check("容量1 更新 get(2)", one.get(2), 200);

        // 更新已有 key 会刷新最近使用顺序
        LRUCache update = new LRUCache(2);
        update.put(1, 1);
        update.put(2, 2);
        update.put(1, 10);                      // 1 最近，2 最久
        update.put(3, 3);                       // 淘汰 2
        check("更新后 get(2)", update.get(2), -1);
        check("更新后 get(1)", update.get(1), 10);
        check("更新后 get(3)", update.get(3), 3);

        // get 命中会刷新最近使用顺序
        LRUCache refresh = new LRUCache(2);
        refresh.put(1, 1);
        refresh.put(2, 2);
        check("刷新前 get(1)", refresh.get(1), 1); // 2 变为最久
        refresh.put(3, 3);                         // 淘汰 2
        check("刷新后 get(2)", refresh.get(2), -1);
        check("刷新后 get(1)", refresh.get(1), 1);
        check("刷新后 get(3)", refresh.get(3), 3);

        // 负值与 0
        LRUCache neg = new LRUCache(2);
        neg.put(-1, -100);
        neg.put(0, 0);
        check("负值 get(-1)", neg.get(-1), -100);
        check("零值 get(0)", neg.get(0), 0);
        check("不存在 get(999)", neg.get(999), -1);

        // 容量 3 全满后淘汰最久
        LRUCache three = new LRUCache(3);
        three.put(1, 1);
        three.put(2, 2);
        three.put(3, 3);
        three.put(4, 4);                        // 淘汰 1
        check("容量3 get(1)", three.get(1), -1);
        check("容量3 get(2)", three.get(2), 2);
        check("容量3 get(3)", three.get(3), 3);
        check("容量3 get(4)", three.get(4), 4);

        // 暴力解法：在同一批操作序列上用全新 BruteForce 实例重放
        BruteForce brute = new BruteForce(2);
        brute.put(1, 1);
        brute.put(2, 2);
        check("[暴力] 示例 get(1)", brute.get(1), 1);
        brute.put(3, 3);
        check("[暴力] 示例 get(2)", brute.get(2), -1);
        brute.put(4, 4);
        check("[暴力] 示例 get(1)", brute.get(1), -1);
        check("[暴力] 示例 get(3)", brute.get(3), 3);
        check("[暴力] 示例 get(4)", brute.get(4), 4);

        BruteForce bOne = new BruteForce(1);
        bOne.put(1, 10);
        bOne.put(2, 20);
        check("[暴力] 容量1 get(1)", bOne.get(1), -1);
        check("[暴力] 容量1 get(2)", bOne.get(2), 20);
        bOne.put(2, 200);
        check("[暴力] 容量1 更新 get(2)", bOne.get(2), 200);

        BruteForce bUpdate = new BruteForce(2);
        bUpdate.put(1, 1);
        bUpdate.put(2, 2);
        bUpdate.put(1, 10);
        bUpdate.put(3, 3);
        check("[暴力] 更新后 get(2)", bUpdate.get(2), -1);
        check("[暴力] 更新后 get(1)", bUpdate.get(1), 10);
        check("[暴力] 更新后 get(3)", bUpdate.get(3), 3);

        BruteForce bRefresh = new BruteForce(2);
        bRefresh.put(1, 1);
        bRefresh.put(2, 2);
        check("[暴力] 刷新前 get(1)", bRefresh.get(1), 1);
        bRefresh.put(3, 3);
        check("[暴力] 刷新后 get(2)", bRefresh.get(2), -1);
        check("[暴力] 刷新后 get(1)", bRefresh.get(1), 1);
        check("[暴力] 刷新后 get(3)", bRefresh.get(3), 3);

        BruteForce bNeg = new BruteForce(2);
        bNeg.put(-1, -100);
        bNeg.put(0, 0);
        check("[暴力] 负值 get(-1)", bNeg.get(-1), -100);
        check("[暴力] 零值 get(0)", bNeg.get(0), 0);
        check("[暴力] 不存在 get(999)", bNeg.get(999), -1);

        BruteForce bThree = new BruteForce(3);
        bThree.put(1, 1);
        bThree.put(2, 2);
        bThree.put(3, 3);
        bThree.put(4, 4);
        check("[暴力] 容量3 get(1)", bThree.get(1), -1);
        check("[暴力] 容量3 get(2)", bThree.get(2), 2);
        check("[暴力] 容量3 get(3)", bThree.get(3), 3);
        check("[暴力] 容量3 get(4)", bThree.get(4), 4);

        summary();
    }

    // 暴力解法：HashMap 存值 + 额外记录访问时间戳，淘汰时线性找最久未用的 key。
    // 时间 get O(1) / put 淘汰 O(n)，空间 O(capacity)。
    static class BruteForce {
        private final int capacity;
        private final Map<Integer, Integer> values = new HashMap<>();
        private final Map<Integer, Long> lastUsed = new HashMap<>();
        private long clock = 0;

        public BruteForce(int capacity) {
            this.capacity = capacity;
        }

        public int get(int key) {
            if (!values.containsKey(key)) {
                return -1;
            }
            lastUsed.put(key, ++clock);
            return values.get(key);
        }

        public void put(int key, int value) {
            values.put(key, value);
            lastUsed.put(key, ++clock);
            if (values.size() > capacity) {
                int lruKey = 0;
                long earliest = Long.MAX_VALUE;
                for (Map.Entry<Integer, Long> e : lastUsed.entrySet()) {
                    if (e.getValue() < earliest) {
                        earliest = e.getValue();
                        lruKey = e.getKey();
                    }
                }
                values.remove(lruKey);
                lastUsed.remove(lruKey);
            }
        }
    }

    private static int passed = 0, failed = 0;

    private static void check(String label, int actual, int expected) {
        boolean ok = actual == expected;
        if (ok) passed++; else failed++;
        System.out.println((ok ? "PASS" : "FAIL") + " | " + label + " | actual=" + actual + " expected=" + expected);
    }

    private static void summary() {
        System.out.println(failed == 0 ? "ALL PASS (" + passed + " cases)" : "FAILURES: " + failed + ", passed: " + passed);
    }
}
