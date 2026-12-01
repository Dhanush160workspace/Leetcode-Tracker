// Last updated: 12/1/2026, 2:02:01 PM
1class Solution {
2    public boolean isIsomorphic(String s, String t) {
3        HashMap<Character, Character> map1 = new HashMap<>();
4        HashMap<Character, Character> map2 = new HashMap<>();
5
6        for (int i=0; i<s.length(); i++){
7            char a = s.charAt(i);
8            char b = t.charAt(i);
9            if (map1.containsKey(a)){
10                if (map1.get(a) != b){
11                    return false;
12                }
13            } else {
14                map1.put(a, b);
15            }
16            if (map2.containsKey(b)){
17                if (map2.get(b) != a){
18                    return false;
19                }
20            } else {
21                map2.put(b, a);
22            }
23        }
24
25        return true;
26    }
27}