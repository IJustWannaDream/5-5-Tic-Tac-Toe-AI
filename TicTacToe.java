//You are supposed to add your comments

import java.util.*;

/*
 * This class simply makes use of the two other classes (Board and Ai player) to set up the game 
 */


public class TicTacToe {


    /*
     * This is the main that will be executed:
     * -It first prommpts the user which player starts first
     * -Depending on his response, the game starts 
     * -First it will either take an input from the user if he starts, or place the computer's move 
     * -After that the AI places it's first move (either starts or after us), Then we enter inside of the game loop where the program takes input of the user, then call repeatedly minmax, play's the ai move, and so on ... untill we reach a win or a lose, or draw
     * -Each iteration is displayed on the terminal, and at the end a message shows the outcome of the game
     */

    public static void main(String[] args) {
        AIplayer AI= new AIplayer(); //Initilize the AIplayer,Board, and default point
        Board b = new Board();
        Point p = new Point(0, 0);
        Random rand = new Random(); //Random generator initilization (for random moves? not used in this code)
        
        b.displayBoard();

        System.out.println("Who makes first move? (1)Computer (2)User: "); //asks the user who makes the first move
        int choice = b.scan.nextInt();

        //If the AI starts:
        if(choice == 1){
            AI.callMinimax(0, 1, b); //best move is calculated using min max
	    for (PointsAndScores pas : AI.rootsChildrenScores) {
	        System.out.println("Point: " + pas.point + " Score: " + pas.score);  //display the best moves and their scores (debugging basically)
	    }
            b.placeAMove(AI.returnBestMove(), 1); //The best move for player 1 is placed
            b.displayBoard();  //display the board
        }
        

        //game loop, running until the actual end of the game
        while (!b.isGameOver()) {
            System.out.println("Your move: line (1 to 5) column (1 to 5)");  //updated prompt for 5x5 grid
            Point userMove = new Point(b.scan.nextInt() - 1, b.scan.nextInt() - 1);  //get user move

            //check that ensures that the chosen move is valid or not
            while (b.getState(userMove) != 0) {
                System.out.println("Invalid move. Make your move again: ");  //prompt for a valid move
                userMove.x = b.scan.nextInt() - 1;  //update x-coordinate
                userMove.y = b.scan.nextInt() - 1;  //update y-coordinate
            }
            b.placeAMove(userMove, 2);  //place user's move on the board
            b.displayBoard();  //display the board

            if (b.isGameOver()) {  //if the game is over after user's turn
                break;
            } 

            AI.callMinimax(0, 1, b);  //if not, call minimax for the AI
            for (PointsAndScores pas : AI.rootsChildrenScores) {
                System.out.println("Point: " + pas.point + " Score: " + pas.score);  //same logic as above for AI turn
            }
            b.placeAMove(AI.returnBestMove(), 1);  //places the best move based on Minimax calculations
            b.displayBoard();  //display the board
        }


        //Prompting a message based on the outcome of a game
        if (b.hasXWon()) {
            System.out.println("Unfortunately, you lost!");
        } else if (b.hasOWon()) {
            System.out.println("You win!");
        } else {
            System.out.println("It's a draw!");
        }
    }    
}