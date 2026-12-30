class Solution {

    int fibo(int n,Integer dp[]){
        if(n<=1) return n;
        if(dp[n]!=null) return dp[n];
        return dp[n]=fibo(n-1,dp)+fibo(n-2,dp);
    }
    public int fib(int n) {
        Integer dp[]=new Integer[n+1];
        return fibo(n,dp);
    }
}