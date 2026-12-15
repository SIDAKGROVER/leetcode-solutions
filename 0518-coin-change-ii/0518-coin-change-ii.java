class Solution {
    int[][] dp;
    public int change(int amount, int[] coins) {
        int n=coins.length;
        dp=new int[301][amount+1];
        for(int[] row:dp){
            Arrays.fill(row,-1);
        }
        return func(coins,amount,n,0);
    }
    int func(int[] nums,int k,int n,int i){
        if(n==i)return 0;
        if(k==0)return 1;
        int take=0;
        if(dp[i][k]!=-1)return dp[i][k];
        if(k>=nums[i]){
            take=func(nums,k-nums[i],n,i);
        }
        int skip=func(nums,k,n,i+1);
        return dp[i][k]=take+skip;
    }
}