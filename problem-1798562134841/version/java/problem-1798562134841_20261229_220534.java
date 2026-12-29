// Last updated: 12/29/2026, 10:05:34 PM
1class Solution {
2    public int maxProduct(int[] nums) {
3        Arrays.sort(nums);
4        int n = nums.length-1;
5        return ((nums[n]-1) * (nums[n-1]-1));
6    }
7}