class Solution {
    public List<String> generateParenthesis(int n) {
        List<String>ans=new ArrayList<>();
        func(0,0,new String(),ans,n);
        return ans;
    }
    public void func(int open,int close,String s,List<String>ans,int n){
        if(close>open || open>n)return ;
        if(open==close && open==n){
            ans.add(s);
            return ;
        }
        func(open+1,close,s+'(',ans,n);
        func(open,close+1,s+')',ans,n);
    }

}