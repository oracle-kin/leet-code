# 14 · 动态规划二

> 阶段：强化期 ｜ 旧周次（仅对照）：W20-W21 ｜ 必做 7 道 / 选做 1 道

## 这个模块在练什么

二维 DP 处理两个序列、网格和背包。背包问题的核心是“选或不选 + 容量”；0-1 背包容量倒序，完全背包正序。

## 识别信号

两个字符串、网格、子集和、硬币组合、编辑距离、回文。

## 必会模板

网格 DP；LCS；编辑距离；0-1 背包；完全背包；区间 DP。

## 常见坑

第一行/列初始化；0-1 倒序；完全背包正序；空间压缩。

## 术语

> 本模块常用术语；跨模块缩写速查见根目录 `术语表.md`。

| 中文 | 英文（缩写） | 解释 |
|---|---|---|
| 二维 DP | 2D DP | `dp[i][j]` 两个维度，如双序列、网格、背包。 |
| 0-1 背包 | 0/1 Knapsack | 每件物品最多选一次；一维写法容量倒序；416、494。 |
| 完全背包 | Unbounded Knapsack / Complete Knapsack | 每件物品可选无限次；一维写法容量正序；518。 |
| 子集和 | Subset Sum | 能否从集合中选若干数凑出目标值；416。 |
| 最长公共子序列 | Longest Common Subsequence（LCS） | 不要求连续，O(mn)；1143。 |
| 编辑距离 | Edit Distance / Levenshtein Distance | 插入/删除/替换的最少次数；O(mn)；72。 |
| 区间 DP | Interval DP | `dp[i][j]` 表示区间 `[i, j]`，按区间长度从小到大递推；647。 |
| 空间压缩 | Space Optimization / Rolling Array | 二维降到一维，注意遍历方向。 |
| 初始条件 | Base Case / Initialization | 第一行/第一列的初始化。 |
| 中心扩展 | Expand Around Center | 647 的另一种回文子串解法。 |

## 题目清单

| 状态 | 题号 | 题目 | 难度 | 题型标签 | 要求 |
|---|---|---|---|---|---|
| ☐ | 62 | [Unique Paths](https://leetcode.com/problems/unique-paths/) | Medium | 网格 DP · 路径数 | 必做 |
| ☐ | 64 | [Minimum Path Sum](https://leetcode.com/problems/minimum-path-sum/) | Medium | 网格 DP · 最小路径和 | 必做 |
| ☐ | 1143 | [Longest Common Subsequence](https://leetcode.com/problems/longest-common-subsequence/) | Medium | 双序列 DP · LCS | 必做 |
| ☐ | 72 | [Edit Distance](https://leetcode.com/problems/edit-distance/) | Medium | 双序列 DP · 编辑距离 | 必做 |
| ☐ | 416 | [Partition Equal Subset Sum](https://leetcode.com/problems/partition-equal-subset-sum/) | Medium | 0-1 背包 · 子集和 | 必做 |
| ☐ | 518 | [Coin Change II](https://leetcode.com/problems/coin-change-ii/) | Medium | 完全背包 · 组合数 | 必做 |
| ☐ | 494 | [Target Sum](https://leetcode.com/problems/target-sum/) | Medium | 0-1 背包 · 目标和 | 必做 |
| ☐ | 647 | [Palindromic Substrings](https://leetcode.com/problems/palindromic-substrings/) | Medium | 中心扩展 · 区间 DP | 选做 |

> 工作迁移：72/1143 对应文本相似度与 diff；416/518/494 对应预算分配、组合计数与约束求解；62/64 对应路径规划；647 对应回文/对称结构检测。

## 刷题顺序

按上表从上到下做：先做必做；模块过关后再做拓展（原选做）。每道题先按 `LeetCode计划.md` 的单题 8 步流程与探究上限处理。

## 复盘

做完一题，用根目录 `复盘模板.md` 写一张卡；本模块结束后，用本模块的必会模板（需要时对照 `模板库说明.md` 里的 `Template_*.java`）默写一遍核心框架。
