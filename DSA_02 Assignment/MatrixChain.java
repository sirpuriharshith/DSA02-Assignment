public class MatrixChain {
    static int[][] dp, split;

    public static int matrixChainOrder(int[] p) {
        int n = p.length - 1;
        dp = new int[n+1][n+1];
        split = new int[n+1][n+1];

        for (int len = 2; len <= n; len++) {
            for (int i = 1; i <= n - len + 1; i++) {
                int j = i + len - 1;
                dp[i][j] = Integer.MAX_VALUE;
                for (int k = i; k < j; k++) {
                    int cost = dp[i][k] + dp[k+1][j] + p[i-1]*p[k]*p[j];
                    if (cost < dp[i][j]) {
                        dp[i][j] = cost;
                        split[i][j] = k;
                    }
                }
            }
        }
        return dp[1][n];
    }

    public static String buildOrder(int i, int j) {
        if (i == j) return "A" + i;
        int k = split[i][j];
        return "(" + buildOrder(i, k) + " x " + buildOrder(k+1, j) + ")";
    }

    public static void main(String[] args) {
        int[] p = {10, 20, 30, 40, 30}; // matrix dimensions
        int minCost = matrixChainOrder(p);
        System.out.println("Minimum Cost = " + minCost);
        System.out.println("Optimal Order = " + buildOrder(1, p.length-1));
    }
}
