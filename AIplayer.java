//You are supposed to add your comments

import java.util.*;

/*
This is the class that implements the minmax algorithm
*/
class AIplayer { 
    List<Point> availablePoints;        //List of available moves on the board
    List<PointsAndScores> rootsChildrenScores;      //List of available moves and their scores
                                                    //This variable has this name, because minmax builds a game tree where the root represent the current situation, and the children the possible furture states after the ai make a move
    Board b = new Board();      //Creating a new empty board
    
    public AIplayer() { //Constructor
    }
    
    /*
    Method that helps to determine the best move to take, the one with the highest score 
    */
    public Point returnBestMove() {
        int MAX = -100000;      //initialize our variables
        int best = -1;

        for (int i = 0; i < rootsChildrenScores.size(); ++i) { 
            if (MAX < rootsChildrenScores.get(i).score) {   //If a score of a point (from the available moves) is greater than the max
                MAX = rootsChildrenScores.get(i).score;     //Then the max will be that point's score (update it)
                best = i;   //and best stores the index of that best move
            }
        }
        return rootsChildrenScores.get(best).point;     //using the index "best", we can retrieve the points of the best move and return it
    }


    /*
    Method used to return the minimum of a given list (in our case, this is used to minimize the player's decision)
     * 
    */
    public int returnMin(List<Integer> list) {
        int min = Integer.MAX_VALUE;
        int index = -1;
        
        for (int i = 0; i < list.size(); ++i) {
            if (list.get(i) < min) {
                min = list.get(i);
                index = i;
            }
        }
        return list.get(index);
    }

    /*
    Method used to return the maximum of a given list (in our case, this is used to maximize the player's decision)
    */
    public int returnMax(List<Integer> list) {
        int max = Integer.MIN_VALUE;
        int index = -1;
        
        for (int i = 0; i < list.size(); ++i) {
            if (list.get(i) > max) {
                max = list.get(i);
                index = i;
            }
        }
        return list.get(index);
    }
    
    /*
    This will be used to trigger the minmax function, and initilize the empty list, where dpeth will start at 0, and specify who's turn and which board we are dealing with 
    */
    public void callMinimax(int depth, int turn, Board b) {
        rootsChildrenScores = new ArrayList<>(); // Reset scores before searching (this needs to be empty between each call of MinMax)
        minimax(depth, turn, b, Integer.MIN_VALUE, Integer.MAX_VALUE); // Start Minimax with Alpha-Beta values initilize to plus and minus infinite (this has been added)
    }
    
    
    /*this is the Minmax algorithm implementation that will recursively evaluate the board states to determine the best move
    this also adds alpha beta (which is fairly straightforward to implement and understand
    -It also now makes use  of our heuristic function "evaluateBoard()" when reaching at certain depth

    VERY IMPORTANT NOTE: the version below is a good trade off between precision and speed, however, if you want to speed it up reduce the depth level (set to 7) that calls the heuristic function
    -I will point the line below, however keep in mind that going below 6 really reduces the precision of the algorithm, and invertly going above 8 in depth will really slow your program
    */

    public int minimax(int depth, int turn, Board b, int alpha, int beta) {  //first we add alpha beta as parameters
        if (b.hasXWon()) return 1000-depth;  //check if player 1 has one 
        if (b.hasOWon()) return -1000+depth;  //check if player 2 has won

        List<Point> pointsAvailable = b.getAvailablePoints();  //using our board, we initialize and get the list of empty points (possible moves)
        if (pointsAvailable.isEmpty()) return 0;  //no moves left = draw

        //use heuristic if depth is too large
        //Maximum depth would be 25 (since the grid has 25 positions) , so choosing 7 seems to be a good option
        if (depth >= 7) return b.evaluateBoard();  //evaluate non-endgame state                                                 <-----This is the line to modifu (the number "7" in the condition)

        List<Integer> scores = new ArrayList<>();  //array list that will store the score of each possible move

        //for EACH available move
        for (int i = 0; i < pointsAvailable.size(); ++i) {
            Point point = pointsAvailable.get(i);  //get the CURRENT move that is being tested

            //turn 1, ai turn's (maximizes the choices)
            if (turn == 1) { 
                b.placeAMove(point, 1);  //places a move in point (i)
                int currentScore = minimax(depth + 1, 2, b, alpha, beta);  //recursive call to the MIN part of minimax (we call MIN by specifying the turn of the player which is equal to 2)
                scores.add(currentScore);  //store the score from the recursive call

                if (depth == 0) 
                    rootsChildrenScores.add(new PointsAndScores(currentScore, point));  //AT depth 0, store the scores of all possible AI moves
                                                                                    //note however that we only need to store the scores of the AI choices

                alpha = Math.max(alpha, currentScore);  //update alpha (best choice for AI), as viewed in the lecture

            } else if (turn == 2) {  //player's move (minimize the choices)
                b.placeAMove(point, 2);  //player places his move
                int currentScore = minimax(depth + 1, 1, b, alpha, beta);  //call the MAX part of minimax (By specifying the turn of the AI)
                scores.add(currentScore);  //store the score from the recursive call

                beta = Math.min(beta, currentScore);  //update beta (best choice for the player), as well 
            }

            b.placeAMove(point, 0);  //undo the moves (backtracking), universal pruning condition (this is the same pruning logic for both alpha and beta)

            if (beta <= alpha) break;  //alpha-beta pruning condition (prune unnecessary branches)
        }

        return turn == 1 ? returnMax(scores) : returnMin(scores);  //depending on who's turn, we return the maximum or minimum score of a move (best move for a player)
                                                                //this basically represents how we get the backed-up values
    }

    
   
}
