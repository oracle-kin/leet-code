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
| ☐ | 234 | [Palindrome Linked List](https://leetcode.com/problems/palindrome-linked-list/) | Easy | 找中点 + 反转 · 回文 | 选做 |
| ☐ | 148 | [Sort List](https://leetcode.com/problems/sort-list/) | Medium | 归并排序 · 链表 | 选做 |

## 刷题顺序

按上表从上到下做：先做必做；模块过关后再做拓展（原选做）。每道题先按 `LeetCode计划.md` 的单题 8 步流程与探究上限处理。

## 复盘

做完一题，用根目录 `复盘模板.md` 写一张卡；本模块结束后，用相关模块目录里的 `Template_*.java`（索引见 `模板库说明.md`）默写一遍核心框架。
