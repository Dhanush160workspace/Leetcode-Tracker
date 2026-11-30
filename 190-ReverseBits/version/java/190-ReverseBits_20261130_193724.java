// Last updated: 11/30/2026, 7:37:24 PM
1class Solution {
2    public int reverseBits(int n) {
3        int res = 0;
4        for (int i=0; i<32; i++){
5            res = (res << 1) | (n & 1);
6            n = n >>> 1;
7        }  
8        return res;  
9    }
10} 