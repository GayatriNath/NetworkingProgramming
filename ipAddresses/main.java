package ipAddresses;
import java.net.*;
import java.util.*;
public class main {
    public static void main(String[] args) throws UnknownHostException {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Domain Name");
        String name = sc.next();
       InetAddress Address = InetAddress.getByName("name");
       
       
         InetAddress mydevicAddress = InetAddress.getByName("192.168.1.143");
       System.out.println(mydevicAddress.getHostName());

         
    }
   
    

    
}
