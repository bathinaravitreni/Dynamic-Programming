public class LCS{
    public static int longestCommonSubsequence(String S1,String S2){
        int n=S1.length();
        int m=S2.length();
        int dp[][]=new int[n+1][m+1];
        for (int i=1;i<=n;i++)
        {
            for (int j=1;j<=m;j++){ 
                if(S1.charAt(i-1)==S2.charAt(j-1)){ 
                    dp[i][j]=1+dp[i-1][j-1];
                }else{
                    dp[i][j]=Math.max(dp[i-1][j],dp[i][j-1]);
                }
            }
        }
        return dp[n][m];
    }
    public static void main(String[] args){
        String S1="ABCBDAB";
        String S2="BDCAB";
        int result=longestCommonSubsequence(S1,S2);
        System.out.println("Length of LCS:"+result);
    }
}
