package iscteiul.ista;

import com.sun.net.httpserver.HttpServer;
import iscteiul.ista.battleship.Tasks;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;

/**
 * Ponto de entrada da aplicação Discoveries Battleship Game.
 * - Sem argumentos: arranca um servidor HTTP simples (ideal para deploy na cloud / SnapDeploy).
 * - Com o argumento "cli": executa o modo de consola original (Tasks.taskB()).
 *
 * @author britoeabreu
 * @author adrianolopes
 * @author miguelgoulao
 */
public class App {
    public static void main(String[] args) throws IOException {
        System.out.printf("\n***  Battleship Game ***\n");

        if (args.length > 0 && args[0].equalsIgnoreCase("cli")) {
            // Tasks.taskA();
            Tasks.taskB();
            // Tasks.taskC();
            // Tasks.taskD();
            return;
        }

        int port = Integer.parseInt(System.getenv().getOrDefault("PORT", "8080"));
        HttpServer server = HttpServer.create(new InetSocketAddress("0.0.0.0", port), 0);

        server.createContext("/", exchange -> {
            String html = """
                <!doctype html>
                <html lang="pt">
                <head>
                  <meta charset="utf-8">
                  <meta name="viewport" content="width=device-width, initial-scale=1">
                  <title>Discoveries Battleship Game</title>
                  <style>
                    body { font-family: system-ui, sans-serif; max-width: 720px; margin: 40px auto; padding: 0 16px; line-height: 1.6; }
                    pre { background: #f4f4f5; padding: 12px; border-radius: 6px; overflow: auto; }
                  </style>
                </head>
                <body>
                  <h1>Discoveries Battleship Game</h1>
                  <p>Serviço ativo na cloud (SnapDeploy).</p>
                  <p>Para jogar a versão interativa em consola via Docker:</p>
                  <pre>docker run --rm -it leti129759/battleship:1.0 cli</pre>
                </body>
                </html>
                """;
            byte[] bytes = html.getBytes(StandardCharsets.UTF_8);
            exchange.getResponseHeaders().set("Content-Type", "text/html; charset=utf-8");
            exchange.sendResponseHeaders(200, bytes.length);
            try (OutputStream os = exchange.getResponseBody()) {
                os.write(bytes);
            }
        });

        server.setExecutor(null);
        server.start();
        System.out.println("Servidor HTTP a correr na porta " + port);
    }
}