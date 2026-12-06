
package ipAddresses;
import  java.net.*;
public class ComparingIPV4andV6 {
    public static void main(String[] args) {
         try {
            InetAddress me = InetAddress.getLocalHost();
            String dootedQuad = me.getHostAddress();
            System.out.println("My address is "+dootedQuad);

            byte [] address = me.getAddress();
            if(address.length == 4){
                System.out.println("This is IPV4 Address");
            }else if(address.length == 6){
                System.out.println("This is IPV6 ADDRESS");
            }else{
                System.out.println("None ");
            }
            
        } catch (Exception e) {
            System.out.println("Could not find the address of my own device");
        }




    
    
    }

}