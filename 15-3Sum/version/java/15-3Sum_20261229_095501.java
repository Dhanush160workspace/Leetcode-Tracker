// Last updated: 12/29/2026, 9:55:01 AM
1class Solution {
2    public List<List<Integer>> threeSum(int[] nums) {
3        List<List<Integer>> list = new ArrayList<>();
4        Arrays.sort(nums);
5
6        for (int i=0; i<nums.length-2; i++){
7            if (i>0 && nums[i] == nums[i-1]) continue;
8            int j = i+1;
9            int k = nums.length-1;
10            while (j<k){
11                int sum = nums[i] + nums[j] + nums[k];
12                if (sum == 0){
13                    list.add(Arrays.asList(nums[i], nums[j], nums[k]));
14                    while(j<k && nums[j] == nums[j+1]) j++;
15                    while(j<k && nums[k] == nums[k-1]) k--;
16                    j++;
17                    k--; 
18                }
19                else if (sum > 0){
20                    k--;
21                }
22                else{
23                    j++;
24                }
25            }
26        }
27
28        return list;
29    }
30}