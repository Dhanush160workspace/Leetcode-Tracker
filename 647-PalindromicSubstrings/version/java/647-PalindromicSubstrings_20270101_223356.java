// Last updated: 1/1/2027, 10:33:56 PM
1class Solution {
2    public int countSubstrings(String s) {
3        char[] arr = s.toCharArray();
4        int count = 0;
5        count += arr.length;
6        for (int i=0; i<arr.length; i++){
7            for (int j=i+1; j<arr.length; j++){
8                char[] trimmed = Arrays.copyOfRange(arr, i, j+1);
9                if (isPalindrome(trimmed)){
10                    count++;
11                }
12            }
13        }
14        return count;
15    }
16    public boolean isPalindrome(char[] org){
17        int n = org.length-1;
18        for (int i=0; i<(org.length-1/2)-1; i++){
19            if (org[i] == org[n]){
20                n--;
21            } else {
22                return false;
23            }
24        }
25        return true;
26    }
27}