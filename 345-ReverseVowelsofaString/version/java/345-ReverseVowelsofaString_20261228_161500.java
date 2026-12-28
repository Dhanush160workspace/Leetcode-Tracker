// Last updated: 12/28/2026, 4:15:00 PM
1class Solution {
2    public String reverseVowels(String s) {
3        char[] arr = s.toCharArray();
4        int left = 0;
5        int right =s.length() -1;
6        while(left < right){
7            while(left<right &&!vowel(arr[left])){
8                left++;
9            }
10            while(left<right &&!vowel(arr[right])){
11                right--;
12            }
13            char temp = arr[left];
14            arr[left] = arr[right];
15            arr[right] = temp;
16            left++;
17            right--;
18            
19        }
20        return new String(arr);
21    }
22    public boolean vowel(char a){
23        return "aeiouAEIOU".indexOf(a) != -1;
24    }
25}