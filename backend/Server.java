package backend;

import com.sun.net.httpserver.HttpServer;

public class Server {

    public static HttpServer server;

    public static void setServer(HttpServer httpServer) {
        server = httpServer;
    }

    public static HttpServer getServer() {
        return server;
    }
}