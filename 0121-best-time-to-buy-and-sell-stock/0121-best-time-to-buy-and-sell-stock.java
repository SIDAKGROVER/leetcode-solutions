class Solution {
    int n;
    int[][] dp;
    public int maxProfit(int[] nums) {
         n=nums.length;
        dp=new int[n][2];
        for(int[] arr:dp){
            Arrays.fill(arr,-1);
        }
        int buy=1;
        return func(nums,0,buy);
    }
    int func(int[] nums,int i,int buy){
        if(i>=n)return 0;
        if(dp[i][buy]!=-1)return dp[i][buy];
        int profit=0;
        if(buy==1){
            int take=func(nums,i+1,0)-nums[i];
            int not_take=func(nums,i+1,1);

            profit=Math.max(take,not_take);
        }
        else{
            int sell=nums[i];
            int not_sell=func(nums,i+1,0);

            profit=Math.max(sell,not_sell);
        }
        return dp[i][buy]=profit;
    }
}