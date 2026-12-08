class Solution {
    int[][] dp;
    public int minFallingPathSum(int[][] nums) {
        int n=nums.length;
        int m=nums[0].length;
        dp=new int[n][m];
        for(int[] num:dp){
            Arrays.fill(num,Integer.MAX_VALUE);
        }

        int ans=Integer.MAX_VALUE;
        for(int i=0;i<n;i++){
            ans=Math.min(ans,func(0,i,nums,n));
        }
        return ans;
    }
    public int func(int i,int j,int[][] nums,int n){

        if(j<0 || j>=n)return Integer.MAX_VALUE;
        if(i==n-1 )return nums[i][j];
        if(dp[i][j]!=Integer.MAX_VALUE)return dp[i][j];
        int down =func(i+1,j-1,nums,n);
        int left=func(i+1,j,nums,n);
        int right=func(i+1,j+1,nums,n);

        return dp[i][j]=nums[i][j]+Math.min(down,Math.min(left,right));
    }
} 