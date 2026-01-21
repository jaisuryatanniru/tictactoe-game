import java.util.Scanner;

public class TicTacToe {

\    static char[][] b = new char[3][3];
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Welcome to Tic Tac Toe!");
        System.out.println("Instructions: Enter row and column (0, 1, or 2) separated by a space.");
        
        boolean playAgain = true;

\        while (playAgain) {
            System.out.print("Enter name for Player 1 (X): ");
            String p1 = sc.next();
            System.out.print("Enter name for Player 2 (O): ");
            String p2 = sc.next();

            System.out.println("\nGame started between " + p1 + " and " + p2);
            
            resetBoard();
            boolean gameOver = false;
            char turn = 'X'; 
            int moves = 0;

            while (!gameOver) {
                printBoard();
                
                String currName = (turn == 'X') ? p1 : p2;
                System.out.println(currName + "'s turn (" + turn + ")");
                
                int r = -1; 
                int c = -1;
                boolean validMove = false;

                while (!validMove) {
                    System.out.print("Enter row and col: ");
                    if (sc.hasNextInt()) {
                        r = sc.nextInt();
                        c = sc.nextInt();

                        if (r >= 0 && r < 3 && c >= 0 && c < 3 && b[r][c] == ' ') {
                            b[r][c] = turn;
                            validMove = true;
                        } else {
                            System.out.println("Invalid move! Try again.");
                        }
                    } else {
                        System.out.println("Please enter numbers only.");
                        sc.next(); 
                    }
                }

                moves++;

                if (checkWin(turn)) {
                    printBoard();
                    System.out.println("Congratulations! " + currName + " wins!");
                    gameOver = true;
                } 
                else if (moves == 9) {
                    printBoard();
                    System.out.println("It's a Draw!");
                    gameOver = true;
                } 
                else {
                    turn = (turn == 'X') ? 'O' : 'X';
                }
            }

            System.out.print("\nDo you want to play again? (y/n): ");
            char resp = sc.next().toLowerCase().charAt(0);
            if (resp != 'y') {
                playAgain = false;
                System.out.println("Thanks for playing!");
            }
        }
    }

    public static void resetBoard() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                b[i][j] = ' ';
            }
        }
    }

    public static void printBoard() {
        System.out.println("\nCurrent Board:");
        System.out.println("    0   1   2");
        System.out.println("  +---+---+---+");
        for (int i = 0; i < 3; i++) {
            System.out.print(i + " |");
            for (int j = 0; j < 3; j++) {
                System.out.print(" " + b[i][j] + " |");
            }
            System.out.println();
            System.out.println("  +---+---+---+");
        }
    }

    public static boolean checkWin(char sym) {
        for (int i = 0; i < 3; i++) {
            if (b[i][0] == sym && b[i][1] == sym && b[i][2] == sym) return true; 
            if (b[0][i] == sym && b[1][i] == sym && b[2][i] == sym) return true; 
        }
        if (b[0][0] == sym && b[1][1] == sym && b[2][2] == sym) return true;
        if (b[0][2] == sym && b[1][1] == sym && b[2][0] == sym) return true;
        
        return false;
    }
}
