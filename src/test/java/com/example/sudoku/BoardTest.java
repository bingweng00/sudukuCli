package com.example.sudoku;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BoardTest {
    @Test
    void testInit(){
        SudokuBoard b = new SudokuBoard();
        b.init();
        assertNotNull(b);
    }
}
