
// find the minimum number of operations in matrix multiplication
// time complexity= o(n^3)  // memoization
// space complexity -O(n^2)+O(n)
import java.util.Arrays;

class MatrixMul {
  static int d(int arr[], int i, int j, int[][] dp) {
    if (i == j)
      return 0;
    int min = Integer.MAX_VALUE;
    if (dp[i][j] != -1)
      return dp[i][j];
    for (int k = i; k < j; k++) {
      int steps = arr[i - 1] * arr[k] * arr[j] + d(arr, i, k, dp) + d(arr, k + 1, j, dp);
      min = Math.min(min, steps);
    }

    return dp[i][j] = min;
  }

  public static void main(String[] args) {
    int arr[] = { 10, 20, 30, 40, 40 };
    int n = arr.length;
    int dp[][] = new int[n][n];
    for (int[] k : dp) {
      Arrays.fill(k, -1);
    }
    System.out.println(d(arr, 1, n - 1, dp));
  }
}