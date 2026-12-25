# LeetCode 150 · 本地题目库

> 题目链接、难度、英文标题来自 LeetCode 公共元数据。
>
> 计划按**掌握度**推进，不设周历；阶段划分与验收标准见 `LeetCode计划.md` §5.1，单题做法见 §2.1。
>
> **题面不落地**：LeetCode 题面版权归 LeetCode；文件不复制题面，只保留题号、标题、链接、难度、题型标签和刷题模板（个别模块附解法要点）。做题时点链接看英文题面。

## 怎么用

1. 先读 `LeetCode计划.md` 的阶段目标、**选题原则**、单题 8 步流程和探究上限。
2. 按模块目录顺序刷；每个模块先读 `src/mXX_*/README.md` 的核心思想，再打开题目文件。时间紧时先做每模块标记「必做」的题，优先做与工作场景重合的题。
3. 每道题按 8 步流程做，卡住按探究上限看提示/题解；做完用根目录 `复盘模板.md` 记一张卡。
4. 进度记在 `进度表.md`；每次学习先清复习队列，再开新题。
5. 想补「日常工作中直接用得上」的题，看 [`工作场景题单.md`](工作场景题单.md)（不占 150 名额）。
6. 遇到不认识的术语/缩写（如「前缀和」「BFS」「DSU」），先看对应模块 README 的「术语」小节；跨模块缩写速查和模块入口见 [`术语表.md`](术语表.md)。

## 模块索引

| 模块 | 阶段 | 旧周次（仅对照） | 必做 | 选做 | 入口 |
|---|---|---|---|---|---|
| 01 数组与字符串 | 筑基期 | W1 | 4 | 2 | [README](src/m01_arrays_strings/README.md) |
| 02 哈希表 | 筑基期 | W2 | 6 | 0 | [README](src/m02_hash_table/README.md) |
| 03 双指针 | 筑基期 | W3 | 6 | 1 | [README](src/m03_two_pointers/README.md) |
| 04 滑动窗口 | 筑基期 | W4 | 6 | 1 | [README](src/m04_sliding_window/README.md) |
| 05 栈与队列 | 筑基期 | W5 | 6 | 1 | [README](src/m05_stack_queue/README.md) |
| 06 链表 | 筑基期 | W6-W7 | 8 | 2 | [README](src/m06_linked_list/README.md) |
| 07 二分查找 | 筑基期 | W8 | 7 | 1 | [README](src/m07_binary_search/README.md) |
| 08 二叉树基础 | 筑基期 | W9-W10 | 8 | 1 | [README](src/m08_binary_tree_basics/README.md) |
| 09 二叉树进阶与BST | 强化期 | W11-W12 | 8 | 3 | [README](src/m09_binary_tree_advanced_bst/README.md) |
| 10 堆与TopK | 强化期 | W13 | 6 | 1 | [README](src/m10_heap_topk/README.md) |
| 11 回溯 | 强化期 | W14-W15 | 8 | 1 | [README](src/m11_backtracking/README.md) |
| 12 图论 | 强化期 | W16-W17 | 8 | 0 | [README](src/m12_graph/README.md) |
| 13 动态规划一 | 强化期 | W18-W19 | 8 | 2 | [README](src/m13_dynamic_programming_1/README.md) |
| 14 动态规划二 | 强化期 | W20-W21 | 7 | 1 | [README](src/m14_dynamic_programming_2/README.md) |
| 15 贪心与区间 | 强化期 | W22-W23 | 7 | 1 | [README](src/m15_greedy_intervals/README.md) |
| 16 Trie与设计 | 强化期 | W23 | 5 | 1 | [README](src/m16_trie_design/README.md) |
| 17 高频混合 | 冲刺期 | W24-W25 | 12 | 3 | [README](src/m17_high_frequency_mixed/README.md) |
| 18 经典hard | 冲刺期 | W26-W27 | 6 | 2 | [README](src/m18_classic_hard/README.md) |

**合计：必做 126 道 + 选做 24 道 = 150 道。**

> 03 双指针另有 1 道附加练习：611 Valid Triangle Number（见 [m03 README](src/m03_two_pointers/README.md)），不占 150 名额。

> 选做 = 拓展，不是门槛；模块未过关时先补必做，不做拓展。

## 目录

- `src/m01_` 到 `src/m18_`：按模块归档的题目与模板文件（包名与目录一一对应）。
- `模板库说明.md`：15 个核心模板的存放位置与使用方法（模板在各模块目录内，文件名为 `Template_*.java`）。
- `复盘模板.md`：每道题做完后的固定记录格式。
- `复杂度速查.md`：时间/空间复杂度的快速判断。
- `Java语法速查.md`：刷题高频 Java 写法（字符串字符排序、排序比较器、Map/栈/堆等）。
- `术语表.md`：跨模块缩写速查 + 各模块术语入口（详细解释在各模块 README 的「术语」小节）。
- `进度表.md`：150 道题的进度与三刷记录。
- `工作场景题单.md`：按「日常工作场景」组织的扩展题，不占 150 名额。
