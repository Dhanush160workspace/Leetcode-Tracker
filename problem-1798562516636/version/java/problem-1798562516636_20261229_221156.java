// Last updated: 12/29/2026, 10:11:56 PM
1class Solution {
2    public int maxProduct(int[] nums) {
3        int prev = 0;
4        int now = 0;
5        for (int i=0; i<nums.length; i++){
6            
7            if (nums[i] > now){
8                prev = now;
9                now = nums[i];
10            } else if (nums[i] > prev){
11                prev = nums[i];
12            }
13        }
14        return ((prev-1) * (now-1));
15    }
16}