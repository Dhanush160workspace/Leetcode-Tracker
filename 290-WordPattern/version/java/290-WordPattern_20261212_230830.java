// Last updated: 12/12/2026, 11:08:30 PM
1class Solution {
2    public boolean wordPattern(String pattern, String s) {
3        String[] words = s.split("\\s+");
4        
5        if (pattern.length() != words.length) {
6            return false;
7        }
8
9        HashMap<Character, String> map1 = new HashMap<>();
10        HashMap<String, Character> map2 = new HashMap<>();
11
12        for (int i = 0; i < pattern.length(); i++) {
13            char ch = pattern.charAt(i);
14            String word = words[i];
15
16            if (map1.containsKey(ch)) {
17                if (!map1.get(ch).equals(word)) {
18                    return false;
19                }
20            } else {
21                map1.put(ch, word);
22            }
23
24            if (map2.containsKey(word)) {
25                if (map2.get(word) != ch) {
26                    return false;
27                }
28            } else {
29                map2.put(word, ch);
30            }
31        }
32
33        return true;
34    }
35}
36