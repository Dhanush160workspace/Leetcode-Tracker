// Last updated: 1/1/2027, 11:02:37 PM
1class Solution {
2    public int countSubstrings(String s) {
3        int count = 0;
4        for (int i=0; i<s.length(); i++){
5            count += isPalindrome(s, i, i);
6            count += isPalindrome(s, i, i+1);
7        }
8        return count;
9    }
10    public int isPalindrome(String org, int left, int right){
11        int count = 0;
12        while (left>=0 && right<org.length() && org.charAt(left) == org.charAt(right)){
13            count++;
14            left--;
15            right++;
16        }
17        return count;
18    }
19}