// Last updated: 12/29/2026, 2:50:12 PM
1class Solution {
2    public int[] plusOne(int[] arr) {
3        for (int i=arr.length-1; i>=0; i--){
4            if (arr[i] < 9){
5                arr[i]++;
6                return arr;
7            }
8            arr[i] = 0;
9        }
10        int[] NEW = new int[arr.length+1];
11        NEW[0] = 1;
12        return NEW;
13    }
14}