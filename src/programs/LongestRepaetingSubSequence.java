package programs;

public class LongestRepaetingSubSequence {

	public static String findLRS(String str) {
        int n = str.length();

        // Create and initialize the DP table
        int[][] dp = new int[n + 1][n + 1];

        // Build the dp array from bottom up
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
            	
                // If characters match and the indices are not the same
            	 if (str.charAt(i - 1) == str.charAt(j - 1) && i != j) {
                    dp[i][j] = dp[i - 1][j - 1] + 1;
                } else {
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                }
            }
        }

     // Reconstruct the longest repeating subsequence from the dp table
        int i = n, j = n;
        StringBuilder lrs = new StringBuilder();

        // Trace back from dp[n][n] to find the actual subsequence
        while (i > 0 && j > 0) {
            // If characters match and are not on the same index
            if (str.charAt(i - 1) == str.charAt(j - 1) && i != j) {
                lrs.append(str.charAt(i - 1)); // Add character to result
                i--;
                j--;
            } else if (dp[i - 1][j] > dp[i][j - 1]) {
                i--;
            } else {
                j--;
            }
        }

        // The subsequence is built backwards, so reverse it before returning
        return lrs.reverse().toString();
    }

   
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		  String str = "AABEBECDDK";
	        String lrs = findLRS(str);
	        System.out.println("Length of Longest Repeating Subsequence: " + lrs.length());
	        System.out.println("Longest Repeating Subsequence: " + lrs);
	}

}
