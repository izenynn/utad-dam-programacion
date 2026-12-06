/**
 * Basic calculator with an interactive menu.
 */
public final class Main {
    private static final char[] SYMBOLS = {'+', '-', '*', '/'};
    private static final String[] LABELS =
            {"Sumar", "Restar", "Multiplicar", "Dividir"};
    private static final int EXIT_OPTION = LABELS.length + 1;
    private static final int MAX_DIGITS = 9;
    private static final int NOT_A_NUMBER = Integer.MAX_VALUE;
    private static final int END_OF_INPUT = Integer.MIN_VALUE;
    private static final long UNDEFINED = Long.MIN_VALUE;

    public static void main(String[] args) {
        run();
        quit();
    }

    private static void run() {
        boolean running = true;
        do {
            printMenu();
            int option = readInt("Elige una opcion: ");
            if (option == END_OF_INPUT || option == EXIT_OPTION) {
                running = false;
            } else if (option >= 1 && option <= SYMBOLS.length) {
                running = tryOperate(SYMBOLS[option - 1]);
            } else {
                System.out.printf("Opcion no valida%n");
            }
        } while (running);
    }

    private static void printMenu() {
        System.out.printf("%nCalculadora basica%n");
        for (int i = 0; i < LABELS.length; i++) {
            System.out.printf("%d. %s%n", i + 1, LABELS[i]);
        }
        System.out.printf("%d. Salir%n", EXIT_OPTION);
    }

    /**
     * @return the integer typed, NOT_A_NUMBER if the text isn't one, or
     *         END_OF_INPUT if the input ended.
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
     * @return true if text is an optional sign and 1 to MAX_DIGITS digits,
     *         so Integer.parseInt can't fail on it.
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

    /**
     * Reads both numbers and prints the result.
     *
     * @return false if the input ended before both numbers were read.
     */
    private static boolean tryOperate(char symbol) {
        int lhs = readOperand("Introduce el primer numero: ");
        if (lhs == END_OF_INPUT) {
            return false;
        }
        int rhs = readOperand("Introduce el segundo numero: ");
        if (rhs == END_OF_INPUT) {
            return false;
        }
        long result = calculate(symbol, lhs, rhs);
        if (result == UNDEFINED) {
            System.out.printf("Error: No se puede dividir entre cero%n");
        } else {
            System.out.printf("Resultado: %d %c %d = %d%n", lhs, symbol, rhs,
                    result);
        }
        return true;
    }

    /**
     * Asks again while the text typed isn't an integer.
     *
     * @return the integer, or END_OF_INPUT if the input ended.
     */
    private static int readOperand(String prompt) {
        int number = readInt(prompt);
        while (number == NOT_A_NUMBER) {
            System.out.printf(
                    "Eso no es un numero entero, intentalo de nuevo%n");
            number = readInt(prompt);
        }
        return number;
    }

    /**
     * @return the result, or UNDEFINED if the operation isn't defined for
     *         these operands (division by zero).
     */
    private static long calculate(char symbol, int lhs, int rhs) {
        return switch (symbol) {
            case '+' -> add(lhs, rhs);
            case '-' -> subtract(lhs, rhs);
            case '*' -> multiply(lhs, rhs);
            case '/' -> divide(lhs, rhs);
            default -> UNDEFINED;
        };
    }

    private static void quit() {
        System.out.printf("Gracias por usar la calculadora basica!%n");
    }

    private static long add(int lhs, int rhs) {
        return (long) lhs + rhs;
    }
    private static long subtract(int lhs, int rhs) {
        return (long) lhs - rhs;
    }
    private static long multiply(int lhs, int rhs) {
        return (long) lhs * rhs;
    }
    private static long divide(int lhs, int rhs) {
        if (rhs == 0) {
            return UNDEFINED;
        }
        return lhs / rhs;
    }
}
