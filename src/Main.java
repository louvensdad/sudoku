import br.com.dio.Util.SudokuBoard;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Exemplo de tabuleiro inicial
        int[][] initialValues = {
                {5, 3, 0, 0, 7, 0, 0, 0, 0},
                {6, 0, 0, 1, 9, 5, 0, 0, 0},
                {0, 9, 8, 0, 0, 0, 0, 6, 0},
                {8, 0, 0, 0, 6, 0, 0, 0, 3},
                {4, 0, 0, 8, 0, 3, 0, 0, 1},
                {7, 0, 0, 0, 2, 0, 0, 0, 6},
                {0, 6, 0, 0, 0, 0, 2, 8, 0},
                {0, 0, 0, 4, 1, 9, 0, 0, 5},
                {0, 0, 0, 0, 8, 0, 0, 7, 9}
        };

        SudokuBoard board = new SudokuBoard(initialValues);

        while (!board.isSolved()) {
            board.printBoard(); // Imprime o tabuleiro

            System.out.println("Digite a linha (1-9):");
            int row = scanner.nextInt() - 1; // Subtrai 1 para ajustar ao índice do array (0-8)

            System.out.println("Digite a coluna (1-9):");
            int col = scanner.nextInt() - 1; // Subtrai 1 para ajustar ao índice do array (0-8)

            System.out.println("Digite o valor (1-9):");
            int value = scanner.nextInt();

            if (board.isValidMove(row, col, value)) {
                board.setValue(row, col, value);
            } else {
                System.out.println("Jogada inválida!");
            }
        }

        System.out.println("Parabéns, você resolveu o Sudoku!");
        scanner.close();
    }
}