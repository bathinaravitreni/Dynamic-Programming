class Climbing {
    public static int Climb(int n) {
        if(n==1) {
            return n;
        }
        int dp[]=new int[n+1];
        dp[1]=1;
        dp[2]=2;
        for(int i=3;i<=n;i++) {
            dp[i]=dp[i-1]+dp[i-2];
        }
        return dp[n-1];
    }
    public static void main(String args[]) {
        int n=7;
        System.out.println("number of outcomes are:"+Climb(n));
    }
}