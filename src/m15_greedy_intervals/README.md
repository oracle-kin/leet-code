# 15 · 贪心与区间

> 阶段：强化期 ｜ 旧周次（仅对照）：W22-W23 ｜ 必做 7 道 / 选做 1 道

## 这个模块在练什么

贪心是每一步取局部最优，并能证明它不劣于全局最优。区间题先排序，再按起点/终点扫描。

## 识别信号

最少/最多、覆盖、区间重叠/交集、按结束时间排序、跳跃、加油站。

## 必会模板

最远覆盖；按结束时间排序；合并区间；区间交集（双指针）；划分字母。

## 常见坑

排序 key；边界相接算不算重叠；Integer.compare 防溢出；贪心证明。

## 术语

> 本模块常用术语；跨模块缩写速查见根目录 `术语表.md`。

| 中文 | 英文（缩写） | 解释 |
|---|---|---|
| 贪心算法 | Greedy Algorithm | 每一步取当前最优，并证明它不会导致全局更差。 |
| 局部最优 / 全局最优 | Local Optimum / Global Optimum | 当前一步的最优 / 整个问题的最优解。 |
| 交换论证 | Exchange Argument | 假设最优解与贪心不同，交换一步并证明不会变差。 |
| 区间合并 | Merge Intervals | 按起点排序，依次合并重叠/相接的区间；56。 |
| 区间交集 | Interval Intersection | 两个有序区间列表用双指针求交集；986。 |
| 覆盖 | Coverage | 当前能到达的最远位置/覆盖范围；55、45、452。 |
| 按结束时间排序 | Sort by End Time | 结束越早，留给后面的空间越大；435、452。 |
| 比较器 | Comparator | 自定义排序 key；用 `Integer.compare` 防溢出。 |

## 题目清单

| 状态 | 题号 | 题目 | 难度 | 题型标签 | 要求 |
|---|---|---|---|---|---|
| ☐ | 55 | [Jump Game](https://leetcode.com/problems/jump-game/) | Medium | 贪心 · 最远覆盖 | 必做 |
| ☐ | 45 | [Jump Game II](https://leetcode.com/problems/jump-game-ii/) | Medium | 贪心 · 最少步数 | 必做 |
| ☐ | 56 | [Merge Intervals](https://leetcode.com/problems/merge-intervals/) | Medium | 区间 · 合并 | 必做 |
| ☐ | 986 | [Interval List Intersections](https://leetcode.com/problems/interval-list-intersections/) | Medium | 区间 · 双指针 · 交集 | 必做 |
| ☐ | 435 | [Non-overlapping Intervals](https://leetcode.com/problems/non-overlapping-intervals/) | Medium | 区间 · 最多不重叠 | 必做 |
| ☐ | 452 | [Minimum Number of Arrows to Burst Balloons](https://leetcode.com/problems/minimum-number-of-arrows-to-burst-balloons/) | Medium | 区间 · 最少箭 | 必做 |
| ☐ | 763 | [Partition Labels](https://leetcode.com/problems/partition-labels/) | Medium | 贪心 · 划分字母 | 必做 |
| ☐ | 134 | [Gas Station](https://leetcode.com/problems/gas-station/) | Medium | 贪心 · 加油站 | 选做 |

> 工作迁移：56/986 对应日程/时间窗的合并与交集；435/452 对应冲突检测与资源最少覆盖；763 对应按最后出现位置切分区间；55/45 对应最远可达与最少步数。

## 刷题顺序

按上表从上到下做：先做必做；模块过关后再做拓展（原选做）。每道题先按 `LeetCode计划.md` 的单题 8 步流程与探究上限处理。

## 复盘

做完一题，用根目录 `复盘模板.md` 写一张卡；本模块结束后，用本模块的必会模板（需要时对照 `模板库说明.md` 里的 `Template_*.java`）默写一遍核心框架。
