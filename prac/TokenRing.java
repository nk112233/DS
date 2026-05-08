import java.util.*;

public class TokenRing {
    public static void main(String[] args){
        
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        System.out.println("Ring:");

        for(int i = 0 ; i<n ;i++){
            System.out.print(i + "->");
        }
        System.out.println(0);

        int token = 0;
        int choice = 1;


        do{

            System.out.println("Enter Sender : ");
            int sender = sc.nextInt();
            System.out.println("Enter Receiver : ");
            int recv = sc.nextInt();
            sc.nextLine();
            System.out.println("Enter data : ");
            String data = sc.nextLine();
            System.out.println("Token Passing : \n");
            while(token != sender){

                System.out.print(token + "->");
                token = (token+1)%n;

            }

            System.out.println(sender);

            
            System.out.println("Entering Critical Section : " + "Process " + sender);
            System.out.println("Sending Data" + data);

            int i = sender;

            while(i != recv){

                System.out.println("Data forwarded by" + i + "to" + (i+1)%n);
                i = (i+1)%n;
            }

            System.out.println("Receiver " + recv + "received data : " + data);
            System.out.println("Process" + sender + "Exits Critical Section");

            token = (sender+1)%n;

            System.out.println("press 1 to continue 0 to stop");
            choice = sc.nextInt();



        } while (choice == 1);
    }
}