class Solution {
    public boolean isValidSudoku(char[][] board) {
        for(int i=0;i<9;i++){
            HashSet<Character> set = new HashSet<>();
            for(int j=0;j<9;j++){
                char a = board[i][j];
                if(a=='.') continue;
                else if(set.contains(a)){
                      return false;
                }
                set.add(a);
            }
        }
        
        for(int i=0;i<9;i++){
            HashSet<Character> set = new HashSet<>();
            for(int j=0;j<9;j++){
                char a = board[j][i];
                if(a=='.') continue;
                else if(set.contains(a)){
                      return false;
                }
                set.add(a);
            }
        }

        HashSet<Character>[] arr = new HashSet[10];
        for(int i=0;i<10;i++){
            arr[i]=new HashSet<>();
        }
        for(int i=0;i<9;i++){
            for(int j=0;j<9;j++){
                if(board[i][j] == '.'){
                         continue;
                }
                int box=i/3*3+j/3;
                if(!arr[box].add(board[i][j])) return false;
                arr[box].add(board[i][j]);
            }
            
        }
        return true;

    }
}
