class Solution {
    int postIndex;
    unordered_map<int, int> mp;

public:
    TreeNode* buildTree(vector<int>& inorder, vector<int>& postorder) {

        postIndex = postorder.size() - 1;

        for (int i = 0; i < inorder.size(); i++) {
            mp[inorder[i]] = i;
        }

        return build(inorder, postorder, 0, inorder.size() - 1);
    }

    TreeNode* build(vector<int>& inorder, vector<int>& postorder,
                    int left, int right) {

        if (left > right)
            return NULL;

        int rootVal = postorder[postIndex--];

        TreeNode* root = new TreeNode(rootVal);

        int mid = mp[rootVal];

        root->right = build(inorder, postorder, mid + 1, right);

        root->left = build(inorder, postorder, left, mid - 1);

        return root;
    }
};