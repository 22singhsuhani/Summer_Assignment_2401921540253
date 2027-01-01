
class Solution {

    public List<TreeNode> generateTrees(int n) {

        List<TreeNode>[][] dp = new ArrayList[n + 2][n + 2];

        // Initialize base cases
        for (int i = 1; i <= n + 1; i++) {
            dp[i][i - 1] = new ArrayList<>();
            dp[i][i - 1].add(null);
        }

        // Build BSTs for increasing range lengths
        for (int len = 1; len <= n; len++) {

            for (int start = 1; start + len - 1 <= n; start++) {

                int end = start + len - 1;

                dp[start][end] = new ArrayList<>();

                // Try every number as root
                for (int root = start; root <= end; root++) {

                    List<TreeNode> left = dp[start][root - 1];
                    List<TreeNode> right = dp[root + 1][end];

                    // Combine left and right subtrees
                    for (TreeNode l : left) {
                        for (TreeNode r : right) {

                            TreeNode node = new TreeNode(root);

                            node.left = l;
                            node.right = r;

                            dp[start][end].add(node);
                        }
                    }
                }
            }
        }

        return dp[1][n];
    }
}