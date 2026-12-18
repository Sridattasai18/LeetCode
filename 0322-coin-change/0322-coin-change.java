class Solution {
    public int coinChange(int[] coins, int amount) {

        // Number of coin types
        int n = coins.length;

        // Value used to represent an impossible solution
        int MAX = amount + 1;

        // dp[i][j] =
        // minimum coins needed to make amount j
        // using the first i coins
        int dp[][] = new int[n+1][amount+1];

        // Base case:
        // Amount 0 always needs 0 coins
        for(int i=0; i<n+1; i++){
            dp[i][0] = 0;
        }

        // With 0 coins, every positive amount is impossible
        for(int j=0; j<amount+1; j++){
            dp[0][j] = MAX;
        }

        // Build the DP table
        for(int i=1; i<n+1; i++){
            for(int j=1; j<amount+1; j++){

                // If current coin can be used
                if(coins[i-1] <= j){

                    // Option 1:
                    // Take the current coin
                    //
                    // Option 2:
                    // Don't take the current coin
                    dp[i][j] = Math.min(
                        1 + dp[i][j-coins[i-1]],
                        dp[i-1][j]
                    );

                } else {

                    // Current coin is too large,
                    // so we cannot use it
                    dp[i][j] = dp[i-1][j];
                }
            }
        }

        // Answer using all coin types
        int result = dp[n][amount];

        // If impossible, return -1
        if (result >= MAX) {
            return -1;
        } else {
            return result;
        }
    }
}