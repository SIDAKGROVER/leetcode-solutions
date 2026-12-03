class Solution {
    List<List<Integer>>ans;
    public List<List<Integer>> combinationSum3(int k, int n) {
        ans=new ArrayList<>();
        func(k,n,new ArrayList<>(),1);
        return ans;
    }
    public void func(int k,int n,List<Integer>curr,int idx){
        if(n==0 && k==0){
            ans.add(new ArrayList<>(curr));
            return ;
        }
        if(k==0)return ;
        for(int i=idx;i<=9;i++){
            if(i>n)break;
            curr.add(i);
            func(k-1,n-i,curr,i+1);
            curr.remove(curr.size()-1);
        }
    }
}