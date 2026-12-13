# 10 · 堆与TopK

> 阶段：强化期 ｜ 旧周次（仅对照）：W13 ｜ 必做 6 道 / 选做 1 道

## 这个模块在练什么

堆适合“只关心最大/最小的 K 个”。Java 的 PriorityQueue 默认小根堆；第 K 大通常用小根堆，第 K 小用大根堆。

## 识别信号

第 K 大/小、前 K 高频、流式中位数、合并 K 个有序链表、任务调度。

## 必会模板

小根堆维护 K 个；大根堆；双堆中位数；多路归并；字典序 tie-break。

## 常见坑

第 K 大用小根堆；比较器溢出；堆大小超过 K 要 poll；双堆平衡；频率相同时的字典序 tie-break（692 常错点）。

## 术语

> 本模块常用术语；跨模块缩写速查见根目录 `术语表.md`。

| 中文 | 英文（缩写） | 解释 |
|---|---|---|
| 堆 | Heap | 满足堆性质的完全二叉树；`peek` O(1)，`push`/`pop` O(log n)。 |
| 二叉堆 | Binary Heap | 最常见的堆实现；Java `PriorityQueue` 底层就是它。 |
| 优先队列 | Priority Queue（PQ） | 每次取优先级最高/最低元素的抽象结构；通常用堆实现。 |
| 大根堆 / 小根堆 | Max-Heap / Min-Heap | 堆顶最大/最小；Java `PriorityQueue` 默认小根堆。 |
| Top-K | Top-K | 只关心最大/最小的 K 个；用大小为 K 的堆，O(n log k)。 |
| 双堆 | Two Heaps / Dual Heap | 较小一半用大根堆、较大一半用小根堆；295。 |
| 多路归并 | K-way Merge | 合并 k 个有序序列，堆存当前最小；O(N log k)；23。 |
| 字典序 | Lexicographical Order | 像查字典一样逐字符比较；692。 |
| 平局决胜 | Tie-breaking | 主排序键相同时的次级排序规则。 |
| 比较器 | Comparator | 自定义排序规则；用 `Integer.compare` 防溢出。 |
| 快速选择 | Quickselect | 类似快排 partition，平均 O(n) 找第 K 大/小；215。 |
| 桶排序 | Bucket Sort | 按频率/值域分桶，范围有限时可做到 O(n)；347。 |

## 题目清单

| 状态 | 题号 | 题目 | 难度 | 题型标签 | 要求 |
|---|---|---|---|---|---|
| ☐ | 703 | [Kth Largest Element in a Stream](https://leetcode.com/problems/kth-largest-element-in-a-stream/) | Easy | 设计 · 小根堆 K 大 | 必做 |
| ☐ | 215 | [Kth Largest Element in an Array](https://leetcode.com/problems/kth-largest-element-in-an-array/) | Medium | Top-K · 小根堆/快选 | 必做 |
| ☐ | 347 | [Top K Frequent Elements](https://leetcode.com/problems/top-k-frequent-elements/) | Medium | 频率 + 堆/桶 | 必做 |
| ☐ | 692 | [Top K Frequent Words](https://leetcode.com/problems/top-k-frequent-words/) | Medium | 频率 + 堆 · 字典序 tie-break | 必做 |
| ☐ | 23 | [Merge k Sorted Lists](https://leetcode.com/problems/merge-k-sorted-lists/) | Hard | 多路归并 · 堆 | 必做 |
| ☐ | 295 | [Find Median from Data Stream](https://leetcode.com/problems/find-median-from-data-stream/) | Hard | 设计 · 双堆中位数 | 必做 |
| ☐ | 973 | [K Closest Points to Origin](https://leetcode.com/problems/k-closest-points-to-origin/) | Medium | Top-K · 距离 | 选做 |

> 工作迁移：215/347/692 对应榜单、Top-N 报表和带稳定排序的排名；23 对应合并多个有序日志/分片结果；295 对应实时分位数；703 对应流式排行榜。

## 刷题顺序

按上表从上到下做：先做必做；模块过关后再做拓展（原选做）。每道题先按 `LeetCode计划.md` 的单题 8 步流程与探究上限处理。

## 复盘

做完一题，用根目录 `复盘模板.md` 写一张卡；本模块结束后，用本模块的必会模板（需要时对照 `模板库说明.md` 里的 `Template_*.java`）默写一遍核心框架。
