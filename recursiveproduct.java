import java.util.Scanner;

public class RecursiveProduct {

    // Recursive method to read 5 numbers from the user
    public static void readNumbers(double[] numbers, int index, Scanner input) {
        if (index == numbers.length) {
            return; // Base case: all numbers have been entered
        }

        System.out.print("Enter number " + (index + 1) + ": ");
        numbers[index] = input.nextDouble();

        // Recursive call to read the next number
        readNumbers(numbers, index + 1, input);
    }

    // Recursive method to compute the product of the numbers
    public static double product(double[] numbers, int index) {
        if (index == numbers.length - 1) {
            return numbers[index]; // Base case: last element
        }

        // Multiply current number by the product of the remaining numbers
        return numbers[index] * product(numbers, index + 1);
    }

    /**
     * @param args
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double[] numbers = new double[5];

        // Read numbers recursively
        readNumbers(numbers, 0, input);

        // Compute product recursively
        double result = product(numbers, 0);

        System.out.println("The product of the five numbers is: " + result);
    }
}
