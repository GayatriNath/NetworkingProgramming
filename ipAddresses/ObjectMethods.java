package ipAddresses;
import java.net.*;
public class ObjectMethods {
    public static void main(String[] args) throws UnknownHostException {
        InetAddress host1 = InetAddress.getByName("www.ibiblio.org");
        InetAddress host2 = InetAddress.getByName("helios.ibiblio.org");
        if(host1.equals(host2)){
            System.out.println("Both are same ");
        }else{
            System.out.println("Both are not same");
        }
    }
    
}
