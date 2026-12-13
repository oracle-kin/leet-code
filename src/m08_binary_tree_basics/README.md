# 08 · 二叉树基础

> 阶段：筑基期 ｜ 旧周次（仅对照）：W9-W10 ｜ 必做 8 道 / 选做 1 道

## 这个模块在练什么

二叉树是递归定义的：先想当前节点做什么，再想左右子树返回什么。前/中/后/层四种遍历是所有树题的基础；572 进一步练“同一棵树”的比较，是 JSON diff、子树匹配的抽象。

## 识别信号

深度、路径、对称、翻转、层序、直径、子树。

## 必会模板

递归三序；层序 BFS；后序返回左右结果；全局变量 vs 返回值。

## 常见坑

空节点返回值；全局变量初始化；层序每层大小；递归栈深度。

## 题目清单

| 状态 | 题号 | 题目 | 难度 | 题型标签 | 要求 |
|---|---|---|---|---|---|
| ☐ | 94 | [Binary Tree Inorder Traversal](https://leetcode.com/problems/binary-tree-inorder-traversal/) | Easy | 中序 · 递归/迭代 | 必做 |
| ☐ | 102 | [Binary Tree Level Order Traversal](https://leetcode.com/problems/binary-tree-level-order-traversal/) | Medium | 层序 · BFS | 必做 |
| ☐ | 104 | [Maximum Depth of Binary Tree](https://leetcode.com/problems/maximum-depth-of-binary-tree/) | Easy | 递归 · 最大深度 | 必做 |
| ☐ | 226 | [Invert Binary Tree](https://leetcode.com/problems/invert-binary-tree/) | Easy | 递归 · 翻转 | 必做 |
| ☐ | 101 | [Symmetric Tree](https://leetcode.com/problems/symmetric-tree/) | Easy | 递归 · 对称 | 必做 |
| ☐ | 543 | [Diameter of Binary Tree](https://leetcode.com/problems/diameter-of-binary-tree/) | Easy | 后序 · 直径 | 必做 |
| ☐ | 112 | [Path Sum](https://leetcode.com/problems/path-sum/) | Easy | 递归 · 路径和 | 必做 |
| ☐ | 572 | [Subtree of Another Tree](https://leetcode.com/problems/subtree-of-another-tree/) | Easy | 递归 · 树匹配 | 必做 |
| ☐ | 144 | [Binary Tree Preorder Traversal](https://leetcode.com/problems/binary-tree-preorder-traversal/) | Easy | 前序 · 递归/迭代 | 选做 |

> 工作迁移：94/102/144 对应层级数据（组织架构、菜单树）的遍历；572 对应子树/JSON 片段匹配；543/112 对应深度、路径指标计算。

## 刷题顺序

按上表从上到下做：先做必做；模块过关后再做拓展（原选做）。每道题先按 `LeetCode计划.md` 的单题 8 步流程与探究上限处理。

## 复盘

做完一题，用根目录 `复盘模板.md` 写一张卡；本模块结束后，用本模块的必会模板（需要时对照 `模板库说明.md` 里的 `Template_*.java`）默写一遍核心框架。
