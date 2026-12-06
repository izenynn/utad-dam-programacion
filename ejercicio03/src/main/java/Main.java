/**
 * Searches a number in an array and splits the array around it.
 */
public final class Main {
    private static final int MAX_DIGITS = 9;
    private static final int NOT_A_NUMBER = Integer.MAX_VALUE;
    private static final int END_OF_INPUT = Integer.MIN_VALUE;

    public static void main(String[] args) {
        run();
    }

    private static void run() {
        int size = readPositive("Tamano del array: ");
        if (size == END_OF_INPUT) {
            return;
        }
        int[] numbers = readNumbers(size);
        if (numbers == null) {
            return;
        }
        int target = readNumber("Numero a buscar: ");
        if (target == END_OF_INPUT) {
            return;
        }
        System.out.printf("%n");
        printPositions(numbers, target);
        printSubarrays(numbers, target);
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

    /**
     * Reads a value for each position.
     *
     * @return the numbers or null.
     */
    private static int[] readNumbers(int size) {
        int[] numbers = new int[size];
        for (int i = 0; i < size; i++) {
            int number = readNumber(String.format("Valor %d: ", i + 1));
            if (number == END_OF_INPUT) {
                return null;
            }
            numbers[i] = number;
        }
        return numbers;
    }

    private static void printPositions(int[] numbers, int target) {
        int[] positions = positionsOf(numbers, target);
        if (positions.length == 0) {
            System.out.printf("El numero %d no aparece en el array%n", target);
            return;
        }
        System.out.printf("El numero %d aparece en las posiciones: ", target);
        printValues(positions);
        System.out.printf("%n");
        if (positions.length == 1) {
            System.out.printf("Aparece 1 vez%n");
        } else {
            System.out.printf("Aparece %d veces%n", positions.length);
        }
    }

    private static int[] positionsOf(int[] numbers, int target) {
        int count = 0;
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] == target) {
                ++count;
            }
        }
        int[] positions = new int[count];
        int next = 0;
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] == target) {
                positions[next] = i;
                ++next;
            }
        }
        return positions;
    }

    private static void printValues(int[] values) {
        for (int i = 0; i < values.length; i++) {
            if (i > 0) {
                System.out.printf(", ");
            }
            System.out.printf("%d", values[i]);
        }
    }

    private static void printSubarrays(int[] numbers, int target) {
        System.out.printf("Array con numeros > %d: [", target);
        printValues(greaterThan(numbers, target));
        System.out.printf("]%n");
        System.out.printf("Array con numeros <= %d: [", target);
        printValues(lessOrEqualTo(numbers, target));
        System.out.printf("]%n");
    }

    private static int[] greaterThan(int[] numbers, int target) {
        int count = 0;
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] > target) {
                ++count;
            }
        }
        int[] greater = new int[count];
        int next = 0;
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] > target) {
                greater[next] = numbers[i];
                ++next;
            }
        }
        return greater;
    }

    private static int[] lessOrEqualTo(int[] numbers, int target) {
        int count = 0;
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] <= target) {
                ++count;
            }
        }
        int[] lessOrEqual = new int[count];
        int next = 0;
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] <= target) {
                lessOrEqual[next] = numbers[i];
                ++next;
            }
        }
        return lessOrEqual;
    }
}
