package com.example;

import org.glassfish.grizzly.http.server.HttpServer;
import org.glassfish.jersey.grizzly2.httpserver.GrizzlyHttpServerFactory;
import org.glassfish.jersey.server.ResourceConfig;
import java.io.IOException;
import java.net.URI;

public class App {
    public static void main(String[] args) {
        URI baseUri = URI.create("http://localhost:8080/api/");
        ResourceConfig config = new ResourceConfig(testController.class);
        HttpServer server = GrizzlyHttpServerFactory.createHttpServer(baseUri, config);
        
        try {
            server.start();
            System.out.println("Server running at " + baseUri);
            System.out.println("Hit enter to stop it...");
            System.in.read();
            server.shutdownNow();
        } catch (IOException e) {
            System.err.println("Error starting Grizzly HTTP server: " + e.getMessage());
        }
    }
}