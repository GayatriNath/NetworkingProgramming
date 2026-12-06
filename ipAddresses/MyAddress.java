package ipAddresses;

import java.net.InetAddress;

public class MyAddress {
    public static void main(String[] args) {
        try {
            InetAddress me = InetAddress.getLocalHost();
            String dootedQuad = me.getHostAddress();
            System.out.println("My address is "+dootedQuad);
            
        } catch (Exception e) {
            System.out.println("Could not find the address of my own device");
        }
    }
    
}
