import com.sun.net.httpserver.*;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.stream.*;

/** Build: javac -d out src/*.java   Run: java -cp out Main  ->  http://localhost:8080 */
public class Main {
    static void send(HttpExchange ex, int code, String type, byte[] body) throws IOException {
        ex.getResponseHeaders().add("Content-Type", type);
        ex.sendResponseHeaders(code, body.length);
        try (var os = ex.getResponseBody()) { os.write(body); }
    }

    static void json(HttpExchange ex, String body) throws IOException {
        send(ex, 200, "application/json", body.getBytes(StandardCharsets.UTF_8));
    }

    static Map<String, String> query(URI uri) {
        if (uri.getRawQuery() == null) return Map.of();
        return Arrays.stream(uri.getRawQuery().split("&")).map(p -> p.split("=", 2))
            .filter(p -> p.length == 2)
            .collect(Collectors.toMap(p -> p[0], p -> p[1], (a, b) -> b));
    }

    public static void main(String[] args) throws Exception {
        var server = HttpServer.create(new InetSocketAddress(8080), 0);
        server.setExecutor(Executors.newVirtualThreadPerTaskExecutor());
        server.createContext("/api/trends", ex -> {
            String path = ex.getRequestURI().getPath();
            if (path.equals("/api/trends")) { json(ex, Json.of(TrendData.ALL)); return; }
            Optional<Trend> t = TrendData.ALL.stream().filter(x -> path.endsWith("/" + x.id())).findFirst();
            if (t.isPresent()) json(ex, Json.of(t.get()));
            else send(ex, 404, "application/json", "{\"error\":\"not found\"}".getBytes());
        });
        server.createContext("/api/readiness", ex -> {
            var q = query(ex.getRequestURI());
            try {
                var f = CompletableFuture.supplyAsync(() -> Readiness.score(
                    Integer.parseInt(q.getOrDefault("collab", "0")),
                    Integer.parseInt(q.getOrDefault("shared", "0")),
                    Integer.parseInt(q.getOrDefault("knowledge", "0")),
                    Integer.parseInt(q.getOrDefault("roles", "0"))));
                json(ex, "{\"score\":%s}".formatted(f.get(2, TimeUnit.SECONDS)));
            } catch (Exception e) {
                send(ex, 400, "application/json", "{\"error\":\"bad input\"}".getBytes());
            }
        });
        Path web = Path.of("../web").toAbsolutePath().normalize();
        server.createContext("/", ex -> {
            String p = ex.getRequestURI().getPath();
            Path f = web.resolve(p.equals("/") ? "index.html" : p.substring(1)).normalize();
            if (!f.startsWith(web) || !Files.isRegularFile(f)) {
                send(ex, 404, "text/plain", "Not found".getBytes());
                return;
            }
            String name = f.toString();
            String type = name.endsWith(".js") ? "text/javascript" : name.endsWith(".css") ? "text/css" : "text/html";
            send(ex, 200, type, Files.readAllBytes(f));
        });
        // ROUTES
        server.start();
        System.out.println("Trends Explorer running at http://localhost:8080");
    }
}
