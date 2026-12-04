class Solution {
    public int[] sortedSquares(int[] nums) {
        int i = 0;
        int j = nums.length-1;
        int[] arr = new int[nums.length];
        int k = nums.length - 1;
        while(i <= j)
        {
            int rightSq = nums[j] * nums[j];
            int leftSq = nums[i] * nums[i];
            if(rightSq > leftSq)
            {
                arr[k] = rightSq;
                j--;
            }
            else
            {
                arr[k] = leftSq;
                i++;
            }
            k--;
        }
        return arr;
    }
}