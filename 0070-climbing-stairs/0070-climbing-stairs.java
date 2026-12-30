class Solution {

    int cl(int n,Integer dp[]){
        if(n<=3) return n;
        if(dp[n]!=null) return dp[n];
        return dp[n]=cl(n-1,dp)+cl(n-2,dp);
    }
    public int climbStairs(int n) {
        Integer dp[]=new Integer[n+1];
        return cl(n,dp);
    }
}