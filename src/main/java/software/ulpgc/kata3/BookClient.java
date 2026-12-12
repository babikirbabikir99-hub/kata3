package software.ulpgc.kata3;

import com.google.gson.Gson;
import com.google.gson.JsonParseException;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;

public final class BookClient {
    private final HttpClient http = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(3))
            .build();

    public Book[] load(URI url, Gson gson) throws IOException, InterruptedException {
        var request = HttpRequest.newBuilder(url)
                .timeout(Duration.ofSeconds(5))
                .GET()
                .build();
        var response = http.send(request,
                HttpResponse.BodyHandlers.ofString(StandardCharsets.UTF_8));

        if (response.statusCode() != 200) {
            throw new IllegalStateException("Error HTTP " + response.statusCode());
        }

        Book[] books = gson.fromJson(response.body(), Book[].class);
        if (books == null) {
            throw new JsonParseException("Se esperaba un catálogo de libros");
        }
        for (Book book : books) {
            if (book == null || book.title() == null || book.title().isBlank()) {
                throw new JsonParseException("Hay un libro sin título");
            }
        }
        return books;
    }
}