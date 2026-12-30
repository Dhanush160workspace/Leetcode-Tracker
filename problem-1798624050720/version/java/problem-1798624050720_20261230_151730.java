// Last updated: 12/30/2026, 3:17:30 PM
1class Solution {
2    public int thirdMax(int[] nums) {
3
4        Arrays.sort(nums);
5
6        HashSet<Integer> set = new HashSet<>();
7
8        for (int i = 0; i < nums.length; i++) {
9            set.add(nums[i]);
10        }
11
12        ArrayList<Integer> al = new ArrayList<>(set);
13
14        Collections.sort(al, Collections.reverseOrder());
15
16        if (al.size() >= 3) {
17            return al.get(2);
18        }
19
20        return al.get(0);
21    }
22}