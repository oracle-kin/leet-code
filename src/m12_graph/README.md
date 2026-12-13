# 12 · 图论

> 阶段：强化期 ｜ 旧周次（仅对照）：W16-W17 ｜ 必做 8 道 / 选做 0 道

## 这个模块在练什么

图题先建图（邻接表），再选工具：连通性用 DFS/BFS/并查集，依赖顺序用拓扑，最短步数用 BFS，带权最短路用 Dijkstra。网格也是图。并查集特别适合“不断合并、最后分组”的工程问题（如账号合并）。

## 识别信号

岛屿、连通分量、课程表、最短步数、多源扩散、冗余边。

## 必会模板

网格四方向 DFS/BFS；拓扑入度；多源 BFS；并查集；Dijkstra。

## 常见坑

visited 标记时机；拓扑入度更新；多源 BFS 初始队列；边界。

## 术语

> 本模块常用术语；跨模块缩写速查见根目录 `术语表.md`。

| 中文 | 英文（缩写） | 解释 |
|---|---|---|
| 图 | Graph | 顶点 + 边；分有向/无向、带权/无权。 |
| 顶点 / 边 | Vertex（V）/ Edge（E） | 图中的节点 / 连接两个节点的关系。 |
| 邻接表 | Adjacency List | 每个顶点存邻居列表；空间 O(V+E)，最常用。 |
| 邻接矩阵 | Adjacency Matrix | `matrix[i][j]` 表示相连/权重；空间 O(V²)。 |
| 网格图 | Grid Graph | 格子为顶点、上下左右为边；岛屿/扩散题都用它。 |
| 广度优先搜索 | Breadth-First Search（BFS） | 用队列逐层扩散；无权图最短步数。 |
| 深度优先搜索 | Depth-First Search（DFS） | 用递归/栈走到底再回退；连通性、回溯。 |
| 多源 BFS | Multi-source BFS | 所有源点同时入队扩散；994、542。 |
| 连通分量 | Connected Component | 互相可达的最大顶点集合；200、547。 |
| visited 数组 | Visited Array | 标记已访问节点；BFS 通常在入队时标记，DFS 在进入时标记。 |
| 拓扑排序 | Topological Sort / Topological Ordering | DAG 的线性顺序，使每条边 u→v 中 u 在 v 前；207、210。 |
| 入度 | In-degree | 指向该顶点的边数；Kahn 算法从入度 0 开始。 |
| 并查集 | Disjoint Set Union（DSU）/ Union-Find（UF） | `find` 查根、`union` 合并；547、721。 |
| 路径压缩 | Path Compression | `find` 时把路径节点直接挂到根，后续查询接近 O(1)。 |
| 按秩合并 | Union by Rank | 合并时矮树挂到高树下；与路径压缩合用均摊 O(α(n))。 |
| Dijkstra 算法 | Dijkstra's Algorithm | 非负权图单源最短路；堆优化 O((V+E) log V)；743。 |
| 带权图 | Weighted Graph | 边带距离/耗时/费用的图。 |
| 最小生成树 | Minimum Spanning Tree（MST） | 连接所有顶点且总边权最小；Kruskal（排序+并查集）或 Prim（堆）。 |
| Floyd–Warshall 算法 | Floyd–Warshall Algorithm | 全源最短路 O(V³)，可处理负权边（不能有负环）。 |

## 题目清单

| 状态 | 题号 | 题目 | 难度 | 题型标签 | 要求 |
|---|---|---|---|---|---|
| ☐ | 200 | [Number of Islands](https://leetcode.com/problems/number-of-islands/) | Medium | 网格 DFS · 岛屿 | 必做 |
| ☐ | 133 | [Clone Graph](https://leetcode.com/problems/clone-graph/) | Medium | 图 DFS · 克隆 | 必做 |
| ☐ | 207 | [Course Schedule](https://leetcode.com/problems/course-schedule/) | Medium | 拓扑 · 环检测 | 必做 |
| ☐ | 210 | [Course Schedule II](https://leetcode.com/problems/course-schedule-ii/) | Medium | 拓扑 · 输出顺序 | 必做 |
| ☐ | 547 | [Number of Provinces](https://leetcode.com/problems/number-of-provinces/) | Medium | 连通分量 · DFS/并查集 | 必做 |
| ☐ | 721 | [Accounts Merge](https://leetcode.com/problems/accounts-merge/) | Medium | 并查集 · 数据合并 | 必做 |
| ☐ | 994 | [Rotting Oranges](https://leetcode.com/problems/rotting-oranges/) | Medium | 多源 BFS · 腐烂 | 必做 |
| ☐ | 542 | [01 Matrix](https://leetcode.com/problems/01-matrix/) | Medium | 多源 BFS · 距离 | 必做 |

> 工作迁移：207/210 对应发布依赖与任务编排；547/721 对应连通性判断和账号/实体合并；200/994/542 对应区域扩散、故障传播与距离计算；133 对应深拷贝对象图。

## 刷题顺序

按上表从上到下做：先做必做；模块过关后再做拓展（原选做）。每道题先按 `LeetCode计划.md` 的单题 8 步流程与探究上限处理。

## 复盘

做完一题，用根目录 `复盘模板.md` 写一张卡；本模块结束后，用本模块的必会模板（需要时对照 `模板库说明.md` 里的 `Template_*.java`）默写一遍核心框架。
