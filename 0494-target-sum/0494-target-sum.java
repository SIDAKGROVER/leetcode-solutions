// class Solution {
//     int[][] dp;
//     public int findTargetSumWays(int[] nums, int target) {
//         int n=nums.length;
//         dp=new int[2*target+1][n+1];
//         for(int[] row:dp){
//             Arrays.fill(row,-1);
//         }
//         int totalsum=0;
//         for(int i=0;i<n;i++){
//             totalsum+=nums[i];
//         }
//         if (Math.abs(target) > totalsum) return 0;
//         return func(nums,target,0,0);
//     }
//     int func(int[] nums,int target,int sum,int i){
//         if(i==nums.length){
//             if(sum==target)return 1;
//             else return 0;
//         }
//         if(dp[sum][i]!=-1)return dp[sum][i];
//         int plus=func(nums,target,sum+nums[i],i+1);
        
//         int min=func(nums,target,sum-nums[i],i+1);

//         return dp[sum][i]=plus+min;
        
//     }
// }


class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        int n=nums.length;
        
        int totalsum=0;
        for(int i=0;i<n;i++){
            totalsum+=nums[i];
        }
        if (Math.abs(target) > totalsum) return 0;
        return func(nums,target,0,0);
    }
    int func(int[] nums,int target,int sum,int i){
        if(i==nums.length){
            if(sum==target)return 1;
            else return 0;
        }
        
        int plus=func(nums,target,sum+nums[i],i+1);
        
        int min=func(nums,target,sum-nums[i],i+1);

        return plus+min;
        
    }
}