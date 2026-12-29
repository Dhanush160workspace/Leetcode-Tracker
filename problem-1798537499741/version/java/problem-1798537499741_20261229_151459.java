// Last updated: 12/29/2026, 3:14:59 PM
1class Solution {
2    public int removeElement(int[] nums, int val) {
3        int count = 0;
4        for (int num: nums){
5            if (num != val){
6                nums[count] = num;
7                count++;
8            }
9        }
10        return count;
11    }
12}