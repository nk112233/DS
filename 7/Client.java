import java.io.*;
import java.net.*;

public class Client{
    public static void main(String [] args){
       callService("http://localhost:8080/calc?a=10&b=6");
       callService("http://localhost:8080/si?p=1000&r=5&t=2");
       callService("http://localhost:8080/hello?name=Apurva");
       callService("http://localhost:8080/km?miles=5");
    }

    static void callService(String urlString){
        try{
            URL url = new URL(urlString);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            System.out.println(urlString+" -> "+in.readLine());
            in.close();
        }
        catch(Exception e){
            System.out.println("Error : "+e.getMessage());
        }
    }
}