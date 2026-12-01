// Last updated: 12/1/2026, 8:42:36 PM
1class Solution {
2    public TreeNode invertTree(TreeNode root) {
3        if (root == null){
4            return null;
5        }
6        TreeNode temp = root.left;
7        root.left = root.right;
8        root.right = temp;
9
10        invertTree(root.left);
11        invertTree(root.right);
12
13        return root;
14    }
15}