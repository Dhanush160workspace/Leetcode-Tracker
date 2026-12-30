// Last updated: 12/30/2026, 12:26:30 PM
1class Solution {
2    public void nextPermutation(int[] nums) {
3        int ind = -1;
4        int n = nums.length;
5        for (int i=n-2; i>=0; i--){
6            if (nums[i] < nums[i+1]){
7                ind = i;
8                break;
9            }
10        }
11        if (ind == -1){
12            rev(nums, 0, n);
13            return;
14        }
15        for (int i=n-1; i>=ind; i--){
16            if (nums[i] > nums[ind]){
17                int temp = nums[ind];
18                nums[ind] = nums[i];
19                nums[i] = temp;
20                break;
21            }
22        }
23        rev(nums, ind+1, n);
24    }
25    public void rev(int[] arr, int s, int e){
26        int left = s;
27        int right = e-1;
28
29        while (left < right) {
30            int temp = arr[left];
31            arr[left] = arr[right];
32            arr[right] = temp;
33
34            left++;
35            right--;
36        }
37        // int ind = s;
38        // int[] org = new int[arr.length];
39        // int index = 0;
40        // for (int i=0; i<arr.length; i++){
41        //     org[index++] = arr[i];
42        // }
43        // for (int i=e-1; i>=s; i--){
44        //     arr[ind] = org[i];
45        //     ind++;
46        // }
47    }
48}