class Solution {
    public int findMaxLength(int[] nums) {
        int ans=0;
        HashMap<Integer,Integer>map=new HashMap<>();
        map.put(0,-1);
        int sum=0;
        int n=nums.length;
        for(int i=0;i<n;i++){
            if(nums[i]==0)sum-=1;
            if(nums[i]==1)sum+=1;
            if(map.containsKey(sum)){
                ans=Math.max(ans,i-map.get(sum));
            }
            else{
                map.put(sum,i);
            }
        }
        return ans;
    }
}