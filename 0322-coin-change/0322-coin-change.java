class Solution {
    int[][] dp;
    public int coinChange(int[] coins, int amount) {
        int n=coins.length;
        dp=new int[amount+1][n+1];
        for(int[] row:dp){
            Arrays.fill(row,-1);
        }
        int ans=func(coins,amount,n);
        if(ans>=((int)1e9))return -1;
        else return ans;
    }
    int func(int[] nums,int target,int n){
        
        if(target==0)return 0;
        if(n==0)return (int)1e9;
        if(dp[target][n]!=-1)return dp[target][n];
        int take=(int)1e9;
        if(target>=nums[n-1]){
            take=1+func(nums,target-nums[n-1],n);
        }
        int skip=func(nums,target,n-1);
        return dp[target][n]=Math.min(skip,take);
    }
}