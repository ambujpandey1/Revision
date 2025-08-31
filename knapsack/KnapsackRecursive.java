public class KnapsackRecursive {

  // Recursive function to solve 0/1 Knapsack
  public static int knapSack(int capacity, int[] weights, int[] values, int n,int[][] dp) {
    // Base Case: No items left or capacity is 0
    if (n == 0 || capacity == 0) {
      return 0;
    }

   if(dp[n][capacity]!=-1) return dp[n][capacity];


    if (weights[n - 1] > capacity) {
      dp[n][capacity]= knapSack(capacity, weights, values, n - 1,dp);
    } else {
      // Two choices: include or exclude the nth item
      int includeItem = values[n - 1] + knapSack(capacity - weights[n - 1], weights, values, n - 1,dp);
      int excludeItem = knapSack(capacity, weights, values, n - 1,dp);

      // Return the maximum of two choices
    dp[n][capacity]= Math.max(includeItem, excludeItem);
    }
    return dp[n][capacity];
  }

  public static void main(String[] args) {
    int[] values = { 60, 100, 120 }; // values of items
    int[] weights = { 10, 20, 30 }; // weights of items
    int capacity = 50; // Knapsack capacity
    int n = values.length;

    // for memoization
    int[][] dp=new int[n+1][capacity+1];
    for(int i=0;i<=n;i++){
      for(int j=0;j<=capacity;j++){
        dp[i][j]=-1;
      }
    }

    int maxProfit = knapSack(capacity, weights, values, n,dp);
    System.out.println("Maximum value in Knapsack = " + maxProfit);
  }
}
