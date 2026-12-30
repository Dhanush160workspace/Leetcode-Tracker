// Last updated: 12/30/2026, 6:52:41 PM
1class Solution {
2    public void sortColors(int[] nums) {
3        int[] count = new int[3];
4        for (int num:nums){
5            if (num == 0){
6                count[0] = count[0] + 1;
7            } else if (num == 1){
8                count[1] = count[1] + 1;
9            } else {
10                count[2] = count[2] + 1;
11            }
12        }
13        int index = 0;
14        for (int i=0; i<count[0]; i++){
15            nums[index++] = 0;
16        }
17        for (int i=0; i<count[1]; i++){
18            nums[index++] = 1;
19        }
20        for (int i=0; i<count[2]; i++){
21            nums[index++] = 2;
22        }
23    }
24}