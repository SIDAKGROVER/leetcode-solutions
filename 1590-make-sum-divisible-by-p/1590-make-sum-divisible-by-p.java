class Solution {
    public int minSubarray(int[] nums, int p) {
        
        int n=nums.length;
        HashMap<Integer,Integer>map=new HashMap<>();
        map.put(0,-1);
        long sum=0;
        for(int num:nums){
            sum=(sum+num);
        }
        int target=(int)(sum%p);
        if(target==0)return 0;
        int currSum=0;
        int ans=n;
        for(int j=0;j<n;j++){
            currSum = (int)((currSum + (long)nums[j])%p);
            int rem = currSum;
            int req=(rem-target+p)%p;
            if(map.containsKey(req)){
                ans=Math.min(ans,j-map.get(req));
            }
            map.put(rem,j);
        }
        if(ans==n)return -1;
        else{
            return ans;
        }
    }
}