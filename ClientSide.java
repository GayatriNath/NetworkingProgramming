import java.net.*;
import java.io.*;

public class ClientSide {
    public static void main(String[] args) throws IOException {
        Socket s = new Socket("192.168.1.144", 4999);

        DataOutputStream dout =
                new DataOutputStream(s.getOutputStream());

        dout.writeUTF("Hello Pramisha");
                DataInputStream dis = new DataInputStream(s.getInputStream());
        String str = (String)dis.readUTF();
        System.out.println("Message = "+str);
        dout.flush();
          

        dout.writeUTF("How are you  Pramisha");
             

        dout.close();
        s.close();
    }
}