import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        GeminiService gemini = new GeminiService();

        System.out.println(" Gemini Chatbot started. Type 'exit' to quit.");

        while (true) {
            System.out.print("You: ");
            String input = scanner.nextLine();

            if ("exit".equalsIgnoreCase(input)) break;

            String response = gemini.sendPrompt(input);
            System.out.println("Gemini: " + response);
        }

        scanner.close();
    }
}

