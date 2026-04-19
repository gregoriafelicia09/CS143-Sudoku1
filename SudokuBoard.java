import java.io.*;
import java.util.*;

public class SudokuBoard{
   private char[][] board;
   
   public SudokuBoard(String fileName) {
        board = new char[9][9];
        try {
            Scanner fileScanner = new Scanner(new File(fileName));
            for (int row = 0; row < board.length; row++) {
                String line = fileScanner.nextLine();
                for (int col = 0; col < board[row].length; col++) {
                    char cell = line.charAt(col);
                    if (cell == '.') {
                        board[row][col] = ' ';
                    } else {
                        board[row][col] = cell;
                    }
                }
            }
            fileScanner.close();
        } catch (FileNotFoundException e) {
            System.out.println("Error: File not found.");
        }
    }
    
    public String toString() {
        String horizontal = "+-------+-------+-------+";
        String result = "";
 
        for (int row = 0; row < board.length; row++) {
            if (row % 3 == 0) {
                result += horizontal + "\n";
            }
            for (int col = 0; col < board[row].length; col++) {
                if (col % 3 == 0) {
                    result += "| ";
                }
                result += board[row][col] + " ";
            }
            result += "|\n";
        }
        result += horizontal;
 
        return result;
    }
}

/*
# PROGRAM OUTPUT:
 +-------+-------+-------+
 | 2     | 1   5 |     3 |
 |   5 4 |       | 7 1   |
 |   1   | 2   3 |   8   |
 +-------+-------+-------+
 | 6   2 | 8   7 | 3   4 |
 |       |       |       |
 | 1   5 | 3   9 | 8   6 |
 +-------+-------+-------+
 |   2   | 7   1 |   6   |
 |   8 1 |       | 2 4   |
 | 7     | 4   2 |     1 |
 +-------+-------+-------+
 
*/