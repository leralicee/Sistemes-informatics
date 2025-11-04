import java.util.Scanner;

public class ConversorDecimalBinari {
    public static void main(String[] args) {
        ConversorDecimalBinari converter = new ConversorDecimalBinari();
        converter.run();
    }

    public void run() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== DECIMAL TO BINARY AND HEXADECIMAL CONVERTER ===");

        boolean shouldContinue = true;

        while (shouldContinue) {
            System.out.print("\nEscriu un nombre decimal (o 'exit' per sortir): ");
            String userInput = scanner.nextLine().trim();

            if (userInput.equalsIgnoreCase("exit")) {
                shouldContinue = false;
                System.out.println("Goodbye!");
            } else {
                // Process the number entered by user
                processNumber(userInput);
            }
        }

        scanner.close();
    }

    /**
     * Processes the user input number
     * 
     * @param numberString The number as string entered by user
     */
    public void processNumber(String numberString) {
        if (!isValidDecimal(numberString)) {
            System.out.println("Error: '" + numberString + "' is not a valid decimal number.");
            return;
        }

        // If valid, perform conversions
        System.out.println("\n--- CONVERSION RESULTS ---");
        System.out.println("Decimal: " + numberString);

        // Here we will call the conversion functions we'll implement next
        String binaryResult = decimalToBinary(numberString);
        String hexadecimalResult = decimalToHexadecimal(numberString);

        System.out.println("Binary: " + binaryResult);
        System.out.println("Hexadecimal: " + hexadecimalResult);
    }

    /**
     * Checks if a string represents a valid decimal number
     * 
     * @param number The string to validate
     * @return true if valid decimal, false otherwise
     */
    public boolean isValidDecimal(String number) {
        // Check for null or empty string
        if (number == null || number.isEmpty()) {
            return false;
        }

        // Check that all characters are digits from 0 to 9
        for (int i = 0; i < number.length(); i++) {
            char currentChar = number.charAt(i);
            if (currentChar < '0' || currentChar > '9') {
                return false;
            }
        }

        return true;
    }
}