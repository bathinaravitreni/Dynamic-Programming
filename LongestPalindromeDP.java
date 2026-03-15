public class LongestPalindromeDP {
    public static String LongestPalindrome(String s) {
        int n=s.length();
        boolean[][] dp=new boolean[n][n];
        int start=0;
        int maxlength=1;
        for(int i=0;i<n;i++) {
            dp[i][i]=true;
        }
        for(int len=2;len<=n;len++){
            for(int i=0;i<=n-len;i++) {
                int j=i+len-1;
                if(s.charAt(i)==s.charAt(j)) {
                    if(len==2){
                        dp[i][j]=true;
                    }else {
                        dp[i][j]=dp[i+1][j-1];
                    }
                    if(dp[i][j]&&len>maxlength){
                        start=i;
                        maxlength=len;
                    }
                }
            }
        }
        return s.substring(start,start+maxlength);
    }
    public static void main(String[] args) {
        String s="babad";
        System.out.println("Longest Palindromic Substring:"+LongestPalindrome(s));
    }
}