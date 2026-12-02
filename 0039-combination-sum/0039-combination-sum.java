class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int k) {
        List<List<Integer>>ans=new ArrayList<>();
        func(nums,k,ans,0,new ArrayList<>());
        return ans;
    }
    public void func(int[] nums,int k,List<List<Integer>>ans,int i,List<Integer>curr){
        if(k==0){
            ans.add(new ArrayList<>(curr));
            return ;
        }
        if(i==nums.length || k<0)return ;

        curr.add(nums[i]);
        func(nums,k-nums[i],ans,i,curr);
        curr.remove(curr.size()-1);
        func(nums,k,ans,i+1,curr);   

    }
}