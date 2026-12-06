class Solution {
    int n;
    int[] dp;
    int func(int[] nums,int i){
        if(i>=n)return 0;
        if(dp[i]!=-1)return dp[i];
        
        int pick=nums[i]+func(nums,i+2);
        int not_pick=func(nums,i+1);

        return dp[i]=Math.max(pick,not_pick);
    }
    public int rob(int[] nums) {
       n=nums.length;
       dp=new int[n+1];
       Arrays.fill(dp,-1);
        return func(nums,0);
    }
}