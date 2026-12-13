# 09 · 二叉树进阶与BST

> 阶段：强化期 ｜ 旧周次（仅对照）：W11-W12 ｜ 必做 8 道 / 选做 3 道

## 这个模块在练什么

进阶树题考三件事：BST 的中序有序、LCA 的返回条件、构造题的索引切分；再加一个高频工程操作——BST 删除节点。路径和题则用“前缀和 + 回溯”。

## 识别信号

BST 验证/第 K/范围/删除、LCA、前序+中序构造、路径和。

## 必会模板

BST 上下界；中序第 K；LCA 后序；BST 删除（后继替换）；构造索引区间；前缀和 + HashMap。

## 常见坑

BST 只比父子；LCA 的 p/q 在子树；构造边界；路径和要撤销前缀；BST 删除两个孩子的节点时用中序后继/前驱替换。

## 术语

> 本模块常用术语；跨模块缩写速查见根目录 `术语表.md`。

| 中文 | 英文（缩写） | 解释 |
|---|---|---|
| 二叉搜索树 | Binary Search Tree（BST） | 左子树所有值 < 节点值 < 右子树所有值；中序遍历升序。 |
| 中序遍历 | Inorder Traversal | 左 → 根 → 右；BST 第 K 小靠它。 |
| 中序后继 | Inorder Successor | 中序中后一个节点；BST 中是大于该节点的最小节点；450。 |
| BST 删除 | BST Deletion | 删除节点分三种情况；有两个孩子时用中序后继替换；450。 |
| 构造题 | Tree Construction | 从前序+中序（或后序+中序）切分索引重建二叉树；105。 |
| 最近公共祖先 | Lowest Common Ancestor（LCA） | 同时是 p、q 祖先且深度最大的节点；236、235。 |
| BST 上下界 | BST Lower/Upper Bound Validation | 给每个节点传 `(low, high)`，不能只比较父子；98。 |
| 平衡二叉树 | Height-Balanced Binary Tree | 任意节点左右子树高度差不超过 1；108。 |
| 前缀和 + 回溯 | Prefix Sum + Backtracking | 树上路径和：进入加、离开撤销；437。 |
| 路径和 | Path Sum | 路径上节点值之和；437 是任意向下路径。 |

## 题目清单

| 状态 | 题号 | 题目 | 难度 | 题型标签 | 要求 |
|---|---|---|---|---|---|
| ☐ | 199 | [Binary Tree Right Side View](https://leetcode.com/problems/binary-tree-right-side-view/) | Medium | 层序 · 右视图 | 必做 |
| ☐ | 236 | [Lowest Common Ancestor of a Binary Tree](https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-tree/) | Medium | LCA · 后序 | 必做 |
| ☐ | 105 | [Construct Binary Tree from Preorder and Inorder Traversal](https://leetcode.com/problems/construct-binary-tree-from-preorder-and-inorder-traversal/) | Medium | 构造 · 前序+中序 | 必做 |
| ☐ | 98 | [Validate Binary Search Tree](https://leetcode.com/problems/validate-binary-search-tree/) | Medium | BST · 上下界 | 必做 |
| ☐ | 230 | [Kth Smallest Element in a BST](https://leetcode.com/problems/kth-smallest-element-in-a-bst/) | Medium | BST · 中序第 K | 必做 |
| ☐ | 235 | [Lowest Common Ancestor of a Binary Search Tree](https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-search-tree/) | Medium | BST · LCA | 必做 |
| ☐ | 450 | [Delete Node in a BST](https://leetcode.com/problems/delete-node-in-a-bst/) | Medium | BST · 删除 · 后继 | 必做 |
| ☐ | 437 | [Path Sum III](https://leetcode.com/problems/path-sum-iii/) | Medium | 前缀和 · 路径 III | 必做 |
| ☐ | 108 | [Convert Sorted Array to Binary Search Tree](https://leetcode.com/problems/convert-sorted-array-to-binary-search-tree/) | Easy | 有序数组 · 平衡 BST | 选做 |
| ☐ | 173 | [Binary Search Tree Iterator](https://leetcode.com/problems/binary-search-tree-iterator/) | Medium | 设计 · BST 迭代器 | 选做 |
| ☐ | 124 | [Binary Tree Maximum Path Sum](https://leetcode.com/problems/binary-tree-maximum-path-sum/) | Hard | 后序 · 最大路径和 | 选做 |

> 工作迁移：98/230/450/173 对应有序索引（区间查询、删除、分页迭代）；235/236 对应层级数据中“最近公共负责人”；437 对应树上路径指标聚合。

## 刷题顺序

按上表从上到下做：先做必做；模块过关后再做拓展（原选做）。每道题先按 `LeetCode计划.md` 的单题 8 步流程与探究上限处理。

## 复盘

做完一题，用根目录 `复盘模板.md` 写一张卡；本模块结束后，用本模块的必会模板（需要时对照 `模板库说明.md` 里的 `Template_*.java`）默写一遍核心框架。
