
class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {
        Set<String> wordSet= new HashSet<>(wordDict);
        int maxLen = 0;
        for (String word : wordDict) {
            maxLen = Math.max(maxLen, word.length());
        }

        int n = s.length();
        // dp[i] is true if s.substring(0, i) can be segmented into dictionary words
        boolean[] dp = new boolean[n + 1];
        dp[0] = true; // Empty string base case

        for (int i = 1; i <= n; i++) {
            // Check backwards up to the maximum word length in the dictionary
            for (int j = i - 1; j >= Math.max(0, i - maxLen); j--) {
                if (dp[j] && wordSet.contains(s.substring(j, i))) {
                    dp[i] = true;
                    break;
                }
            }
        }

        return dp[n];
    }
}
