import java.util.Scanner;
import java.util.Random;

public class Battleship {
    static Scanner sc = new Scanner(System.in);
    static Random rd = new Random();
    static void showBoard(char[][] board, boolean hide) {
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                if (hide && board[i][j] == 'S')
                    System.out.print("~ ");
                else
                    System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }

    static void placeShips(char[][] board, boolean computer) {
        int ships = 0;
        while (ships < 3) {
            int row;
            int col;
            if (computer) {
                row = rd.nextInt(10);
                col = rd.nextInt(10);
            } else {
                System.out.print("Enter row (0-9): ");
                row = sc.nextInt();
                System.out.print("Enter column (0-9): ");
                col = sc.nextInt();
            }
            if (row >= 0 && row < 10 && col >= 0 && col < 10 && board[row][col] == '~') {
                board[row][col] = 'S';
                ships++;
                if (!computer)
                    System.out.println("Ship placed");
            } else if (!computer) {
                System.out.println("Invalid position");
            }
        }
    }

    static boolean shoot(char[][] board, boolean computer) {
        int row;
        int col;
        while (true) {
            if (computer) {
                do {
                    row = rd.nextInt(10);
                    col = rd.nextInt(10);
                } while (board[row][col] == 'X' ||
                        board[row][col] == 'o');
            } else {
                System.out.print("Enter row: ");
                row = sc.nextInt();
                System.out.print("Enter column: ");
                col = sc.nextInt();
            }
            if (row >= 0 && row < 10 && col >= 0 && col < 10 && board[row][col] != 'X' && board[row][col] != 'o')
                break;
            System.out.println("Invalid shot, try again");
        }
        if (computer)
            System.out.println("Computer shot: row " + row + ", column " + col);
        if (board[row][col] == 'S') {
            board[row][col] = 'X';
            System.out.println("HIT!");
            return true;
        } else {
            board[row][col] = 'o';
            System.out.println("Ouu, you miss");
            return false;
        }
    }

    public static void main(String[] args) {
        char[][] playerBoard = new char[10][10];
        char[][] computerBoard = new char[10][10];
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                playerBoard[i][j] = '~';
                computerBoard[i][j] = '~';
            }
        }
        System.out.println("Start");
        System.out.println("Place your 3 ships:");
        placeShips(playerBoard, false);
        placeShips(computerBoard, true);
        int hits = 0;
        int cphits = 0;
        int shots = 0;
        int cpshots = 0;
        while (hits < 3 && cphits < 3) {
            System.out.println();
            System.out.println("YOUR BOARD:");
            showBoard(playerBoard, false);
            System.out.println();
            System.out.println("COMPUTER BOARD:");
            showBoard(computerBoard, true);
            System.out.println();
            System.out.println("YOUR TURN:");
            if (shoot(computerBoard, false))
                hits++;
            shots++;
            if (hits == 3)
                break;
            System.out.println();
            System.out.println("COMPUTER TURN:");
            if (shoot(playerBoard, true))
                cphits++;
            cpshots++;
        }
        if (hits == 3)
            System.out.println("YOU WIN!!!");
        else
            System.out.println("You lost -_-");
        System.out.println("Your valid shots: " + shots);
        System.out.println("Computer valid shots: " + cpshots);
        System.out.println("Your ships left: " + (3 - cphits));
        System.out.println("Computer ships left: " + (3 - hits));
    }
}
