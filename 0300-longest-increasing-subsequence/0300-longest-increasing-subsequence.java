class Solution {
    int[][] dp;
    public int lengthOfLIS(int[] nums) {
        int n=nums.length;
        dp=new int[n+1][n+1];
        for(int[] row:dp){
            Arrays.fill(row,-1);
        }
        return func(nums,0,-1,n);
    }
    int func(int[] nums,int i,int prev,int n){
        if(i==n)return 0;

        if(dp[i][prev+1]!=-1){
            return dp[i][prev+1];
        }
        int take=0;
        if(prev==-1 || nums[prev]<nums[i]){
            take=1+func(nums,i+1,i,n);
        }
        int skip=func(nums,i+1,prev,n);
        return dp[i][prev+1]=Math.max(take,skip);
    }
}