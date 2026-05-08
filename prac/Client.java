import java.rmi.*;
import java.util.Scanner;


public class Client{
    public static void main(String[] args){
        try{

        
        String serverURL = "rmi://localhost/Server";
        ServerIntf serInt = (ServerIntf) Naming.lookup(serverURL);

        Scanner sc = new Scanner(System.in);

        int num1 = sc.nextInt();
        int num2= sc.nextInt();

        System.out.println("Sum is : " + serInt.Addition(num1 , num2));
        }
        catch(Exception e){
            System.out.println("Error : " + e.getMessage());
        }

    }
}