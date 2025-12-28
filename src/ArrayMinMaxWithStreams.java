import java.util.Random;
import java.util.stream.IntStream;

public class ArrayMinMaxWithStreams {
    public static void main(String[] args) {
        Random random = new Random();

        int[] numbers = IntStream.range(0, 10)
                .map(i -> random.nextInt(100) + 1)
                .toArray();

        System.out.println("Array contents:");
        IntStream.of(numbers).forEach(num -> System.out.print(num + " "));
        System.out.println("\n");

        int max = IntStream.of(numbers)
                .max()
                .orElseThrow(() -> new RuntimeException("Array is empty"));

        int min = IntStream.of(numbers)
                .min()
                .orElseThrow(() -> new RuntimeException("Array is empty"));

        System.out.println("Largest element: " + max);
        System.out.println("Smallest element: " + min);

        double average = IntStream.of(numbers).average().orElse(0.0);
        int sum = IntStream.of(numbers).sum();

        System.out.println("\nAdditional statistics:");
        System.out.println("Sum: " + sum);
        System.out.printf("Average: %.2f%n", average);
    }
}