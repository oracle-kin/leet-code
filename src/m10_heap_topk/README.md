# 10 · 堆与TopK

> 阶段：强化期 ｜ 旧周次（仅对照）：W13 ｜ 必做 6 道 / 选做 1 道

## 这个模块在练什么

堆适合“只关心最大/最小的 K 个”。Java 的 PriorityQueue 默认小根堆；第 K 大通常用小根堆，第 K 小用大根堆。

## 识别信号

第 K 大/小、前 K 高频、流式中位数、合并 K 个有序链表、任务调度。

## 必会模板

小根堆维护 K 个；大根堆；双堆中位数；多路归并。

## 常见坑

第 K 大用小根堆；比较器溢出；堆大小超过 K 要 poll；双堆平衡。

## 题目清单

| 状态 | 题号 | 题目 | 难度 | 题型标签 | 要求 |
|---|---|---|---|---|---|
| ☐ | 703 | [Kth Largest Element in a Stream](https://leetcode.com/problems/kth-largest-element-in-a-stream/) | Easy | 设计 · 小根堆 K 大 | 必做 |
| ☐ | 1046 | [Last Stone Weight](https://leetcode.com/problems/last-stone-weight/) | Easy | 大根堆 · 模拟 | 必做 |
| ☐ | 215 | [Kth Largest Element in an Array](https://leetcode.com/problems/kth-largest-element-in-an-array/) | Medium | Top-K · 小根堆/快选 | 必做 |
| ☐ | 347 | [Top K Frequent Elements](https://leetcode.com/problems/top-k-frequent-elements/) | Medium | 频率 + 堆/桶 | 必做 |
| ☐ | 23 | [Merge k Sorted Lists](https://leetcode.com/problems/merge-k-sorted-lists/) | Hard | 多路归并 · 堆 | 必做 |
| ☐ | 295 | [Find Median from Data Stream](https://leetcode.com/problems/find-median-from-data-stream/) | Hard | 设计 · 双堆中位数 | 必做 |
| ☐ | 973 | [K Closest Points to Origin](https://leetcode.com/problems/k-closest-points-to-origin/) | Medium | Top-K · 距离 | 选做 |

## 刷题顺序

按上表从上到下做：先做必做；模块过关后再做拓展（原选做）。每道题先按 `LeetCode计划.md` 的单题 8 步流程与探究上限处理。

## 复盘

做完一题，用根目录 `复盘模板.md` 写一张卡；本模块结束后，用相关模块目录里的 `Template_*.java`（索引见 `模板库说明.md`）默写一遍核心框架。
