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
| ☐ | 63 | [Unique Paths II](https://leetcode.com/problems/unique-paths-ii/) | Medium | 网格 DP · 障碍 | 选做 |

## 刷题顺序

按上表从上到下做：先做必做；模块过关后再做拓展（原选做）。每道题先按 `LeetCode计划.md` 的单题 8 步流程与探究上限处理。

## 复盘

做完一题，用根目录 `复盘模板.md` 写一张卡；本模块结束后，用相关模块目录里的 `Template_*.java`（索引见 `模板库说明.md`）默写一遍核心框架。
