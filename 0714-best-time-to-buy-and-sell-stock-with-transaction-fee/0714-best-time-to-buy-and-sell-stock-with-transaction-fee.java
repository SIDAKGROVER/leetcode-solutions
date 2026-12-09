class Solution {
    int[][]dp;
    int fee;
    public int maxProfit(int[] nums,int fees) {
        int n=nums.length;
        fee=fees;
        dp=new int[n][2];
        for(int[] arr:dp){
            Arrays.fill(arr,-1);
        }
        return func(nums,0,n,1);
    }
    int func(int[] nums,int day,int n,int buy){
        
        if(day==n )return 0;

        int profit=0;
        if(dp[day][buy]!=-1){
            return dp[day][buy];
        }
        if(buy==1){
            int take=func(nums,day+1,n,0) -nums[day];
            int not_take=func(nums,day+1,n,1);
            profit=Math.max(take,not_take);
            
            
        }
        else{
            int sell=func(nums,day+1,n,1)+nums[day]-fee;
            int not_sell=func(nums,day+1,n,0);
            profit=Math.max(sell,not_sell);
            
        }
        return dp[day][buy]= profit;
    }
}