import java.util.Scanner;

public class ConversorDecimalBinari {
    public static void main(String[] args) {
        ConversorDecimalBinari converter = new ConversorDecimalBinari();
        converter.run();
    }

    public void run() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== CONVERSOR HEXADECIMAL I DECIMAL A BINARI ===");

        boolean shouldContinue = true;

        while (shouldContinue) {
            System.out.print("\nEscriu un nombre decimal (o 'exit' per sortir): ");
            String userInput = scanner.nextLine().trim();

            if (userInput.equalsIgnoreCase("exit")) {
                shouldContinue = false;
                System.out.println("Adéu!");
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
            System.out.println("Error: '" + numberString + "' no és un nombre decimal vàlid.");
            return;
        }

        // If valid, perform conversions
        System.out.println("\n--- RESULTATS DE CONVERSIÓ ---");
        System.out.println("Decimal: " + numberString);

        // Call conversion functions
        String binaryResult = decimalToBinary(numberString);
        String hexadecimalResult = decimalToHexadecimal(numberString);

        System.out.println("Binari: " + binaryResult);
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

    /**
     * Converts a decimal number string to binary format
     * 
     * @param decimalString The decimal number as string
     * @return Binary representation with "0b" prefix
     */
    public String decimalToBinary(String decimalString) {
        // Convert string to integer
        int decimalNumber = Integer.parseInt(decimalString);

        // Handle special case for zero
        if (decimalNumber == 0) {
            return "0b0";
        }

        // StringBuilder to store binary digits
        StringBuilder binaryBuilder = new StringBuilder();

        // Convert decimal to binary using division method
        while (decimalNumber > 0) {
            int remainder = decimalNumber % 2;
            binaryBuilder.insert(0, remainder); // Insert at the beginning
            decimalNumber = decimalNumber / 2;
        }

        return "0b" + binaryBuilder.toString();
    }

    /**
     * Converts a decimal number string to hexadecimal format
     * 
     * @param decimalString The decimal number as string
     * @return Hexadecimal representation with "0x" prefix
     */
    public String decimalToHexadecimal(String decimalString) {
        // Convert string to integer
        int decimalNumber = Integer.parseInt(decimalString);

        // Handle special case for zero
        if (decimalNumber == 0) {
            return "0x0";
        }

        // StringBuilder to store hexadecimal digits
        StringBuilder hexBuilder = new StringBuilder();

        // Hexadecimal digits
        String hexDigits = "0123456789ABCDEF";

        // Convert decimal to hexadecimal using division method
        while (decimalNumber > 0) {
            int remainder = decimalNumber % 16;
            hexBuilder.insert(0, hexDigits.charAt(remainder)); // Insert at the beginning
            decimalNumber = decimalNumber / 16;
        }

        return "0x" + hexBuilder.toString();
    }
}