import java.util.Scanner;
import java.util.InputMismatchException;
class NegativeNumberException extends Exception {
    public NegativeNumberException(String msg) {
        super(msg);
    }
}
class ZeroSizeArrayException extends Exception {
    public ZeroSizeArrayException(String msg) {
        super(msg);
    }
}
public class ArrayAverage {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Enter N (number of elements): ");
            int n = sc.nextInt();
            if (n == 0) {
                throw new ZeroSizeArrayException("N cannot be zero!");
            }
            int[] arr = new int[n];
            int sum = 0;
            System.out.println("Enter " + n + " positive integers:");
            for (int i = 0; i < n; i++) {
                if (!sc.hasNextInt()) {
                    throw new InputMismatchException("Non-integer value entered!");
                }
                arr[i] = sc.nextInt();
                if (arr[i] < 0) {
                    throw new NegativeNumberException("Negative value not allowed!");
                }
                sum += arr[i];
            }
            double avg = (double) sum / n;
            System.out.println("Average = " + avg);
        } catch (ZeroSizeArrayException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (NegativeNumberException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (InputMismatchException e) {
            System.out.println("Error: Please enter integer values only!");
        } catch (Exception e) {
            System.out.println("Unexpected Error: " + e.getMessage());
        }
        sc.close();
    }
}