class Solution {
    List<List<String>>ans;
    char[][] board;
    public List<List<String>> solveNQueens(int n) {
        ans=new ArrayList<>();
        board=new char[n][n];
        for(char[] row:board){
            Arrays.fill(row,'.');
        }
        func(n,0);
        return ans;

    }

    void func(int n,int row){
        if(row==n){
            List<String>curr=new ArrayList<>();
            for(int i=0;i<n;i++){
                curr.add(new String(board[i]));
            }
            ans.add(curr);
            return ;

        }
        for(int i=0;i<n;i++){
            if(isSafe(row,i,n)){
                board[row][i]='Q';
                func(n,row+1);
                board[row][i]='.';
            }
        }
        
    }

    boolean isSafe(int row,int col,int n){
        for(int i=0;i<n;i++){
            if(board[row][i]=='Q')return false;
        }
        for(int i=0;i<n;i++){
            if(board[i][col]=='Q')return false;
        }
        for(int i=row,j=col;i>=0 && j>=0;i--,j--){
            if(board[i][j]=='Q')return false;
        }
        for(int i=row,j=col;i>=0 && j<n;i--,j++){
            if(board[i][j]=='Q')return false;
        }
        return true;
    }
}