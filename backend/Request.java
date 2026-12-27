package backend;

import java.io.IOException;
import java.io.OutputStream;
import java.util.logging.ErrorManager;

import javax.naming.NameNotFoundException;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;

import netscape.javascript.JSObject;
import backend.Json;

public class Request {

    private HttpServer server = Server.getServer();
    private int statusCode = 200;
    private String path = "";
    private String respons = "";
    private String body = "";

    private void Request() {}

    /*
        Set all geters and seters 
    */

    public void setServer(HttpServer server) {this.server = server;}
    public void setPath(String path) {this.path = path;}
    public void setStatusCode(int statusCode) {this.statusCode = statusCode;}
    public void setRespons(Object respons) {this.respons = respons.toString();}

    public int getStatusCode() {return this.statusCode;}
    public String getRespons() {return this.respons;}
    public String getPath() {return this.path;}
    public String getBody() {return this.body;}

    /**
     * Gets a specific key in body
     * 
     * @param var key
     * @return value of key/var
     */
    public String getBody(String var) {
        Json data = new Json();
        data.strToJson(getBody());

        try {
            return data.valueOf(var);
        } catch (Exception e) {
            System.err.println(e);
            return "";
        }       
    }

    /**
     * Handles the actual request
     * 
     * @param handler
     */
    public void send(Handler handler) {
        Server.getServer().createContext(this.path, exchange -> {

            // Allow frontend requests
            exchange.getResponseHeaders().set(
                "Access-Control-Allow-Origin", "*"
            );

            exchange.getResponseHeaders().set(
                "Access-Control-Allow-Methods", "GET, POST, PUT, DELETE, OPTIONS"
            );

            exchange.getResponseHeaders().set(
                "Access-Control-Allow-Headers", "Content-Type, Authorization"
            );

            // Handle browser preflight requests
            if (exchange.getRequestMethod().equalsIgnoreCase("OPTIONS")) {
                exchange.sendResponseHeaders(204, -1);
                exchange.close();
                return;
            }

            try {
                updateBody(exchange);

                String response = handler.handle(this);

                sendResponse(exchange, this.statusCode, response);

            } catch (Exception e) {
                e.printStackTrace();

                sendResponse(
                    exchange,
                    500,
                    "{\"error\":\"Internal server error\"}"
                );
            }
        });
    }

    /**
     * Update body
     * 
     * @param exchange
     * @throws IOException
     */
    public void updateBody(HttpExchange exchange) throws IOException {
        this.body = new String(
            exchange.getRequestBody().readAllBytes(),
            java.nio.charset.StandardCharsets.UTF_8
        );
    }

    private void sendResponse(
        HttpExchange exchange,
        int statusCode,
        String response
    ) throws IOException {

        exchange.getResponseHeaders().set(
            "Content-Type",
            "application/json; charset=UTF-8"
        );

        byte[] bytes = response.getBytes(
            java.nio.charset.StandardCharsets.UTF_8
        );

        exchange.sendResponseHeaders(statusCode, bytes.length);

        try (OutputStream os = exchange.getResponseBody()) {
            os.write(bytes);
        }
    }

    @FunctionalInterface
    public interface Handler {
        String handle(Request request) throws Exception;
    }
}
