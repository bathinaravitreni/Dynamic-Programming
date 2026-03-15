class FallingPath {

    public int minFallingPathSum(int[][] matrix) {

        int n = matrix.length;
        int[] dp = matrix[0];   // first row

        for (int i = 1; i < n; i++) {

            int[] temp = new int[n];

            for (int j = 0; j < n; j++) {

                int up = dp[j];

                int left = (j > 0) ? dp[j - 1] : Integer.MAX_VALUE;

                int right = (j < n - 1) ? dp[j + 1] : Integer.MAX_VALUE;

                temp[j] = matrix[i][j] + Math.min(up, Math.min(left, right));
            }

            dp = temp;
        }

        int ans = Integer.MAX_VALUE;

        for (int x : dp) {
            ans = Math.min(ans, x);
        }

        return ans;
    }

    public static void main(String[] args) {

        FallingPath obj = new FallingPath();

        int[][] matrix = {
                {2,1,3},
                {6,5,4},
                {7,8,9}
        };

        int result = obj.minFallingPathSum(matrix);

        System.out.println("Minimum falling Path Sum = " + result);
    }
}