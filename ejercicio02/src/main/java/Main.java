/**
 * Guess the number game with "too high" and "too low" hints.
 */
public final class Main {
    private static final int MIN_NUMBER = 1;
    private static final int MAX_NUMBER = 100;
    private static final int GIVE_UP = 0;
    private static final int MAX_DIGITS = 9;
    private static final int NOT_A_NUMBER = Integer.MAX_VALUE;
    private static final int END_OF_INPUT = Integer.MIN_VALUE;
    private static int secretNumber;

    public static void main(String[] args) {
        init();
        run();
    }

    private static void init() {
        secretNumber = (int) (Math.random() * (MAX_NUMBER - MIN_NUMBER + 1))
                + MIN_NUMBER;
    }

    private static void run() {
        System.out.printf(
                "Adivina el numero (%d-%d). Escribe %d para rendirte.%n",
                MIN_NUMBER, MAX_NUMBER, GIVE_UP);
        boolean running = true;
        int tries = 0;
        do {
            int guess = readGuess(tries + 1);
            if (guess == END_OF_INPUT) {
                running = false;
            } else if (guess == GIVE_UP) {
                System.out.printf("El numero era %d.%n", secretNumber);
                System.out.printf("Te has rendido despues de %d intento(s).%n",
                        tries);
                running = false;
            } else {
                ++tries;
                if (guess > secretNumber) {
                    System.out.printf("Demasiado alto.%n");
                } else if (guess < secretNumber) {
                    System.out.printf("Demasiado bajo.%n");
                } else {
                    System.out.printf("Correcto! El numero era %d.%n",
                            secretNumber);
                    System.out.printf("Lo has adivinado en %d intento(s).%n",
                            tries);
                    running = false;
                }
            }
        } while (running);
    }

    /**
     * Asks again, with the same try number, until the guess is GIVE_UP or a
     * number in range.
     *
     * @return the guess, or END_OF_INPUT if the input ended.
     */
    private static int readGuess(int currentTry) {
        String prompt = String.format("Intento %d: ", currentTry);
        while (true) {
            int guess = readInt(prompt);
            if (guess == END_OF_INPUT || guess == GIVE_UP || isInRange(guess)) {
                return guess;
            }
            if (guess == NOT_A_NUMBER) {
                System.out.printf(
                        "Eso no es un numero entero, intentalo de nuevo.%n");
            } else {
                System.out.printf("El numero no esta dentro del rango (%d-%d)"
                        + ", intentalo de nuevo.%n", MIN_NUMBER, MAX_NUMBER);
            }
        }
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

    private static boolean isInRange(int number) {
        return number >= MIN_NUMBER && number <= MAX_NUMBER;
    }
}
