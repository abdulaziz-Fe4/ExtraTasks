import java.util.Scanner;

public class MazeExplorer {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int[][] maze = {
                {1,1,1,1,1},
                {1,0,0,0,1},
                {1,0,1,0,1},
                {1,0,0,2,1},
                {1,1,1,1,1}
        };
        int x = 1;
        int y = 1;
        int moves = 0;

        while(true) {
            for(int i = 0; i < maze.length; i++){
                for(int a = 0; a < maze[i].length; a++){
                    if(i == x && a == y){
                        System.out.print("P ");
                    }
                    else {
                        if(maze[i][a] == 1){
                            System.out.print("# ");
                        }
                        else if(maze[i][a] == 0){
                            System.out.print(". ");
                        }
                        else {
                            System.out.print("E ");
                        }
                    }
                }
                System.out.println();

            }
            System.out.print("Choose Side: ");
            char move = sc.next().charAt(0);
            if (move == 'W' || move == 'w') {
                if (x > 0 && maze[x - 1][y] != 1) {
                    x--;
                    moves++;
                }
                else {
                    System.out.println("You cant move there");
                }
            } else if (move == 'A' || move == 'a') {
                if (y > 0 && maze[x][y - 1] != 1) {
                    y--;
                    moves++;
                }
                else {
                    System.out.println("You cant move there");
                }
            } else if (move == 'S' || move == 's') {
                if (x < maze.length - 1 && maze[x + 1][y] != 1) {
                    x++;
                    moves++;
                }
                else {
                    System.out.println("You cant move there");
                }
            } else if (move == 'D' || move == 'd') {
                if (y < maze[x].length - 1 && maze[x][y + 1] != 1) {
                    y++;
                    moves++;
                }
                else {
                    System.out.println("You cant move there");
                }

            }
            else if(move == 'Q' || move == 'q') {
                System.out.println("You finish the game");
                break;
            } else {
                System.out.print("Invalid enter");

            }
            if(maze[x][y] == 2){
                System.out.println("WIN!!!");
                System.out.println("Moves: " + moves);
                break;
            }
        }
    }
}