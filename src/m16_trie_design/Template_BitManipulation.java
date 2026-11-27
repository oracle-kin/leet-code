package m16_trie_design;

public class Template_BitManipulation {

    // 只出现一次的数字：XOR 消对
    int singleNumber(int[] nums) {
        int ans = 0;
        for (int x : nums) ans ^= x;
        return ans;
    }

    // 二进制中 1 的个数：n & (n - 1) 消最低位 1
    int hammingWeight(int n) {
        int count = 0;
        while (n != 0) {
            n &= (n - 1);
            count++;
        }
        return count;
    }

    // 最低位的 1：n & -n
    int lowbit(int n) {
        return n & -n;
    }
}
