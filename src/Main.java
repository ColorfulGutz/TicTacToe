import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        char currentPlayer = 'X';

        Game g = new Game();

        System.out.println(g.isMoveValid(3,3,currentPlayer));

        while(!g.isOver()){
            g.printBoard();
            System.out.println(currentPlayer + ", it's your turn.");
            System.out.println("Enter your row from 0-2");
            int row = input.nextInt();
            System.out.println("Enter your column from 0-2");
            int column = input.nextInt();
            if (g.isMoveValid(row, column, currentPlayer)) {
                g.play(row, column, currentPlayer);
                if (currentPlayer == 'X')
                    currentPlayer = 'O';
                else currentPlayer = 'X';
            }
        }

        g.printBoard();
        if (g.winner() != ' ' && g.isOver()) {
            System.out.println("Congratulations! " + g.winner() + " is the winner!");
        } else {
            System.out.println("There was a draw!");
        }
    }
}