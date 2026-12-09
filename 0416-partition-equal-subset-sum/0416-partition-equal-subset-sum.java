class Solution {
    Boolean[][] dp;
    public boolean canPartition(int[] nums) {
       int n=nums.length;
       
       int sum=0;
       for(int i = 0; i < nums.length; i++) {
            sum += nums[i];
        }

        if(sum % 2 != 0) return false;

        int target = sum / 2;
        dp=new Boolean[n+1][target+1];
        
       return func(nums,n,target);
    }
    boolean func(int[] nums,int n,int target){
        
        if(target==0){
            return true;
        }
        if(n==0)return false;
        if(dp[n][target]!=null){
            return dp[n][target];
        }
        boolean not_take=func(nums,n-1,target);
        boolean take=false;
        if(nums[n-1]<=target){
            take=func(nums,n-1,target-nums[n-1]);
        }

        return dp[n][target]=take || not_take;

    }
}