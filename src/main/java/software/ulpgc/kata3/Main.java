package software.ulpgc.kata3;

import com.google.gson.GsonBuilder;
import com.google.gson.JsonParseException;
import com.google.gson.Strictness;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpTimeoutException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public final class Main {
    public static void main(String[] args) {
        String url = args.length > 0 ? args[0] : "http://127.0.0.1:8083/books";
        Path destination = Path.of(args.length > 1 ? args[1] : "resumen.json");
        var gson = new GsonBuilder()
                .setStrictness(Strictness.STRICT)
                .setPrettyPrinting()
                .create();

        CatalogSummary summary;
        try {
            Book[] books = new BookClient().load(URI.create(url), gson);
            summary = CatalogSummary.from(books);
        } catch (HttpTimeoutException error) {
            System.err.println("Tiempo de espera agotado.");
            return;
        } catch (IOException error) {
            System.err.println("Fallo de conexión con el servicio.");
            return;
        } catch (JsonParseException error) {
            System.err.println("Respuesta JSON inválida: " + error.getMessage());
            return;
        } catch (IllegalStateException error) {
            System.err.println(error.getMessage());
            return;
        } catch (IllegalArgumentException error) {
            System.err.println("URL inválida: " + url);
            return;
        } catch (InterruptedException error) {
            Thread.currentThread().interrupt();
            System.err.println("Consulta interrumpida.");
            return;
        }

        try (var writer = Files.newBufferedWriter(destination, StandardCharsets.UTF_8)) {
            gson.toJson(summary, writer);
            System.out.println("Resumen guardado en " + destination);
        } catch (IOException error) {
            System.err.println("No se pudo escribir el fichero: " + error.getMessage());
        }
    }
}