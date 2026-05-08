import java.rmi.*;

public class Server{
    public static void main(String[] args){

        try{
            ServerImpl simp = new ServerImpl();
            Naming.rebind("Server" , simp);
        }
        catch(Exception e){
            System.out.println("Error " + e.getMessage());
        }

    }
}