public class Game {
    private char[][] board;
    private char winner;

    Game() {
        board = new char[3][3];
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                board[i][j] = ' ';
            }

        }
    }
    public char winner(){
        return winner;
    }

    public boolean isOver(){
        //check lines
        for (int i = 0; i < board.length; i++){
            if (board [i][0] != ' ' && board[i][0] == board[i][1] && board[i][0] == board[i][2]){
                winner = board[i][0];
                return true;
            }
        }
        //check columns
        for (int i = 0; i < board.length; i++){
            if (board [0][i] != ' ' && board[0][i] == board[1][i] && board[0][i] == board[2][i]){
                winner = board[0][i];
                return true;
            }
        }
        //check diag
        if (board [0][0] != ' ' && board[0][0] == board[1][1] && board[0][0] == board[2][2]) {
            winner = board[0][0];
;            return true;
        } else if (board [0][2] != ' ' && board[0][2] == board[1][1] && board[0][2] == board[2][0]){
            winner = board[0][2];
            return true;
        }
        //is board not full
        for (int i = 0; i < board.length; i++){
            for (int j = 0; j < board[i].length; j++){
                if (board[i][j] == ' ') return false;
            }
        }
        return false;
    }

    public boolean isMoveValid(int row, int column, char player){
        if (row >= 0 && row <= 2 && column >= 0 && column <= 2 && board[row][column] == ' '){
                return true;
        }
        return false;
    }

    public void play(int row, int column, char player){
        if (board[row][column] == ' ') board[row][column] = player; winner = player;
    }

    public void printBoard() {
        /**
         *     /   /
         * -----------
         *     /   /
         * -----------
         *     /   /
         */
        System.out.println(" " + board[0][0] + " | " + board[0][1] + " | " + board[0][2] + " ");
        System.out.println("-----------");
        System.out.println(" " + board[1][0] + " | " + board[1][1] + " | " + board[1][2] + " ");
        System.out.println("-----------");
        System.out.println(" " + board[2][0] + " | " + board[2][1] + " | " + board[2][2] + " ");
    }
}