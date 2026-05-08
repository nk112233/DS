import com.sun.net.httpserver.*;
import java.io.*;
import java.net.*;

public class WebServiceServer {
    public static void main(String[] args) throws Exception {
        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);

        // 7.1 Calculator (Add)
        server.createContext("/calc", new HttpHandler() {
            public void handle(HttpExchange t) throws IOException {  // t -> client request
                String[] params = t.getRequestURI().getQuery().split("&");
                double a = Double.parseDouble(params[0].split("=")[1]); //"a=10" -> split("=") -> ["a", "10"] -> take 10
                double b = Double.parseDouble(params[1].split("=")[1]);
                sendResponse(t, "Sum is " + (a + b));  // t -> server response
            }
        });

        // 7.2 Simple Interest
        server.createContext("/si", new HttpHandler() {
            public void handle(HttpExchange t) throws IOException {
                String[] params = t.getRequestURI().getQuery().split("&");
                double p = Double.parseDouble(params[0].split("=")[1]);
                double r = Double.parseDouble(params[1].split("=")[1]);
                double time = Double.parseDouble(params[2].split("=")[1]);
                sendResponse(t, "Simple Interest is " + (p * r * time / 100));
            }
        });

        // 7.3 Hello User
        server.createContext("/hello", new HttpHandler() {
            public void handle(HttpExchange t) throws IOException {
                String name = t.getRequestURI().getQuery().split("=")[1];
                sendResponse(t, "Hello " + name);
            }
        });

        // 7.4 & 7.5 Miles to Km
        server.createContext("/km", new HttpHandler() {
            public void handle(HttpExchange t) throws IOException {
                double miles = Double.parseDouble(t.getRequestURI().getQuery().split("=")[1]);
                sendResponse(t, miles + " miles is " + (miles * 1.60934) + " km");
            }
        });

        server.start();
        System.out.println("Web Service Server started on port 8080...");
    }

    static void sendResponse(HttpExchange t, String text) throws IOException {
        t.sendResponseHeaders(200, text.length());
        OutputStream os = t.getResponseBody();
        os.write(text.getBytes());
        os.close();
    }
}
