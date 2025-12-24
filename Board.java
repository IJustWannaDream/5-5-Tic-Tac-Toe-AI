//You are supposed to add your comments

import java.util.*;

/*this class represents the coordinates of a point in our 5*5 board
 * It allows to initilize points and print them with the toStringMethod
*/
class Point {
    int x, y;

    public Point(int x, int y) {  //contructor helps to initialize the coordinates
        this.x = x;     
        this.y = y;
    }

    @Override
    public String toString() {      //returns a string representation of a point
        return "[" + (x+1) + ", " + (y+1) + "]";
    }
}


/*
 * This class assigns a score to a point, helping the AI decide wether it is a good or bad Choice
 */

class PointsAndScores {     //assigns a score to a point, this will be used inside of AIplayer, in the min max function
                            //the purpose of a point is the "evaluation of a move", and helps to select a best move
                            //in depth explanation in AIplayer
    int score;
    Point point;

    PointsAndScores(int score, Point point) {       //contructor that helps to initialize the object
        this.score = score;
        this.point = point;
    }
}



/*this class represents the coordinates of a point in our 5*5 board
 * -It allows to initilize points and print them with the toStringMethod
 * -Represent a point with it's score (useful for minmax)
 * -Has terminal functions to check who won, or is it a draw
 * -Functions that evaluate the board and return the posible movements, or assign a point to a player
 * -Heuristic function, late used in min max at a certains depth
*/

class Board { 
    List<Point> availablePoints;    //list of available moves on the board
    
    Scanner scan = new Scanner(System.in);  //scanner for user input
    
    int[][] board = new int[5][5];      //this is the 5*5 board, this represents the state space
                                        //where 0 means empty cell, 1 for X, 2 for O


    public Board() {    //Constructor that doesnt need any initialization since the board is already declared 
    }

    public boolean isGameOver() {
        return (hasXWon() || hasOWon() || getAvailablePoints().isEmpty());      //Terminal function, useful to check who one (or a draw if no available moves)
    }

    
    /*helper method that checks if X won
     
    */
        public boolean hasXWon() {
            //check diagonals for 5 in a row
            if ((board[0][0] == board[1][1] && board[0][0] == board[2][2] && board[0][0] == board[3][3] && board[0][0] == board[4][4] && board[0][0] == 1) || 
                (board[0][4] == board[1][3] && board[0][4] == board[2][2] && board[0][4] == board[3][1] && board[0][4] == board[4][0] && board[0][4] == 1)) {     
                return true;  //this checks both diagonals for 5 in a row
            }
            
            //check all rows and columns for 5 in a row
            for (int i = 0; i < 5; ++i) {
                int rowX = 0, colX = 0;  //counters for consecutive X's in rows and columns
                
                for (int j = 0; j < 5; ++j) {
                    //check rows for consecutive X's
                    if (board[i][j] == 1) rowX++;
                    else rowX = 0;  //reset if not X
                    
                    //check columns for consecutive X's
                    if (board[j][i] == 1) colX++;
                    else colX = 0;  //reset if not X
                    
                    //return true if 5 consecutive X's found
                    if (rowX == 5 || colX == 5) return true;
                }
            }
            return false;  //no winning condition met
        }



    /*
    helper method that checks if O won
    */
    public boolean hasOWon() {
        //check diagonals for 5 in a row
        if ((board[0][0] == board[1][1] && board[0][0] == board[2][2] && board[0][0] == board[3][3] && board[0][0] == board[4][4] && board[0][0] == 2) || 
            (board[0][4] == board[1][3] && board[0][4] == board[2][2] && board[0][4] == board[3][1] && board[0][4] == board[4][0] && board[0][4] == 2)) {     
            return true;  //this checks both diagonals for 5 in a row
        }
        
        //check all rows and columns for 5 in a row
        for (int i = 0; i < 5; ++i) {
            int rowO = 0, colO = 0;  //counters for consecutive O's in rows and columns
            
            for (int j = 0; j < 5; ++j) {
                //check rows for consecutive O's
                if (board[i][j] == 2) rowO++;
                else rowO = 0;  //reset if not O
                
                //check columns for consecutive O's
                if (board[j][i] == 2) colO++;
                else colO = 0;  //reset if not O
                
                //return true if 5 consecutive O's found
                if (rowO == 5 || colO == 5) return true;
            }
        }
        return false;  //no winning condition met
    }


    /*
     * Function used to get the AVAILABLE moves from the board, aka the empty spaces assigned to '0'
     */

    public List<Point> getAvailablePoints() {
        availablePoints = new ArrayList<>();
        for (int i = 0; i < 5; ++i) {  //traverse rows of the 5*5 grid
            for (int j = 0; j < 5; ++j) {  //traverse columns of the 5*5 grid
                if (board[i][j] == 0) {
                    availablePoints.add(new Point(i, j));  //by using a nested loop, we traverse the 2d arrays looking for 0 (empty points)
                }
            }
        }
        return availablePoints;  //list of the points is returned
    }
    
    /*
     * Helper function to determine who occupies a specefic point
     */


    public int getState(Point point){
    	return board[point.x][point.y];     //return the state of specefic position
    }

    /*
     * Helper function to assign a point to either X or O
     */

    public void placeAMove(Point point, int player) {
        board[point.x][point.y] = player;           //assign a move to a player (marking a point by 1 or 2)
    }   


    /*
     * Method used to display the board, and print it
     */

    public void displayBoard() {
        System.out.println();
    
        for (int i = 0; i < 5; ++i) {  //traverse rows of the 5*5 grid
            for (int j = 0; j < 5; ++j) {  //traverse columns of the 5*5 grid
                if (board[i][j] == 1)
                    System.out.print("X ");     //if 1 then print X
                else if (board[i][j] == 2)
                    System.out.print("O ");     //if 2 then print O
                else
                    System.out.print(". ");     //if 0 then print .
            }
            System.out.println();  //move to the next line after each row
        }
    }

   /**
 * this function evaluates the board and returns a heuristic score.
 * As you might know, but tree built from min max for a 5*5 grid is very big, so computationaly expensive for a search.
 * A solution to this, is to allow min max to run up to a ceratin depth, then from that depth an above, call this heuristic function
 * The way it works is straightforward
 * it uses an aggressive offensive heuristic that heavily rewards the ai's potential winning moves
 * it checks rows, columns, and both diagonals, and also gives a bonus for controlling the center (controlling the center is the optimal approahc to ensure a win).
 */
public int evaluateBoard() {
    // local lambda function to evaluate a single line.
    //I was about to use a helper method for this, but then wanted to integrate everything withing one function (this doesn't affect the logic, just for clarity)
    // it takes the count of ai marks (countx) and the count of opponent marks (counto) and returns a score.
    
    java.util.function.BiFunction<Integer, Integer, Integer> evaluateLine = (countX, countO) -> {
        // if both players have marks in the line, then the line is blocked.
        if (countX > 0 && countO > 0)
            return 0;           //non beneficial to treat that line: a presence of O means that we cannot use it for a win, so just skip it (return a score that is 0)
        int lineScore = 0;
        // if the line has only ai's marks X (and empty cells), apply offensive weights: no O, then the line is interesting to look at
        if (countO == 0) {
            switch (countX) {
                case 0:
                    lineScore = 0;    // no marks, no bonus
                    break;
                case 1:
                    lineScore = 3;    // one mark gives a small bonus.
                    break;
                case 2:
                    lineScore = 25;   // two marks gives a moderate bonus.
                    break;
                case 3:
                    lineScore = 250;  // three marks gives a high bonus.
                    break;
                case 4:
                    lineScore = 1500; // four marks gives a very high bonus.
                    break;
                case 5:
                    lineScore = 1000; // five marks means a win 
                    break;
            }  
            //This massive increase in the points system  (from 3 to 25 to 250...) is really important: it pushes the ai to play aggressively: instead of trying to block the player only, it tries to win 
        }
        // if the line has only opponent's marks O, apply a penalty.
        else if (countX == 0) {
            switch (countO) {
                case 1:
                    lineScore = -1;   // one opponent mark gives a small penalty.
                    break;
                case 2:
                    lineScore = -8;   // two marks gives a moderate penalty.
                    break;
                case 3:
                    lineScore = -60;  // three marks gives a high penalty.
                    break;
                case 4:
                    lineScore = -400; // four marks gives a very high penalty.
                    break;
                case 5:
                    lineScore = -1000; // five marks means a loss
                    break;
            }
        }
        return lineScore; // return the computed score for this line.


        //So in summary, when the method is called, it checks:
        //FIRST: if the line has both marks: neutral, no penalties
        //SECOND: if the line has ONLY the AI's mark X: good, rewards are based on their number
        //THIRD: if the the line has ONLY the PLAYER's mark O: bad, penalties are based on their number
    };


    //This is the start of the actual evaluation function


    int score = 0;         // initialize the overall board score.
    int winScore = 1000;     // immediate win/loss score.

    // evaluate each row, this helps to count the number of X and O in each line
    for (int i = 0; i < 5; i++) {
        int countX = 0, countO = 0; // reset counts for the current row
        for (int j = 0; j < 5; j++) {
            if (board[i][j] == 1)
                countX++; // increment ai count if cell contains an ai mark.
            else if (board[i][j] == 2)
                countO++; // increment opponent count if cell contains an opponent mark.
        }
        // check for immediate win or loss in this row.
        if (countX == 5)
            return winScore;
        if (countO == 5)
            return -winScore;

        score += evaluateLine.apply(countX, countO);  //Call our helper method, that will evaluate the line based on the number of X and O in that line, and add the score resulted
                                                        //Of course , this is done by iterating through the 5 rows
    }

    // evaluate each column,THE ONLY difference is the traversal, we start iterating through J then I, the rest of the logic remains the same
    for (int j = 0; j < 5; j++) {
        int countX = 0, countO = 0; // reset counts for the current column.
        for (int i = 0; i < 5; i++) {
            if (board[i][j] == 1)
                countX++; // increment ai count in this column.
            else if (board[i][j] == 2)
                countO++; // increment opponent count in this column.
        }
        // check for immediate win or loss in this column.
        if (countX == 5)
            return winScore;
        if (countO == 5)
            return -winScore;
        
        score += evaluateLine.apply(countX, countO);
    }

    // evaluate the main diagonal (top-left to bottom-right), traversal is straightforward: (i,i) represent the coordinates of each point of that diagonal, we just increment i
    {
        int countX = 0, countO = 0; // reset counts for the main diagonal.
        for (int i = 0; i < 5; i++) {
            if (board[i][i] == 1)
                countX++; // count ai mark in the main diagonal
            else if (board[i][i] == 2)
                countO++; // count opponent mark in the main diagonal
        }
        // check for immediate win or loss on the main diagonal
        if (countX == 5)
            return winScore;
        if (countO == 5)
            return -winScore;
        // add the evaluated main diagonal score to the total score
        score += evaluateLine.apply(countX, countO);            //same logic again...
    }

    // evaluate the anti-diagonal (top-right to bottom-left), traversal here depends on the cordinates of points on the anti-diagonal: (i,4-i)
    {
        int countX = 0, countO = 0; // reset counts for the anti-diagonal.
        for (int i = 0; i < 5; i++) {
            if (board[i][4 - i] == 1)
                countX++; // count ai mark in the anti-diagonal.
            else if (board[i][4 - i] == 2)
                countO++; // count opponent mark in the anti-diagonal.
        }
        // check for immediate win or loss on the anti-diagonal.
        if (countX == 5)
            return winScore;
        if (countO == 5)
            return -winScore;
        // add the evaluated anti-diagonal score to the total score.
        score += evaluateLine.apply(countX, countO);
    }

    // add a positional bonus for controlling the center of the board (this encourages optimal moves)
    if (board[2][2] == 1) {
        score += 50; // bonus for ai occupying the center.
    }

    return score; // return the final evaluated board score.
}

    
    

    
}
