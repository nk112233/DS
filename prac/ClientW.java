import java.io.*;
import java.net.*;

public class ClientW{
    public static void main(String[] args){
    callService("http://localhost:8080/calc?a=10&b=6");
    }
    static void callService(String urlString){
        try{

            URL url = new URL(urlString);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            System.out.println(urlString + "->" + in.readLine());
            in.close();
        }
        catch(Exception e){
            System.out.println(e + e.getMessage());
        }
    }
}