package m16_trie_design;

import java.util.*;

public class Template_Design {

    // O(1) 插入/删除/随机：ArrayList + HashMap，删除时 swap-remove
    static class RandomizedSet {
        private final List<Integer> list = new ArrayList<>();
        private final Map<Integer, Integer> index = new HashMap<>();
        private final Random random = new Random();

        public boolean insert(int val) {
            if (index.containsKey(val)) return false;
            index.put(val, list.size());
            list.add(val);
            return true;
        }

        public boolean remove(int val) {
            if (!index.containsKey(val)) return false;
            int i = index.get(val);
            int last = list.get(list.size() - 1);
            list.set(i, last);
            index.put(last, i);
            list.remove(list.size() - 1);
            index.remove(val);
            return true;
        }

        public int getRandom() {
            return list.get(random.nextInt(list.size()));
        }
    }

    // LRU：HashMap + 双向链表；访问/写入都移到头部，超容量删尾部
    static class LRUCache {
        private static class Node {
            int key, value;
            Node prev, next;
            Node(int key, int value) { this.key = key; this.value = value; }
        }

        private final int capacity;
        private final Map<Integer, Node> map = new HashMap<>();
        private final Node head = new Node(-1, -1); // 哨兵：head.next 是最近使用
        private final Node tail = new Node(-1, -1); // 哨兵：tail.prev 是最久未用

        public LRUCache(int capacity) {
            this.capacity = capacity;
            head.next = tail;
            tail.prev = head;
        }

        public int get(int key) {
            Node node = map.get(key);
            if (node == null) return -1;
            moveToHead(node);
            return node.value;
        }

        public void put(int key, int value) {
            Node node = map.get(key);
            if (node != null) {
                node.value = value;
                moveToHead(node);
                return;
            }
            if (map.size() == capacity) {
                Node lru = tail.prev;
                remove(lru);
                map.remove(lru.key);
            }
            Node newNode = new Node(key, value);
            map.put(key, newNode);
            addFirst(newNode);
        }

        private void moveToHead(Node node) {
            remove(node);
            addFirst(node);
        }

        private void remove(Node node) {
            node.prev.next = node.next;
            node.next.prev = node.prev;
        }

        private void addFirst(Node node) {
            node.next = head.next;
            node.prev = head;
            head.next.prev = node;
            head.next = node;
        }
    }
}
