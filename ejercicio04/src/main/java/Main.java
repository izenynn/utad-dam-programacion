/**
 * Matrix with the sum of its row and column indexes in each cell.
 */
public final class Main {
    private static final int MAX_DIGITS = 9;
    private static final int NOT_A_NUMBER = Integer.MAX_VALUE;
    private static final int END_OF_INPUT = Integer.MIN_VALUE;

    public static void main(String[] args) {
        run();
    }

    private static void run() {
        int rows = readPositive("Numero de filas: ");
        if (rows == END_OF_INPUT) {
            return;
        }
        int columns = readPositive("Numero de columnas: ");
        if (columns == END_OF_INPUT) {
            return;
        }
        int[][] matrix = createMatrix(rows, columns);
        System.out.printf("%n");
        printMatrix(matrix);
        System.out.printf("%n");
        printSums(matrix);
        printDiagonal(matrix);
    }

    /**
     * Reads an integer, asking again until it's greater than 0.
     *
     * @return the number or END_OF_INPUT.
     */
    private static int readPositive(String prompt) {
        int number = readNumber(prompt);
        while (number != END_OF_INPUT && number <= 0) {
            System.out.printf(
                    "El numero debe ser mayor que 0, intentalo de nuevo%n");
            number = readNumber(prompt);
        }
        return number;
    }

    /**
     * Reads an integer, asking again until it is one.
     *
     * @return the number or END_OF_INPUT.
     */
    private static int readNumber(String prompt) {
        int number = readInt(prompt);
        while (number == NOT_A_NUMBER) {
            System.out.printf(
                    "Eso no es un numero entero, intentalo de nuevo%n");
            number = readInt(prompt);
        }
        return number;
    }

    /**
     * Reads an integer.
     *
     * @return the number, NOT_A_NUMBER or END_OF_INPUT.
     */
    private static int readInt(String prompt) {
        String text = IO.readln(prompt);
        if (text == null) {
            return END_OF_INPUT;
        }
        text = text.trim();
        if (!isInteger(text)) {
            return NOT_A_NUMBER;
        }
        return Integer.parseInt(text);
    }

    /**
     * Checks if text is an optional sign and 1 to MAX_DIGITS digits.
     *
     * @return true if Integer.parseInt can't fail on it.
     */
    private static boolean isInteger(String text) {
        int start = 0;
        if (text.startsWith("-") || text.startsWith("+")) {
            start = 1;
        }
        int digits = text.length() - start;
        if (digits < 1 || digits > MAX_DIGITS) {
            return false;
        }
        for (int i = start; i < text.length(); i++) {
            if (!Character.isDigit(text.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    private static int[][] createMatrix(int rows, int columns) {
        int[][] matrix = new int[rows][columns];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                matrix[i][j] = i + j;
            }
        }
        return matrix;
    }

    private static void printMatrix(int[][] matrix) {
        int rows = matrix.length;
        int columns = matrix[0].length;
        int width = digitsOf(matrix[rows - 1][columns - 1]);
        String cell = String.format("%%%dd", width);
        System.out.printf("Matriz resultante:%n");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                if (j > 0) {
                    System.out.printf(" ");
                }
                System.out.printf(cell, matrix[i][j]);
            }
            System.out.printf("%n");
        }
    }

    /**
     * Counts digits comparing instead of dividing, for raw speed.
     */
    private static int digitsOf(int number) {
        if (number == Integer.MIN_VALUE) number = Integer.MAX_VALUE;
        if (number < 0) number = -number;
        if (number < 10) return 1;
        if (number < 100) return 2;
        if (number < 1000) return 3;
        if (number < 10000) return 4;
        if (number < 100000) return 5;
        if (number < 1000000) return 6;
        if (number < 10000000) return 7;
        if (number < 100000000) return 8;
        if (number < 1000000000) return 9;
        return 10;
    }

    private static void printSums(int[][] matrix) {
        System.out.printf("Suma total: %d%n", totalSum(matrix));
        for (int i = 0; i < matrix.length; i++) {
            System.out.printf("Suma fila %d: %d%n", i, rowSum(matrix, i));
        }
        for (int j = 0; j < matrix[0].length; j++) {
            System.out.printf("Suma columna %d: %d%n", j, columnSum(matrix, j));
        }
    }

    private static long totalSum(int[][] matrix) {
        long sum = 0;
        for (int i = 0; i < matrix.length; i++) {
            sum += rowSum(matrix, i);
        }
        return sum;
    }

    private static long rowSum(int[][] matrix, int row) {
        long sum = 0;
        for (int j = 0; j < matrix[row].length; j++) {
            sum += matrix[row][j];
        }
        return sum;
    }

    private static long columnSum(int[][] matrix, int column) {
        long sum = 0;
        for (int i = 0; i < matrix.length; i++) {
            sum += matrix[i][column];
        }
        return sum;
    }

    private static void printDiagonal(int[][] matrix) {
        System.out.printf("Diagonal principal: ");
        printValues(diagonalOf(matrix));
        System.out.printf("%n");
    }

    private static int[] diagonalOf(int[][] matrix) {
        int length = matrix.length;
        if (matrix[0].length < length) {
            length = matrix[0].length;
        }
        int[] diagonal = new int[length];
        for (int i = 0; i < length; i++) {
            diagonal[i] = matrix[i][i];
        }
        return diagonal;
    }

    private static void printValues(int[] values) {
        for (int i = 0; i < values.length; i++) {
            if (i > 0) {
                System.out.printf(", ");
            }
            System.out.printf("%d", values[i]);
        }
    }
}
