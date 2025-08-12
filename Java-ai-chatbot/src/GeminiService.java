
import java.io.File;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Scanner;

public class GeminiService {
    private final String API_KEY = loadApiKey();

    private static String loadApiKey() {
    try {
        return Files.readString(
            Paths.get("C:/Users/riyab/OneDrive/Desktop/Java-ai-chatbot/secret.txt"),
            StandardCharsets.UTF_8
        ).trim();
    } catch (Exception e) {
        throw new RuntimeException(" Failed to read API key from secret.txt — " + e.getMessage());
    }
}
    public String sendPrompt(String prompt) {
        String escapedPrompt = escapeJson(prompt);
        String urlString = "https://generativelanguage.googleapis.com/v1beta/models/gemini-pro:generateContent?key=" + API_KEY;

        String requestBody = """
        {
          "contents": [
            {
              "parts": [
                {
                  "text": "%s"
                }
              ]
            }
          ]
        }
        """.formatted(escapedPrompt);

        try {
            URL url = new URL(urlString);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setDoOutput(true);
            conn.setRequestMethod("POST");
            conn.setRequestProperty("Content-Type", "application/json");

            try (OutputStream os = conn.getOutputStream()) {
                os.write(requestBody.getBytes());
            }

            int statusCode = conn.getResponseCode();

            if (statusCode != 200) {
                try (Scanner errScanner = new Scanner(conn.getErrorStream())) {
                    StringBuilder errorMsg = new StringBuilder();
                    while (errScanner.hasNextLine()) {
                        errorMsg.append(errScanner.nextLine());
                    }
                    return "API Error: " + errorMsg.toString();
                }
            }

            try (Scanner scanner = new Scanner(conn.getInputStream())) {
                StringBuilder response = new StringBuilder();
                while (scanner.hasNextLine()) {
                    response.append(scanner.nextLine());
                }
                return extractMessage(response.toString());
            }

        } catch (Exception e) {
            return " Error: " + e.getMessage();
        }
    }

    private String escapeJson(String text) {
        return text
                .replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\n", "\\n");
    }

    private String extractMessage(String json) {
        int index = json.indexOf("\"text\":\"");
        if (index == -1) return " Could not parse Gemini's reply.";

        int start = index + 8;
        int end = json.indexOf("\"", start);
        if (end == -1) end = json.length();

        return json.substring(start, end)
                    .replace("\\n", "\n")
                    .replace("\\\"", "\"");
    }
}
