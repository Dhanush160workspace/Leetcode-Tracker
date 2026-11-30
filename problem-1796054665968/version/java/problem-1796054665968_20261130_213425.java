// Last updated: 11/30/2026, 9:34:25 PM
1class Solution {
2    public int hammingWeight(int n) {
3        int count = 0;
4        for (int i=0; i<32; i++){
5            if ((n&1)==1){
6                count++;
7            }
8            n = n >>> 1; 
9        }
10        return count;
11    }
12}