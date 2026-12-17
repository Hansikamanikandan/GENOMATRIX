import java.util.Scanner;

public class MaximumGenericMethod {
    public static <T extends Number> T findMaximum(T[] numbers) {
        if (numbers.length == 0) {
            throw new IllegalArgumentException("Array must contain at least one element.");
        }

        T maximum = numbers[0];

        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i].doubleValue() > maximum.doubleValue()) {
                maximum = numbers[i];
            }
        }

        return maximum;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of elements: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Please enter at least one element.");
            sc.close();
            return;
        }

        Double[] numbers = new Double[n];
        System.out.println("Enter " + n + " numbers:");

        for (int i = 0; i < n; i++) {
            numbers[i] = sc.nextDouble();
        }

        System.out.println("Maximum = " + findMaximum(numbers));
        sc.close();
    }
}
