# 17 · 高频混合

> 阶段：冲刺期 ｜ 旧周次（仅对照）：W24-W25 ｜ 必做 12 道 / 选做 3 道

## 这个模块在练什么

这个阶段不再按专题，而是按面试频率混合。目标是把“识别题型 → 选模板 → 写代码”压缩到 10 分钟内。

## 识别信号

矩阵、原地哈希、下一个排列、链表复制/重排、表达式、单调栈、众数/缺失数。

## 必会模板

矩阵四边界；三次反转；原地哈希；下一个排列；表达式栈；Boyer-Moore 投票。

## 常见坑

边界收缩；下标映射；原地修改覆盖；溢出；41 的答案范围是 1..n+1；169 投票法的计数归零时机。

## 术语

> 本模块常用术语；跨模块缩写速查见根目录 `术语表.md`。

| 中文 | 英文（缩写） | 解释 |
|---|---|---|
| 矩阵 | Matrix | 二维数组；螺旋、旋转、置零都考边界。 |
| 原地哈希 | In-place Hashing | 把数组本身当下标哈希表；41。 |
| 下一个排列 | Next Permutation | 找下一个字典序更大的排列；31。 |
| 三次反转 | Triple Reversal | 整体反转 → 反转前 k 个 → 反转剩余部分；189。 |
| 前缀积 / 后缀积 | Prefix Product / Suffix Product | 前缀积 × 后缀积 = 除自身以外的乘积；238。 |
| Kadane 算法 | Kadane's Algorithm | 最大子数组和的 O(n) 线性 DP；53。 |
| Boyer–Moore 投票算法 | Boyer–Moore Majority Vote Algorithm | 候选数 + 计数器，O(n) 时间 O(1) 空间找 >n/2 众数；169。 |
| 众数 | Majority Element | 出现次数最多的元素；169 特指出现次数 > n/2。 |
| 中缀表达式 | Infix Expression | 运算符在操作数中间；227。 |
| 环检测 | Cycle Detection | 287 把数组下标当链表 `next` 判环。 |

## 题目清单

| 状态 | 题号 | 题目 | 难度 | 题型标签 | 要求 |
|---|---|---|---|---|---|
| ☐ | 238 | [Product of Array Except Self](https://leetcode.com/problems/product-of-array-except-self/) | Medium | 前缀/后缀 · 除自身 | 必做 |
| ☐ | 53 | [Maximum Subarray](https://leetcode.com/problems/maximum-subarray/) | Medium | Kadane · 最大子数组 | 必做 |
| ☐ | 54 | [Spiral Matrix](https://leetcode.com/problems/spiral-matrix/) | Medium | 矩阵 · 螺旋 | 必做 |
| ☐ | 48 | [Rotate Image](https://leetcode.com/problems/rotate-image/) | Medium | 矩阵 · 旋转 | 必做 |
| ☐ | 73 | [Set Matrix Zeroes](https://leetcode.com/problems/set-matrix-zeroes/) | Medium | 矩阵 · 置零 | 必做 |
| ☐ | 31 | [Next Permutation](https://leetcode.com/problems/next-permutation/) | Medium | 下一个排列 · 原地 | 必做 |
| ☐ | 189 | [Rotate Array](https://leetcode.com/problems/rotate-array/) | Medium | 旋转数组 · 三次反转 | 必做 |
| ☐ | 287 | [Find the Duplicate Number](https://leetcode.com/problems/find-the-duplicate-number/) | Medium | 环检测 · 重复数 | 必做 |
| ☐ | 138 | [Copy List with Random Pointer](https://leetcode.com/problems/copy-list-with-random-pointer/) | Medium | 链表 · 随机指针 | 必做 |
| ☐ | 227 | [Basic Calculator II](https://leetcode.com/problems/basic-calculator-ii/) | Medium | 栈 · 表达式 II | 必做 |
| ☐ | 169 | [Majority Element](https://leetcode.com/problems/majority-element/) | Easy | Boyer-Moore 投票 · 众数 | 必做 |
| ☐ | 41 | [First Missing Positive](https://leetcode.com/problems/first-missing-positive/) | Hard | 原地哈希 · 下标映射 | 必做 |
| ☐ | 92 | [Reverse Linked List II](https://leetcode.com/problems/reverse-linked-list-ii/) | Medium | 链表 · 区间反转 | 选做 |
| ☐ | 316 | [Remove Duplicate Letters](https://leetcode.com/problems/remove-duplicate-letters/) | Medium | 单调栈 · 去重 | 选做 |
| ☐ | 402 | [Remove K Digits](https://leetcode.com/problems/remove-k-digits/) | Medium | 单调栈 · 去 K 位 | 选做 |

> 工作迁移：169 对应主导值/投票统计；41 对应 ID 分配与缺失编号查找；238/53 对应指标聚合；54/48/73 对应报表矩阵变换；227 对应表达式/规则计算；287 对应重复 ID 检测；138 对应深拷贝对象图。

## 刷题顺序

按上表从上到下做：先做必做；模块过关后再做拓展（原选做）。每道题先按 `LeetCode计划.md` 的单题 8 步流程与探究上限处理。

## 复盘

做完一题，用根目录 `复盘模板.md` 写一张卡；本模块结束后，用本模块的必会模板（需要时对照 `模板库说明.md` 里的 `Template_*.java`）默写一遍核心框架。
