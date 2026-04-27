package com.example.sudoku;

import java.util.Scanner;

public class Game {
    private SudokuBoard board = new SudokuBoard();

    public void start() {
        Scanner sc = new Scanner(System.in);
        board.init();
        System.out.println("Welcome to Sudoku!\n");
        board.print();
        
        boolean gameRunning = true;
        
        while (gameRunning) {
            System.out.print("Enter command (e.g., A3 4, C5 clear, hint, check, quit): ");
            String input = sc.nextLine().trim();

            if (input.isEmpty()) {
                continue;
            }

            if (input.equalsIgnoreCase("quit")) {
                System.out.println("Thanks for playing!");
                break;
            }
            
            if (input.equalsIgnoreCase("hint")) {
                board.hint();
                System.out.println();
                continue;
            }
            
            if (input.equalsIgnoreCase("check")) {
                board.check();
                System.out.println();
                continue;
            }

            // Parse cell and value input
            try {
                String[] parts = input.split(" ");
                
                if (parts.length < 2) {
                    System.out.println("Invalid input format. Use: A3 4 or A3 clear");
                    continue;
                }

                String cellStr = parts[0];
                String actionStr = parts[1];

                // Parse cell coordinates
                if (cellStr.length() < 2) {
                    System.out.println("Invalid cell format. Use: A3, B5, etc.");
                    continue;
                }

                char rowChar = cellStr.charAt(0);
                String colStr = cellStr.substring(1);

                int row = rowChar - 'A';
                int col = Integer.parseInt(colStr) - 1;

                if (row < 0 || row >= 9 || col < 0 || col >= 9) {
                    System.out.println("Invalid cell position.");
                    continue;
                }

                // Handle clear command
                if (actionStr.equalsIgnoreCase("clear")) {
                    board.clear(row, col);
                    System.out.println();
                    board.printCurrent();
                } else {
                    // Parse and set value
                    int value = Integer.parseInt(actionStr);
                    board.set(row, col, value);
                    System.out.println();
                    board.printCurrent();

                    // Check if puzzle is complete
                    if (board.isComplete() && board.isValid()) {
                        System.out.println("You have successfully completed the Sudoku puzzle!");
                        System.out.print("Press any key to play again...");
                        sc.nextLine();
                        
                        // Reset for new game
                        board = new SudokuBoard();
                        board.init();
                        board.print();
                    }
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please use format: A3 4 or A3 clear");
            } catch (Exception e) {
                System.out.println("Invalid input. Please try again.");
            }
        }
        
        sc.close();
    }
}
