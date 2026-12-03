class Solution {
    List<String>ans;
    HashMap<Character,String>map;
    public List<String> letterCombinations(String s) {
        ans=new ArrayList<>();
        map=new HashMap<>();
        if (s.length() == 0) return ans;

        map.put('2', "abc");
        map.put('3', "def");
        map.put('4', "ghi");
        map.put('5', "jkl");
        map.put('6', "mno");
        map.put('7', "pqrs");
        map.put('8', "tuv");
        map.put('9', "wxyz");

        func(s, 0, "");
        return ans;
    }
    public void func(String s,int idx,String temp){
        if(idx==s.length()){
            ans.add(temp);
            return ;
        }
        char ch=s.charAt(idx);
        String str=map.get(ch);
        for(int i=0;i<str.length();i++){
            func(s, idx + 1, temp + str.charAt(i));
        }

    }
}