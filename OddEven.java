import java.util.Scanner;

public class OddEven {

    // Method to count odd and even numbers
    public static int[] countOddEven(int[] numbers) {
        int even = 0;
        int odd = 0;

        for (int num : numbers) {
            if (num % 2 == 0) {
                even++;
            } else {
                odd++;
            }
        }

        return new int[]{even, odd};
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Read number of elements
        int n = Integer.parseInt(scanner.nextLine());

        // Read comma-separated numbers
        String[] input = scanner.nextLine().split(",");
        int[] numbers = new int[n];

        for (int i = 0; i < n; i++) {
            numbers[i] = Integer.parseInt(input[i].trim());
        }

        // Call method
        int[] result = countOddEven(numbers);

        // System.out.println("Genap: " + result);
        System.out.println("Genap: " + result[0]);
        System.out.println("Ganjil: " + result[1]);

        scanner.close();
    }
}