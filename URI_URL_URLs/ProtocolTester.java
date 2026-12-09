package URI_URL_URLs;
import java.net.*;

public class ProtocolTester {
    public static void main(String[] args) {
        //http
        testProtocol("http://ww.adc.org");
        //httpss
        testProtocol("https://www.amazon.com/exec");
        //ftp
        testProtocol("ftp://ibilio.org/pub/languages/java/javafaq/");
        //smtp

        testProtocol("mailto elhro");
    }

    private static void testProtocol(String url) {
        try {
            URL u = new URL(url);
            System.out.println(u.getProtocol()+ "   Protocol  is supprted");
            
        } catch (Exception e) {
            String protocol = url.substring(0,url.indexOf(url));
            System.out.println(protocol+"Protocol not supported");
        }
    }
    
}
