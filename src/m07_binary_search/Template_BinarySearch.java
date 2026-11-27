package m07_binary_search;

public class Template_BinarySearch {

    // 1. 左闭右闭：找 target，找不到返回 -1
    int binarySearch(int[] nums, int target) {
        int left = 0, right = nums.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] == target) return mid;
            if (nums[mid] < target) left = mid + 1;
            else right = mid - 1;
        }
        return -1;
    }

    // 2. 左闭右开：第一个 >= target 的位置（lower_bound）
    int lowerBound(int[] nums, int target) {
        int left = 0, right = nums.length;
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] < target) left = mid + 1;
            else right = mid;
        }
        return left;
    }

    // 3. 二分答案：最小可行值
    int binaryAnswer(int[] nums, int limit) {
        int left = 0, right = (int) 1e9;
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (feasible(nums, mid, limit)) right = mid;
            else left = mid + 1;
        }
        return left;
    }

    boolean feasible(int[] nums, int x, int limit) {
        // TODO: 根据题目写 check：x 是否可行？
        return true;
    }
}
