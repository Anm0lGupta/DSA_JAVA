class Solution {
    public int[] sortArrayByParity(int[] nums) {
        int odd = 0;
        int even = 1;
        while (even < nums.length) {
            if (nums[odd] % 2 == 0) {
                odd++;
                if (odd >= even) {
                    even = odd + 1;
                }
            } else {
                if (nums[even] % 2 != 0) {
                    even++;
                } else {
                    int swap = nums[even];
                    nums[even] = nums[odd];
                    nums[odd] = swap;
                    odd++;
                    even++;
                }
            }
        }
        return nums;
    }
}