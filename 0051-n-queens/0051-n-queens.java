class Solution {
    List<List<String>>ans;
    char[][] board;
    public List<List<String>> solveNQueens(int n) {
        ans=new ArrayList<>();
        board=new char[n][n];
        for(int i=0;i<n;i++){
            Arrays.fill(board[i],'.');
        }
        func(0,n);
        return ans;
    }

    public void func(int row,int n){
        if(row==n){
            List<String>curr=new ArrayList<>();
            for(int i=0;i<n;i++){
                curr.add(new String(board[i]));
            }
            ans.add(curr);
            return ;
        }
        for(int j=0;j<n;j++){
            if(isSafe(row,j,n)){
                board[row][j]='Q';
                func(row+1,n);
                board[row][j]='.';
            }   
        }
    }
    public boolean isSafe(int row,int col,int n){
        //hori
        for(int i=0;i<n;i++){
            if(board[row][i]=='Q')return false;
        }
        //vertical
        for(int i=0;i<n;i++){
            if(board[i][col]=='Q')return false;
        }

        //left diagonal
        for(int i=row,j=col;i>=0 && j>=0;i--,j--){
            if(board[i][j]=='Q')return false;
        }
        //right diagonal
        for(int i=row,j=col;i>=0 && j<n;i--,j++){
            if(board[i][j]=='Q')return false;
        }
        return true;
    }
}