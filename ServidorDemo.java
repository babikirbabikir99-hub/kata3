import com.sun.net.httpserver.HttpServer;

import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;

public class ServidorDemo {
    public static void main(String[] args) throws Exception {
        var server = HttpServer.create(new InetSocketAddress("127.0.0.1", 8083), 0);
        server.createContext("/books", exchange -> {
            String path = exchange.getRequestURI().getPath();
            int status = path.equals("/books") || path.equals("/books/invalido") ? 200 : 404;

            String json = switch (path) {
                case "/books" -> """
                        [
                          {"title":"El jardín","year":2018},
                          {"title":"Órbitas","year":2020},
                          {"title":"La torre","year":2022}
                        ]
                        """;
                case "/books/invalido" -> "{";
                default -> "{\"error\":\"Ruta no encontrada\"}";
            };

            byte[] body = json.getBytes(StandardCharsets.UTF_8);
            try (exchange) {
                exchange.getResponseHeaders().set("Content-Type", "application/json; charset=utf-8");
                exchange.sendResponseHeaders(status, body.length);
                exchange.getResponseBody().write(body);
            }
        });
        server.start();
        System.out.println("Servidor de pruebas en http://127.0.0.1:8083/books");
    }
}