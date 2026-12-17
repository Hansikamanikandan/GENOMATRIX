import java.util.Scanner;

public class SumGenericMethod {
    public static <T extends Number> double calculateSum(T[] numbers) {
        double sum = 0.0;
        for (T number : numbers) {
            sum += number.doubleValue();
        }
        return sum;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of elements: ");
        int n = sc.nextInt();

        Double[] numbers = new Double[n];
        System.out.println("Enter " + n + " numbers:");

        for (int i = 0; i < n; i++) {
            numbers[i] = sc.nextDouble();
        }

        System.out.println("Sum = " + calculateSum(numbers));
        sc.close();
    }
}
