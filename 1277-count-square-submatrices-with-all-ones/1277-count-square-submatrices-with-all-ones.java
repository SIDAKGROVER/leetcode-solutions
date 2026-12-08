class Solution {
    int[][] dp;
    public int countSquares(int[][] nums) {
        int n=nums.length;
        int m=nums[0].length;
        dp=new int[n][m];
        for(int[]arr:dp){
            Arrays.fill(arr,-1);
        }
        int count=0;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                count+=func(nums,i,j);
            }
        }
        return count;
    }
    int func(int[][] nums,int i,int j){
        if(i<0 || j<0){
            return 0;
        }
        if(nums[i][j]==0)return 0;
        if(dp[i][j]!=-1)return dp[i][j];
        int up=func(nums,i-1,j);
        int left=func(nums,i,j-1);
        int diagonal=func(nums,i-1,j-1);

         return dp[i][j]=1 + Math.min(up, Math.min(left, diagonal));
    }
}