import java.util.Scanner;

public class TypingSpeedTester {
    public static void main(String[] args) {
        // Sentences for testing
        String[] sentences = {
                "The quick brown fox jumps over the lazy dog.",
                "Java is a powerful and versatile programming language.",
                "Practice makes a person perfect in typing skills.",
                "Typing speed improves with regular practice."
        };

        // Select a random sentence
        String testSentence = sentences[(int) (Math.random() * sentences.length)];

        System.out.println("***** Mini Typing Speed Tester *****\n");
        System.out.println("Type the following sentence as quickly and accurately as you can:\n");
        System.out.println("\"" + testSentence + "\"\n");

        Scanner scanner = new Scanner(System.in);

        System.out.println("Press Enter when you are ready...");
        scanner.nextLine(); 

        long startTime = System.currentTimeMillis(); // Record start time

        String userInput = scanner.nextLine(); // User types sentence

        long endTime = System.currentTimeMillis(); // Record end time

        // Time taken in seconds
        double timeTaken = (endTime - startTime) / 1000.0;

        // Character per minute
        int charCount = userInput.length();
        double cpm = (charCount / timeTaken) * 60;

        // Word per minute
        int wordCount = userInput.trim().split("\\s+").length;
        double wpm = (wordCount / timeTaken) * 60;

        // Display Results
        System.out.println("\n----- Results -----");
        System.out.printf("Time Taken: %.2f seconds\n", timeTaken);
        System.out.printf("Characters Per Minute (CPM): %.2f\n", cpm);
        System.out.printf("Words Per Minute (WPM): %.2f\n", wpm);
    }
}
