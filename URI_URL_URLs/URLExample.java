package URI_URL_URLs;

import java.net.MalformedURLException;
import java.net.URL;

public class URLExample {
    public static void main(String[] args) {
        URL url;
        try {
            url = new URL("https://www.google.com");
             System.out.println("Protocol :"+url.getProtocol());
        System.out.println("Host : "+url.getHost());
        System.out.println("Port :"+url.getPort());
        } catch (MalformedURLException e) {
            
            e.printStackTrace();
        }
       
    }
    
}
