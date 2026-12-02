package ipAddresses;
import java.io.IOException;
import java.net.*;
public class TReachbility {
    public static void main(String[] args) {
        try{
            InetAddress address = InetAddress.getByName("8.8.8.8");
            boolean isReachable = address.isReachable(1000); //timeout is 1000 millisecond
            if(isReachable){
                System.out.println("The device is reachable");
            } else{
                System.out.println("The device is not reachable within the timeout");
            }

        }catch(IOException e){    
            System.out.println("An error occured"+e.getMessage());
        }
    }
    
}
