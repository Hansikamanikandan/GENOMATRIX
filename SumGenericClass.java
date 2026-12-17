import java.util.Scanner;

class GenericSum<T extends Number> {
    private final T[] numbers;

    GenericSum(T[] numbers) {
        this.numbers = numbers;
    }

    double calculateSum() {
        double sum = 0.0;
        for (T number : numbers) {
            sum += number.doubleValue();
        }
        return sum;
    }
}

public class SumGenericClass {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of elements: ");
        int n = sc.nextInt();

        Integer[] numbers = new Integer[n];
        System.out.println("Enter " + n + " numbers:");

        for (int i = 0; i < n; i++) {
            numbers[i] = sc.nextInt();
        }

        GenericSum<Integer> calculator = new GenericSum<>(numbers);
        System.out.println("Sum = " + calculator.calculateSum());
        sc.close();
    }
}
