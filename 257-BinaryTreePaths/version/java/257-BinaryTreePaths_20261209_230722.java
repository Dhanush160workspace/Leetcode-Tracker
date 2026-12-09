// Last updated: 12/9/2026, 11:07:22 PM
1
2class Solution {
3    public List<String> binaryTreePaths(TreeNode root) {
4        List<String> result = new ArrayList<>();
5        if (root == null){
6            return result;
7        }
8        dfs(root, "", result);
9        return result;
10    }
11    public void dfs(TreeNode node, String str, List<String> result){
12        if (node==null){
13            return;
14        }
15        if (str.isEmpty()){
16            str = str + node.val;
17        } else {
18            str = str + "->" + node.val;
19        }
20        if (node.left == null && node.right == null){
21            result.add(str);
22            return;
23        }
24        dfs(node.left, str, result);
25        dfs(node.right, str, result);
26    }
27}