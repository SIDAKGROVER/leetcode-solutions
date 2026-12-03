class Solution {
    int n;
    List<List<String>>ans;
    public List<List<String>> partition(String s) {
        ans=new ArrayList<>();
        n=s.length();
        func(s,0,new ArrayList<>());
        return ans;
    }
    public void func(String s,int idx,List<String>curr){
        if(idx==n){
            ans.add(new ArrayList<>(curr));
            return ;
        }
        for(int i=idx;i<n;i++){
            if(palindrome(s,idx,i)){
                curr.add(s.substring(idx,i+1));
                func(s,i+1,curr);
                curr.remove(curr.size()-1);
            }
        }
    }
    public boolean palindrome(String s,int left,int right){
        while(left<right){
            if(s.charAt(left)!=s.charAt(right))return false;
            left++;
            right--;
        }
        return true;
    }
}