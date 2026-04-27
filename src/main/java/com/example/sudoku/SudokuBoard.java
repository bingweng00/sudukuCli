package com.example.sudoku;

public class SudokuBoard {
    int[][] grid = {
        {5,3,0,0,7,0,0,0,0},
        {6,0,0,1,9,5,0,0,0},
        {0,9,8,0,0,0,0,6,0},
        {8,0,0,0,6,0,0,0,3},
        {4,0,0,8,0,3,0,0,1},
        {7,0,0,0,2,0,0,0,6},
        {0,6,0,0,0,0,2,8,0},
        {0,0,0,4,1,9,0,0,5},
        {0,0,0,0,8,0,0,7,9}
    };

    int[][] solution = new int[9][9];
    boolean[][] fixed = new boolean[9][9];

    public void init() {
        for(int i=0;i<9;i++)
            for(int j=0;j<9;j++)
                fixed[i][j] = grid[i][j] != 0;
        
        // Generate solution for hints
        for(int i=0;i<9;i++)
            for(int j=0;j<9;j++)
                solution[i][j] = grid[i][j];
        solve(solution);
    }

    public void print() {
        System.out.println("Here is your puzzle:");
        System.out.println("    1 2 3 4 5 6 7 8 9");
        for(int i=0;i<9;i++){
            char r = (char)('A'+i);
            System.out.print("  "+r+" ");
            for(int j=0;j<9;j++){
                System.out.print((grid[i][j]==0?"_":grid[i][j])+" ");
            }
            System.out.println();
        }
        System.out.println();
    }

    public void printCurrent() {
        System.out.println("Current grid:");
        System.out.println("    1 2 3 4 5 6 7 8 9");
        for(int i=0;i<9;i++){
            char r = (char)('A'+i);
            System.out.print("  "+r+" ");
            for(int j=0;j<9;j++){
                System.out.print((grid[i][j]==0?"_":grid[i][j])+" ");
            }
            System.out.println();
        }
        System.out.println();
    }

    public void set(int r, int c, int v) {
        if(r < 0 || r >= 9 || c < 0 || c >= 9) {
            System.out.println("Invalid cell position.");
            return;
        }
        
        if(fixed[r][c]) {
            System.out.println("Invalid move. " + ((char)('A'+r)) + (c+1) + " is pre-filled.");
            return;
        }
        
        if(v < 1 || v > 9) {
            System.out.println("Invalid number. Must be between 1 and 9.");
            return;
        }
        
        grid[r][c] = v;
        System.out.println("Move accepted.");
    }

    public void clear(int r, int c) {
        if(r < 0 || r >= 9 || c < 0 || c >= 9) {
            System.out.println("Invalid cell position.");
            return;
        }
        
        if(fixed[r][c]) {
            System.out.println("Cannot clear a pre-filled cell.");
            return;
        }
        
        grid[r][c] = 0;
        System.out.println("Cell cleared.");
    }

    public void hint() {
        for(int i=0;i<9;i++) {
            for(int j=0;j<9;j++) {
                if(grid[i][j] == 0) {
                    int value = solution[i][j];
                    System.out.println("Hint: Cell " + ((char)('A'+i)) + (j+1) + " = " + value);
                    return;
                }
            }
        }
        System.out.println("No empty cells available for hint.");
    }

    public void check() {
        // Check rows
        for(int i=0;i<9;i++) {
            for(int j=0;j<9;j++) {
                if(grid[i][j] != 0) {
                    for(int k=j+1;k<9;k++) {
                        if(grid[i][k] == grid[i][j]) {
                            System.out.println("Number " + grid[i][j] + " already exists in Row " + ((char)('A'+i)) + ".");
                            return;
                        }
                    }
                }
            }
        }
        
        // Check columns
        for(int j=0;j<9;j++) {
            for(int i=0;i<9;i++) {
                if(grid[i][j] != 0) {
                    for(int k=i+1;k<9;k++) {
                        if(grid[k][j] == grid[i][j]) {
                            System.out.println("Number " + grid[i][j] + " already exists in Column " + (j+1) + ".");
                            return;
                        }
                    }
                }
            }
        }
        
        // Check 3x3 subgrids
        for(int boxRow=0;boxRow<3;boxRow++) {
            for(int boxCol=0;boxCol<3;boxCol++) {
                int[] seen = new int[10];
                for(int i=boxRow*3;i<boxRow*3+3;i++) {
                    for(int j=boxCol*3;j<boxCol*3+3;j++) {
                        if(grid[i][j] != 0) {
                            if(seen[grid[i][j]] > 0) {
                                System.out.println("Number " + grid[i][j] + " already exists in the same 3×3 subgrid.");
                                return;
                            }
                            seen[grid[i][j]]++;
                        }
                    }
                }
            }
        }
        
        System.out.println("No rule violations detected.");
    }

    public boolean isComplete() {
        for(int i=0;i<9;i++) {
            for(int j=0;j<9;j++) {
                if(grid[i][j] == 0) return false;
            }
        }
        return true;
    }

    public boolean isValid() {
        // Check rows
        for(int i=0;i<9;i++) {
            int[] seen = new int[10];
            for(int j=0;j<9;j++) {
                if(grid[i][j] != 0) {
                    if(seen[grid[i][j]] > 0) return false;
                    seen[grid[i][j]]++;
                }
            }
        }
        
        // Check columns
        for(int j=0;j<9;j++) {
            int[] seen = new int[10];
            for(int i=0;i<9;i++) {
                if(grid[i][j] != 0) {
                    if(seen[grid[i][j]] > 0) return false;
                    seen[grid[i][j]]++;
                }
            }
        }
        
        // Check 3x3 subgrids
        for(int boxRow=0;boxRow<3;boxRow++) {
            for(int boxCol=0;boxCol<3;boxCol++) {
                int[] seen = new int[10];
                for(int i=boxRow*3;i<boxRow*3+3;i++) {
                    for(int j=boxCol*3;j<boxCol*3+3;j++) {
                        if(grid[i][j] != 0) {
                            if(seen[grid[i][j]] > 0) return false;
                            seen[grid[i][j]]++;
                        }
                    }
                }
            }
        }
        
        return true;
    }

    private boolean solve(int[][] board) {
        for(int i=0;i<9;i++) {
            for(int j=0;j<9;j++) {
                if(board[i][j] == 0) {
                    for(int num=1;num<=9;num++) {
                        if(isValidPlacement(board, i, j, num)) {
                            board[i][j] = num;
                            if(solve(board)) return true;
                            board[i][j] = 0;
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }

    private boolean isValidPlacement(int[][] board, int row, int col, int num) {
        // Check row
        for(int j=0;j<9;j++) {
            if(board[row][j] == num) return false;
        }
        
        // Check column
        for(int i=0;i<9;i++) {
            if(board[i][col] == num) return false;
        }
        
        // Check 3x3 subgrid
        int boxRow = row - row % 3;
        int boxCol = col - col % 3;
        for(int i=boxRow;i<boxRow+3;i++) {
            for(int j=boxCol;j<boxCol+3;j++) {
                if(board[i][j] == num) return false;
            }
        }
        
        return true;
    }
}
