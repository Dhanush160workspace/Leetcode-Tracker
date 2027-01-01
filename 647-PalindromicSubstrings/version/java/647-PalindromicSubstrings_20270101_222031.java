// Last updated: 1/1/2027, 10:20:31 PM
1class Solution {
2    public int countSubstrings(String s) {
3        char[] arr = s.toCharArray();
4        int count = 0;
5        for (int i=0; i<arr.length; i++){
6            for (int j=i; j<arr.length; j++){
7                char[] trimmed = Arrays.copyOfRange(arr, i, j+1);
8                if (isPalindrome(trimmed)){
9                    count++;
10                }
11            }
12        }
13        return count;
14    }
15    public boolean isPalindrome(char[] org){
16        int n = org.length-1;
17        for (int i=0; i<=n; i++){
18            if (org[i] == org[n]){
19                n--;
20            } else {
21                return false;
22            }
23        }
24        return true;
25    }
26}