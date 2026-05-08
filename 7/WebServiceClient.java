import java.io.*;
import java.net.*;

public class WebServiceClient {
    public static void main(String[] args) {
        System.out.println("Starting Client...");

        callService("http://localhost:8080/calc?a=10&b=5");
        callService("http://localhost:8080/si?p=1000&r=5&t=2");
        callService("http://localhost:8080/hello?name=Alice");
        callService("http://localhost:8080/km?miles=10");
        callService("http://localhost:8080/km?miles=26.2");
    }

    static void callService(String urlStr) {
        try {
            URL url = new URL(urlStr);  //URL string -> URL object
            HttpURLConnection conn = (HttpURLConnection) url.openConnection(); //client -> server connection
            BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream())); // reads text easily <-  converts byte-> text <- gets data from server
            System.out.println(urlStr + " -> " + in.readLine()); //http://localhost:8080/calc?a=10&b=5 -> Sum is 15
            in.close();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
