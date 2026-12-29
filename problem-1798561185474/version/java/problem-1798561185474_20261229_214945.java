// Last updated: 12/29/2026, 9:49:45 PM
1class Solution {
2    public boolean checkEqualPartitions(int[] nums, long target) {
3        int n = nums.length;
4
5        for (int mask=0; mask<(1 << n); mask++){
6            long p1 = 1;
7            long p2 = 1;
8            for (int i=0; i<n; i++){
9                if ((mask & (1<<i)) != 0){
10                    p1 = p1 * nums[i];
11                } else {
12                    p2 = p2 * nums[i];
13                }
14            }
15            if (p1==target && p2==target){
16                return true;
17            }
18        }
19
20        return false;
21    }
22}