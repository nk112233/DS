import com.sun.net.httpserver.*;
import java.io.*;
import java.net.*;

public class Server{
    public static void main(String[] args) throws Exception {
        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);

        server.createContext("/calc", new HttpHandler(){
        public void handle(HttpExchange t) throws IOException{
           String [] params = t.getRequestURI().getQuery().split("&");
           Double a = Double.parseDouble(params[0].split("=")[1]);
           Double b = Double.parseDouble(params[1].split("=")[1]);
           sendResponse(t, "Sum is "+(a+b));
        }
        });

        server.createContext("/si", new HttpHandler(){
        public void handle(HttpExchange t) throws IOException{
            String [] params = t.getRequestURI().getQuery().split("&");
            Double p = Double.parseDouble(params[0].split("=")[1]);
            Double r = Double.parseDouble(params[1].split("=")[1]);
            Double time = Double.parseDouble(params[2].split("=")[1]);
            sendResponse(t, "Simple Interest : "+(p * r * time / 100));

        }
        });

        server.createContext("/hello", new HttpHandler(){
        public void handle(HttpExchange t) throws IOException{
            String name = t.getRequestURI().getQuery().split("=")[1];
            sendResponse(t,"Hello"+ name);
        }
        });

        server.createContext("/km",new HttpHandler(){
         public void handle(HttpExchange t) throws IOException{
            Double miles = Double.parseDouble(t.getRequestURI().getQuery().split("=")[1]);
            sendResponse(t, miles +"miles is : "+ (miles * 1.60934) +" km");
         }
        });
        

        server.start();
        System.out.println("WebService has started on port 8080....");
}
 static void sendResponse(HttpExchange t, String text) throws IOException{
           t.sendResponseHeaders(200, text.length());
           OutputStream os = t.getResponseBody();
           os.write(text.getBytes());
           os.close();
        }
      
}