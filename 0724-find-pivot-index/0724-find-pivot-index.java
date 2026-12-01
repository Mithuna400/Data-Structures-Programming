class Solution {
    public int pivotIndex(int[] nums) {
        int totalSum = 0;

        for(int i = 1; i < nums.length; i++) {
            nums[i] = nums[i] + nums[i-1];
        }

        totalSum = nums[nums.length-1];

        for(int i = 0; i < nums.length; i++) {
            int leftSum = (i == 0) ? 0 : nums[i-1];
            int rightSum = totalSum - nums[i];

            if(leftSum == rightSum) {
                return i;
            }
        }

        return -1;
    }
}