# 13 · 动态规划一

> 阶段：强化期 ｜ 旧周次（仅对照）：W18-W19 ｜ 必做 8 道 / 选做 2 道

## 这个模块在练什么

DP 的第一步是定义状态，不是写方程。先写递归暴力，再加记忆化，最后改递推。线性 DP 关注“前 i 个”或“以 i 结尾”。

## 识别信号

计数、最值、可行性、前 i 个、以 i 结尾、爬楼梯/打家劫舍/零钱/股票买卖/单词拆分/LIS。

## 必会模板

1D dp；打家劫舍；完全背包；LIS；状态机。

## 常见坑

状态定义不清；初始化；空间压缩遍历方向；LIS 的 O(n log n)。

## 术语

> 本模块常用术语；跨模块缩写速查见根目录 `术语表.md`。

| 中文 | 英文（缩写） | 解释 |
|---|---|---|
| 动态规划 | Dynamic Programming（DP） | 拆成重叠子问题并缓存答案；需要最优子结构 + 重叠子问题。 |
| 状态 | State | 用一组变量描述子问题，如 `dp[i]`。 |
| 状态转移方程 | State Transition Equation / Recurrence | 用更小的状态推出当前状态的公式。 |
| 初始条件 | Base Case / Initialization | 最小子问题的答案；初始化错后面全错。 |
| 记忆化搜索 | Memoization / Top-down DP | 写递归，把算过的结果存起来，没算过才递归。 |
| 递推 | Bottom-up DP / Tabulation | 从最小状态开始按顺序填表。 |
| 线性 DP | Linear DP | 一维状态，如「前 i 个」或「以 i 结尾」。 |
| 环形 DP | Circular DP | 环形问题拆成「不选首」和「不选尾」两次线性 DP；213。 |
| 完全背包 | Unbounded Knapsack / Complete Knapsack | 物品可选无限次；一维容量正序；322。 |
| 最长递增子序列 | Longest Increasing Subsequence（LIS） | 不要求连续；O(n²) DP 或 O(n log n)；300。 |
| 状态机 DP | State-Machine DP | 用持有/卖出/冷冻等状态描述选择；122、309。 |
| 空间压缩 | Space Optimization / Rolling Array | 只保留计算下一状态所需的上一行/前几个状态。 |
| 重叠子问题 | Overlapping Subproblems | 不同路径重复求解同一个子问题；DP 相对分治的关键。 |
| 最优子结构 | Optimal Substructure | 大问题的最优解由子问题的最优解组成。 |

## 题目清单

| 状态 | 题号 | 题目 | 难度 | 题型标签 | 要求 |
|---|---|---|---|---|---|
| ☐ | 70 | [Climbing Stairs](https://leetcode.com/problems/climbing-stairs/) | Easy | 线性 DP · 爬楼梯 | 必做 |
| ☐ | 198 | [House Robber](https://leetcode.com/problems/house-robber/) | Medium | 线性 DP · 打家劫舍 | 必做 |
| ☐ | 213 | [House Robber II](https://leetcode.com/problems/house-robber-ii/) | Medium | 环形 DP · 打家劫舍 II | 必做 |
| ☐ | 322 | [Coin Change](https://leetcode.com/problems/coin-change/) | Medium | 完全背包 · 零钱 | 必做 |
| ☐ | 122 | [Best Time to Buy and Sell Stock II](https://leetcode.com/problems/best-time-to-buy-and-sell-stock-ii/) | Medium | 贪心/状态机 · 多次交易 | 必做 |
| ☐ | 139 | [Word Break](https://leetcode.com/problems/word-break/) | Medium | DP · 单词拆分 | 必做 |
| ☐ | 300 | [Longest Increasing Subsequence](https://leetcode.com/problems/longest-increasing-subsequence/) | Medium | LIS · DP/二分 | 必做 |
| ☐ | 152 | [Maximum Product Subarray](https://leetcode.com/problems/maximum-product-subarray/) | Medium | 状态机 · 最大乘积 | 必做 |
| ☐ | 91 | [Decode Ways](https://leetcode.com/problems/decode-ways/) | Medium | 线性 DP · 解码 | 选做 |
| ☐ | 309 | [Best Time to Buy and Sell Stock with Cooldown](https://leetcode.com/problems/best-time-to-buy-and-sell-stock-with-cooldown/) | Medium | 状态机 · 冷冻期 | 选做 |

> 工作迁移：198/213 对应带约束的资源选择；322 对应最少资源/最少步骤；122 对应价格/指标序列的多段收益；139 对应文本分词与规则匹配；300 对应最长增长趋势。股票系列（121/122/309）是面试高频状态机，建议连做。

## 刷题顺序

按上表从上到下做：先做必做；模块过关后再做拓展（原选做）。每道题先按 `LeetCode计划.md` 的单题 8 步流程与探究上限处理。

## 复盘

做完一题，用根目录 `复盘模板.md` 写一张卡；本模块结束后，用本模块的必会模板（需要时对照 `模板库说明.md` 里的 `Template_*.java`）默写一遍核心框架。
