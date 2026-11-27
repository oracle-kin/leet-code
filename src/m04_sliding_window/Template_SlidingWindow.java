package m04_sliding_window;

import java.util.*;

public class Template_SlidingWindow {

    // 变长窗口：最长满足条件的子串
    int longest(String s) {
        int[] cnt = new int[128];
        int left = 0, ans = 0;
        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            cnt[c]++;
            while (!valid(cnt)) {
                cnt[s.charAt(left)]--;
                left++;
            }
            ans = Math.max(ans, right - left + 1);
        }
        return ans;
    }

    // 定长窗口：长度为 k 的最大和
    int maxSumFixed(int[] nums, int k) {
        int sum = 0;
        for (int i = 0; i < k; i++) sum += nums[i];
        int ans = sum;
        for (int i = k; i < nums.length; i++) {
            sum += nums[i] - nums[i - k];
            ans = Math.max(ans, sum);
        }
        return ans;
    }

    boolean valid(int[] cnt) {
        // TODO: 根据题目定义窗口合法性
        return true;
    }
}
