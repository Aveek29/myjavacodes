

import java.util.*;
public class Backtracking3Queen {

    public  static boolean isSafe(int row, int col, char[][] board) {
        
        for(int j=0; j<board.length; j++) {
            if(board[row][j] == 'Q') {
                return false;
            }
        }
       
        
        for (char[] board1 : board) {
            if (board1[col] == 'Q') {
                return false;
            }
        }
       
        
        int r = row;
        for(int c=col; c>=0 && r>=0; c--, r--) {
            if(board[r][c] == 'Q') {
                return false;
            }
        }
       
        
        r = row;
        for(int c=col; c<board.length && r>=0; r--, c++) {
            if(board[r][c] == 'Q') {
                return false;
            }
        }
       
        
        r = row;
        for(int c=col; c>=0 && r<board.length; r++, c--) {
            if(board[r][c] == 'Q') {
                return false;
            }
        }
       
        
        for(int c=col; c<board.length && r<board.length; c++, r++) {
            if(board[r][c] == 'Q') {
                return false;
            }
        }
       
        return true;
    }
   
    public  static void saveBoard(char[][] board, List<List<String>> allBoards) {
        String row ;
        List<String> newBoard = new ArrayList<>();
       
        for (char[] board1 : board) {
            row = "";
            for (int j = 0; j<board[0].length; j++) {
                if (board1[j] == 'Q') {
                    row += 'Q';
                } else {
                    row += '.';
                }
            }
            newBoard.add(row);
        }
       
        allBoards.add(newBoard);
    }
   
    public static  void helper(char[][] board, List<List<String>> allBoards, int col) {
        if(col == board.length) {
            saveBoard(board, allBoards);
            return;
        }
       
        for(int row=0; row<board.length; row++) {
            if(isSafe(row, col, board)) {
                board[row][col] = 'Q';
                helper(board, allBoards, col+1);
                board[row][col] = '.';
            }
        }
    }
   
    public static  List<List<String>> solveNQueens(int n) {
        List<List<String>> allBoards = new ArrayList<>();
        char[][] board = new char[n][n];
       
        helper(board, allBoards, 0);
        return allBoards;
    }
    public static void main(String[] args) {
        try(Scanner sc=new Scanner(System.in)){
            System.out.print("ENTER NUMBER OF QUEENS --->>>> ");
       
        int n=sc.nextInt();
        if(n ==2 || n==3){
            System.out.println("NOT POSSIBLE TO PLACE----> EXCEPTION\n(WORKS FOR ALL NATURAL NUMBERS  EXCEPT @2 and @3)  ");
        }
        else{
            
        List<List<String>> solutions = solveNQueens(n);
        
        
        for (List<String> solution : solutions) {
            for (String row : solution) {
                System.out.println(row);
            }
            System.out.println();
        }
        System.out.println();
        System.out.println("DONE------->>>>>");
     
     }
   
   }
 
 } 

}
 


