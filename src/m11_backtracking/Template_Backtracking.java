package m11_backtracking;

import java.util.ArrayList;
import java.util.List;

public class Template_Backtracking {

    List<List<Integer>> ans = new ArrayList<>();
    List<Integer> path = new ArrayList<>();

    // 组合/子集：用 start 控制顺序；排序后去重
    void dfs(int[] nums, int start) {
        ans.add(new ArrayList<>(path)); // 每个节点都收集
        for (int i = start; i < nums.length; i++) {
            if (i > start && nums[i] == nums[i - 1]) continue; // 去重
            path.add(nums[i]);
            dfs(nums, i + 1);
            path.remove(path.size() - 1);
        }
    }

    // 排列：用 used 控制顺序
    void permute(int[] nums, boolean[] used) {
        if (path.size() == nums.length) {
            ans.add(new ArrayList<>(path));
            return;
        }
        for (int i = 0; i < nums.length; i++) {
            if (used[i]) continue;
            used[i] = true;
            path.add(nums[i]);
            permute(nums, used);
            path.remove(path.size() - 1);
            used[i] = false;
        }
    }
}
