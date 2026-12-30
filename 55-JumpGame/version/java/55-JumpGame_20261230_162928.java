// Last updated: 12/30/2026, 4:29:28 PM
1class Solution {
2    public boolean canJump(int[] nums) {
3        int maxIndex = 0;
4        for (int i=0; i<nums.length; i++){
5            if (i > maxIndex){
6                return false;
7            }
8            maxIndex = Math.max(maxIndex, i+nums[i]);
9        }
10        return true;
11    }
12}