package backend;

import com.sun.net.httpserver.HttpServer;

import backend.logic.Filesystem;

/**
 * Handels all endpoints
 */
public class Endpoints {
    public static void endpoints() {

        Request files = new Request();
        files.setPath("/files");
        files.send(req -> {
            return Filesystem.read(req.getBody("path"));
        });

        Request create = new Request();
        create.setPath("/add");
        create.send(req -> {
            return Filesystem.create(
                req.getBody("path"),
                req.getBody("content")
            );
        });
    }
}