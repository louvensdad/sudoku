package br.com.dio.Util;

public class SudokuBoard {
    private int[][] board;
    private int[][] initialBoard; // Cópia para rastrear os valores originais

    public SudokuBoard(int[][] initialValues) {
        board = new int[9][9];
        initialBoard = new int[9][9];

        // Copia os valores iniciais para o tabuleiro
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                board[i][j] = initialValues[i][j];
                initialBoard[i][j] = initialValues[i][j];
            }
        }
    }

    public int getValue(int row, int col) {
        return board[row][col];
    }

    public void setValue(int row, int col, int value) {
        board[row][col] = value;
    }

    // Implementar: Imprime o tabuleiro no terminal
    public void printBoard() {
        for (int i = 0; i < 9; i++) {
            if (i % 3 == 0 && i != 0) {
                System.out.println("-----------");
            }
            for (int j = 0; j < 9; j++) {
                if (j % 3 == 0 && j != 0) {
                    System.out.print("|");
                }
                System.out.print(board[i][j]);
            }
            System.out.println();
        }
    }

    // Implementar: Verifica se a jogada é válida
    public boolean isValidMove(int row, int col, int value) {
        //TODO
        return true; // Sempre retorna true (provisório)
    }

    // Implementar: Verifica se o Sudoku está resolvido
    public boolean isSolved() {
        //TODO
        return false; //Sempre retorna false (provisório)
    }
}
