# 18 · 经典hard

> 阶段：冲刺期 ｜ 旧周次（仅对照）：W26-W27 ｜ 必做 6 道 / 选做 2 道

## 这个模块在练什么

Hard 不要求秒杀，要求能在 10 分钟内讲清思路、复杂度和边界，并写出核心框架。先讲暴力，再讲优化。

## 识别信号

接雨水、最小覆盖、柱状图、窗口最大、K 个一组、序列化、中位数、最长有效括号。

## 必会模板

双指针/单调栈；滑动窗口；单调队列；链表分组反转；序列化。

## 常见坑

不要一上来追求最优；边界讲清楚；写不出完整代码也要写关键函数；复杂度别猜。

## 术语

> 本模块常用术语；跨模块缩写速查见根目录 `术语表.md`。

| 中文 | 英文（缩写） | 解释 |
|---|---|---|
| 单调栈 | Monotonic Stack | 栈内保持单调，求下一个更大/更小；84。 |
| 单调队列 | Monotonic Queue / Monotonic Deque | 队首是窗口最值；239。 |
| 滑动窗口 | Sliding Window | 维护连续区间，右扩左缩；76。 |
| 双指针 | Two Pointers | 两个下标协同扫描；42。 |
| 柱状图 | Histogram | 一排柱子，求最大矩形；84。 |
| 序列化 / 反序列化 | Serialization / Deserialization（SerDes） | 树 ↔ 字符串；297。 |
| 分组反转 | Reverse in k-Group | 每 k 个一组反转链表；25。 |
| 中位数 | Median | 排序后位于中间的数；4 用二分找两个有序数组的中位数。 |
| 二分查找 | Binary Search | 每次排除一半搜索空间；4。 |

## 题目清单

| 状态 | 题号 | 题目 | 难度 | 题型标签 | 要求 |
|---|---|---|---|---|---|
| ☐ | 42 | [Trapping Rain Water](https://leetcode.com/problems/trapping-rain-water/) | Hard | 双指针/单调栈 · 接雨水 | 必做 |
| ☐ | 76 | [Minimum Window Substring](https://leetcode.com/problems/minimum-window-substring/) | Hard | 滑动窗口 · 最小覆盖 | 必做 |
| ☐ | 84 | [Largest Rectangle in Histogram](https://leetcode.com/problems/largest-rectangle-in-histogram/) | Hard | 单调栈 · 柱状图 | 必做 |
| ☐ | 239 | [Sliding Window Maximum](https://leetcode.com/problems/sliding-window-maximum/) | Hard | 单调队列 · 窗口最大 | 必做 |
| ☐ | 25 | [Reverse Nodes in k-Group](https://leetcode.com/problems/reverse-nodes-in-k-group/) | Hard | 链表 · K 个一组 | 必做 |
| ☐ | 297 | [Serialize and Deserialize Binary Tree](https://leetcode.com/problems/serialize-and-deserialize-binary-tree/) | Hard | 设计 · 序列化树 | 必做 |
| ☐ | 4 | [Median of Two Sorted Arrays](https://leetcode.com/problems/median-of-two-sorted-arrays/) | Hard | 二分 · 两个有序数组中位数 | 选做 |
| ☐ | 32 | [Longest Valid Parentheses](https://leetcode.com/problems/longest-valid-parentheses/) | Hard | 栈/DP · 最长有效括号 | 选做 |

> 工作迁移：42/84/239 对应指标水位、柱状统计、滑动窗口极值；297 对应对象树序列化（网络传输/持久化）；32 对应括号/嵌套结构的合法性校验；76 对应最小覆盖窗口（日志/规则匹配）。

## 刷题顺序

按上表从上到下做：先做必做；模块过关后再做拓展（原选做）。每道题先按 `LeetCode计划.md` 的单题 8 步流程与探究上限处理。

## 复盘

做完一题，用根目录 `复盘模板.md` 写一张卡；本模块结束后，用本模块的必会模板（需要时对照 `模板库说明.md` 里的 `Template_*.java`）默写一遍核心框架。
