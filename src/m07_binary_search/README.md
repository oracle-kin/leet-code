# 07 · 二分查找

> 阶段：筑基期 ｜ 旧周次（仅对照）：W8 ｜ 必做 7 道 / 选做 1 道

## 这个模块在练什么

二分的本质不是“数组有序”，而是“答案空间具有单调性/可判定性”。先掌握三套边界模板，再学二分答案。

## 识别信号

有序、旋转、峰值、最小化最大值、最大化最小值、最小速度/容量。

## 必会模板

左闭右闭；左闭右开；找左/右边界；二分答案 check。

## 常见坑

mid 溢出；死循环；返回 left 还是 right；旋转数组先判断哪半有序。

## 题目清单

| 状态 | 题号 | 题目 | 难度 | 题型标签 | 要求 |
|---|---|---|---|---|---|
| ☐ | 704 | [Binary Search](https://leetcode.com/problems/binary-search/) | Easy | 标准二分 · 左闭右闭 | 必做 |
| ☐ | 35 | [Search Insert Position](https://leetcode.com/problems/search-insert-position/) | Easy | 二分 · 插入位置 | 必做 |
| ☐ | 34 | [Find First and Last Position of Element in Sorted Array](https://leetcode.com/problems/find-first-and-last-position-of-element-in-sorted-array/) | Medium | 二分 · 左右边界 | 必做 |
| ☐ | 33 | [Search in Rotated Sorted Array](https://leetcode.com/problems/search-in-rotated-sorted-array/) | Medium | 旋转数组 · 二分 | 必做 |
| ☐ | 153 | [Find Minimum in Rotated Sorted Array](https://leetcode.com/problems/find-minimum-in-rotated-sorted-array/) | Medium | 旋转数组 · 最小值 | 必做 |
| ☐ | 162 | [Find Peak Element](https://leetcode.com/problems/find-peak-element/) | Medium | 二分 · 峰值 | 必做 |
| ☐ | 875 | [Koko Eating Bananas](https://leetcode.com/problems/koko-eating-bananas/) | Medium | 二分答案 · 最小速度 | 必做 |
| ☐ | 74 | [Search a 2D Matrix](https://leetcode.com/problems/search-a-2d-matrix/) | Medium | 二维矩阵 · 二分 | 选做 |

## 刷题顺序

按上表从上到下做：先做必做；模块过关后再做拓展（原选做）。每道题先按 `LeetCode计划.md` 的单题 8 步流程与探究上限处理。

## 复盘

做完一题，用根目录 `复盘模板.md` 写一张卡；本模块结束后，用本模块的必会模板（需要时对照 `模板库说明.md` 里的 `Template_*.java`）默写一遍核心框架。
