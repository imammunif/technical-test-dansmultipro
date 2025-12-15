import java.util.Scanner;

public class VowelCount {

    public static void processText(String input) {
        int vowelCount = 0;
        StringBuilder modified = new StringBuilder();

        for (int i = 0; i < input.length(); i++) {
            char ch = input.charAt(i);

            if (isVowel(ch)) {
                vowelCount++;
                modified.append(ch); // vokal tetap
            } else if (Character.isLetter(ch)) {
                modified.append(Character.toUpperCase(ch)); // konsonan jadi uppercase
            } else {
                modified.append(ch); // spasi / simbol tetap
            }
        }

        System.out.println("Original: " + input);
        System.out.println("Vowels: " + vowelCount);
        System.out.println("Modified: " + modified);
    }

    private static boolean isVowel(char ch) {
        ch = Character.toLowerCase(ch);
        return ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u';
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Input: ");
        String input = scanner.nextLine();

        processText(input);

        scanner.close();
    }
}
