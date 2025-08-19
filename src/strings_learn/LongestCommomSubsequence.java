package strings_learn;

public class LongestCommomSubsequence {

	public static void subs(String s1,String s2) {
		
		int m = s1.length();
		int n = s2.length();
		
		int[][] dp = new int[m+1][n+1];
		
		for(int i=1;i<=m;i++) {
			for(int j=1;j<=n;j++) {
				
				if(s1.charAt(i-1) == s2.charAt(j-1)) {
					
					dp[i][j] = dp[i-1][j-1] + 1;
				}else {
					
					dp[i][j] = Math.max(dp[i-1][j], dp[i][j-1]);
				}
			}
		}
		
		System.out.println(dp[m][n]);
		
		 // Reconstruct the longest repeating subsequence from the dp table
		StringBuilder lcs = new StringBuilder();
        int i = m, j = n;
        while (i > 0 && j > 0) {
            // If characters match, it's part of the LCS
            if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                lcs.append(s1.charAt(i - 1));
                i--;
                j--;
            }
            // If not, move in the direction of the larger value (up or left)
            else if (dp[i - 1][j] > dp[i][j - 1]) {
                i--;
            } else {
                j--;
            }
        }

        // LCS is constructed in reverse order, so reverse it before printing
        System.out.println("LCS: " + lcs.reverse().toString());
    
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		 String s1 = "ABCAB";
	     String s2 = "AECB";
	     
	    subs(s1,s2);
	     
	}

}
