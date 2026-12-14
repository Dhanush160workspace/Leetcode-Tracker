// Last updated: 12/14/2026, 10:24:05 PM
1
2class NumArray {
3
4    int[] arr;
5
6    public NumArray(int[] nums) {
7        arr = nums;
8    }
9
10    public int sumRange(int left, int right) {
11
12        int sum = 0;
13
14        for (int i = left; i <= right; i++) {
15            sum += arr[i];
16        }
17
18        return sum;
19    }
20}
21