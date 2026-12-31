// Last updated: 12/31/2026, 10:18:56 AM
1class Solution {
2    public String longestPalindrome(String s) {
3        String res = "";
4        int n = s.length();
5        for (int i=0; i<n; i++){
6            for (int j=i; j<n; j++){
7                if (isPalindrome(s, i, j)){
8                    if ((j-i+1) > res.length()){
9                        res = s.substring(i, j+1);
10                    }
11                }
12            }
13        }
14        return res;
15    }
16    public boolean isPalindrome(String s,int left,int right){
17        while(left < right){
18            if (s.charAt(left) != s.charAt(right)){
19                return false;
20            }
21            right--;
22            left++;
23        }
24        return true;
25    }
26}