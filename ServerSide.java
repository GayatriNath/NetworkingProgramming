import java.net.*;
import java.io.*;

public class ServerSide {
    public static void main(String[] args) throws IOException {
        ServerSocket ss = new ServerSocket(5000);
        Socket s = ss.accept();
        System.out.println("Client Connected ");
        DataInputStream dis = new DataInputStream(s.getInputStream());
        String str = (String)dis.readUTF();
        System.out.println("Message = "+str);
          DataOutputStream dout =
                new DataOutputStream(s.getOutputStream());

        dout.writeUTF("Hello Client to you too");
     
        ss.close();

    }
    
}
