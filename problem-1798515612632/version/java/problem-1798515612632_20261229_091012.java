// Last updated: 12/29/2026, 9:10:12 AM
1class Solution {
2    public int removeDuplicates(int[] nums) {
3        int index = 1;
4        for (int i=1; i<nums.length; i++){
5            if (nums[i] != nums[i-1]){
6                nums[index] = nums[i];
7                index++;
8            }
9        }
10        return index;
11    }
12}