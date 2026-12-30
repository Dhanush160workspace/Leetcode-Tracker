// Last updated: 12/30/2026, 3:06:49 PM
1class Solution {
2    public int[] intersection(int[] nums1, int[] nums2) {
3        HashSet<Integer> set = new HashSet<>();
4        for (int i=0; i<nums1.length; i++){
5            set.add(nums1[i]);
6        }
7        HashSet<Integer> result = new HashSet<>();
8        for (int i=0; i<nums2.length; i++){
9            if (set.contains(nums2[i])){
10                result.add(nums2[i]);
11            }
12        }
13        int[] arr = new int[result.size()];
14        int index = 0;
15        for (int num: result){
16            arr[index++] = num;
17        }
18        return arr;
19    }
20}