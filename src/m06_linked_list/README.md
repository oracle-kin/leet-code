# 06 · 链表

> 阶段：筑基期 ｜ 旧周次（仅对照）：W6-W7 ｜ 必做 8 道 / 选做 2 道

## 这个模块在练什么

链表题 80% 靠三件事：dummy head、画图、三指针。先把反转、合并、快慢、删除第 N 练成肌肉记忆，再上重排和 LRU。

## 识别信号

头节点可能变、找中点/环、倒数第 N、O(1) 删除、缓存。

## 必会模板

dummy + prev/cur/next；快慢指针；找中点 + 反转 + 合并；HashMap + 双向链表。

## 常见坑

断链顺序；空指针；最后一段不足 K；LRU 的 moveToHead 顺序。

## 术语

> 本模块常用术语；跨模块缩写速查见根目录 `术语表.md`。

| 中文 | 英文（缩写） | 解释 |
|---|---|---|
| 链表 | Linked List | 节点通过指针相连；插入/删除 O(1)，随机访问 O(n)。 |
| 双向链表 | Doubly Linked List | 每个节点有 `prev` 和 `next`，已知节点 O(1) 删除；LRU 核心。 |
| 哨兵节点 | Sentinel Node / Dummy Head | 在头节点前加假节点，统一「头节点可能变化」的边界。 |
| 三指针 | Three Pointers（`prev`/`cur`/`next`） | 反转链表时保存前驱、当前、后继，防止断链。 |
| 断链 / 重连 | Pointer Rewiring / Relinking | 修改 `next` 指向；必须先保存后继再改。 |
| 环检测 | Cycle Detection | 快慢指针相遇即有环；141。 |
| Floyd 判圈算法 | Floyd's Cycle-Finding Algorithm（Tortoise and Hare） | 相遇后一个指针回头同速走，再相遇点即入环点；142。 |
| 入环点 | Cycle Entry / Start of Cycle | 链表开始进入环的节点。 |
| 归并排序 | Merge Sort | 分治排序；链表归并排序 O(n log n)；148。 |
| LRU | Least Recently Used | 最近最少使用淘汰；哈希表 + 双向链表，O(1)；146。 |
| LFU | Least Frequently Used | 最不经常使用淘汰；460。 |

## 题目清单

| 状态 | 题号 | 题目 | 难度 | 题型标签 | 要求 |
|---|---|---|---|---|---|
| ☐ | 206 | [Reverse Linked List](https://leetcode.com/problems/reverse-linked-list/) | Easy | 反转 · 三指针 | 必做 |
| ☐ | 21 | [Merge Two Sorted Lists](https://leetcode.com/problems/merge-two-sorted-lists/) | Easy | 合并 · dummy | 必做 |
| ☐ | 141 | [Linked List Cycle](https://leetcode.com/problems/linked-list-cycle/) | Easy | 快慢指针 · 环 | 必做 |
| ☐ | 142 | [Linked List Cycle II](https://leetcode.com/problems/linked-list-cycle-ii/) | Medium | 快慢指针 · 入环点 | 必做 |
| ☐ | 19 | [Remove Nth Node From End of List](https://leetcode.com/problems/remove-nth-node-from-end-of-list/) | Medium | dummy · 快慢 · 倒数第 N | 必做 |
| ☐ | 2 | [Add Two Numbers](https://leetcode.com/problems/add-two-numbers/) | Medium | 链表 · 进位 | 必做 |
| ☐ | 143 | [Reorder List](https://leetcode.com/problems/reorder-list/) | Medium | 找中点 + 反转 + 合并 | 必做 |
| ☐ | 146 | [LRU Cache](https://leetcode.com/problems/lru-cache/) | Medium | 设计 · HashMap + 双向链表 | 必做 |
| ☐ | 160 | [Intersection of Two Linked Lists](https://leetcode.com/problems/intersection-of-two-linked-lists/) | Easy | 双指针 · 链表对齐 | 选做 |
| ☐ | 148 | [Sort List](https://leetcode.com/problems/sort-list/) | Medium | 归并排序 · 链表 | 选做 |

> 工作迁移：146 对应缓存淘汰（LRU）；160 对应两条链路的公共节点/共享资源定位；21/2 对应有序数据合并与进位合并。

## 刷题顺序

按上表从上到下做：先做必做；模块过关后再做拓展（原选做）。每道题先按 `LeetCode计划.md` 的单题 8 步流程与探究上限处理。

## 复盘

做完一题，用根目录 `复盘模板.md` 写一张卡；本模块结束后，用本模块的必会模板（需要时对照 `模板库说明.md` 里的 `Template_*.java`）默写一遍核心框架。
