import backend.*;

import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.net.InetSocketAddress;

public class Main {
    public static void main(String[] args) throws IOException {
        HttpServer server;

        System.out.println();
        System.out.println("Starting API...");

        // Create HTTP server on port 8080
        server = HttpServer.create(new InetSocketAddress(8080), 0);

        Server.setServer(server);

        Endpoints.endpoints();

        server.setExecutor(null);
        server.start();

        System.out.println("Server running on " + server.getAddress().getPort());
    }
}