package pl.sadgissimo.logger;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.time.Instant;

final class EventForwarder {
    private static final HttpClient CLIENT = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(4))
            .build();

    private EventForwarder() {}

    static void send(String type, String playerName, String uuid, String detail) {
        String endpoint = LoggerConfig.endpoint();
        String key = LoggerConfig.apiKey();
        if (endpoint.isBlank() || key.isBlank() || key.equals("CHANGE_ME_TO_A_LONG_RANDOM_SECRET")) {
            return;
        }

        String json = "{\"type\":\"" + escape(type) + "\","
                + "\"player\":\"" + escape(playerName == null ? "" : playerName) + "\","
                + "\"uuid\":\"" + escape(uuid == null ? "" : uuid) + "\","
                + "\"detail\":\"" + escape(detail == null ? "" : detail) + "\","
                + "\"timestamp\":\"" + Instant.now() + "\"}";

        try {
            HttpRequest request = HttpRequest.newBuilder(URI.create(endpoint))
                    .timeout(Duration.ofSeconds(5))
                    .header("Content-Type", "application/json")
                    .header("Authorization", "Bearer " + key)
                    .POST(HttpRequest.BodyPublishers.ofString(json))
                    .build();
            CLIENT.sendAsync(request, HttpResponse.BodyHandlers.discarding())
                    .exceptionally(error -> {
                        System.err.println("[Sadgissimo Logger] Bot API unavailable: " + error.getMessage());
                        return null;
                    });
        } catch (IllegalArgumentException exception) {
            System.err.println("[Sadgissimo Logger] Invalid endpoint in config: " + exception.getMessage());
        }
    }

    private static String escape(String value) {
        return value.replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\n", "\\n")
                .replace("\r", "\\r")
                .replace("\t", "\\t");
    }
}
