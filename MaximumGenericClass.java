import java.util.Scanner;

class GenericMaximum<T extends Number> {
    private final T[] numbers;

    GenericMaximum(T[] numbers) {
        this.numbers = numbers;
    }

    T findMaximum() {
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
}

public class MaximumGenericClass {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of elements: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Please enter at least one element.");
            sc.close();
            return;
        }

        Integer[] numbers = new Integer[n];
        System.out.println("Enter " + n + " numbers:");

        for (int i = 0; i < n; i++) {
            numbers[i] = sc.nextInt();
        }

        GenericMaximum<Integer> finder = new GenericMaximum<>(numbers);
        System.out.println("Maximum = " + finder.findMaximum());
        sc.close();
    }
}
