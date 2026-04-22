public class Main{

    static char[][] board = new char[3][3];

    public static void main(String[] args) {
        initializeBoard();
        printBoard();
    }


    static void initializeBoard() {
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                board[row][col] = '-';
            }
        }
    }


    static void printBoard() {
        System.out.println("-------------"); // Top border
        for (int row = 0; row < 3; row++) {
            System.out.print("| "); // Left border for each row
            for (int col = 0; col < 3; col++) {
                System.out.print(board[row][col] + " | ");
            }
            System.out.println(); // Move to next line after printing a row
            System.out.println("-------------"); // Separator line
        }
    }
}
