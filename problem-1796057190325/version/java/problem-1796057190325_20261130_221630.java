// Last updated: 11/30/2026, 10:16:30 PM
1class Solution {
2    public boolean isIsomorphic(String s, String t) {
3        HashMap<Character, Character> map1 = new HashMap<>();
4        HashMap<Character, Character> map2 = new HashMap<>();
5        for (int i=0; i<s.length(); i++){
6            char a = s.charAt(i);
7            char b = t.charAt(i);
8            if (map1.containsKey(a)){
9                if (map1.get(a) != b){
10                    return false;
11                }
12            } else {
13                map1.put(a, b);
14            }
15            if (map2.containsKey(b)){
16                if (map2.get(b) != a){
17                    return false;
18                }
19            } else {
20                map2.put(b, a);
21            }
22        }
23        return true;
24    }
25}