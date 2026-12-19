class Solution {
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> ans = new ArrayList<>();
        char[][] board = new char[n][n];
        for(int i = 0; i < n; i++){
            Arrays.fill(board[i], '.');
        }
        solve(0, ans, board, n);
        return ans;
    }
    public int isSafe(char[][] board, int row, int col, int n){
        for(int j = 0; j < col; j++){
            if(board[row][j] == 'Q') return 0;
        }
        for(int i = row, j = col; i >= 0 && j >= 0; i--, j--){
            if(board[i][j] == 'Q') return 0;
        }
        for(int i = row, j = col; i < n && j >= 0; i++, j--){
            if(board[i][j] == 'Q') return 0;
        }
        return 1;
    }
    public void solve(int col, List<List<String>> ans, char[][] board, int n){
        if(col == n){
            List<String> temp = new ArrayList<>();
            for(int i = 0; i < n; i++){
                StringBuilder sb = new StringBuilder();
                for(int j = 0; j < n; j++){
                    sb.append(board[i][j]);
                }
                temp.add(sb.toString());
            }
            ans.add(temp);
            return;
        }
        for(int row = 0; row < n; row++){
            if(isSafe(board, row, col, n) == 1){
                board[row][col] = 'Q';
                solve(col + 1, ans, board, n);
                board[row][col] = '.';
            }
        }
    }
}