// Last updated: 12/8/2026, 8:59:04 PM
1class Solution {
2    public List<String> summaryRanges(int[] nums) {
3        List<String> arr = new ArrayList<>();
4        int start = 0;
5        for (int i=0; i<nums.length; i++){
6            if (i == nums.length - 1 ||nums[i]+1 != nums[i+1]){
7                if (start == i){
8                    arr.add(String.valueOf(nums[i]));
9                } else {
10                arr.add(nums[start] + "->" + nums[i]);
11                }
12                start = i+1;
13            }
14            
15        }
16        return arr;
17    }
18}