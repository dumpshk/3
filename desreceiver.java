import java.net.*;
import java.io.*;
import javax.crypto.*;
import javax.crypto.spec.*;

class Receiver {
    public static void main(String[] args) throws Exception {
        ServerSocket ss = new ServerSocket(5000);
        Socket s = ss.accept();
        SecretKey key = new SecretKeySpec("12345678".getBytes(), "DES");
        DataInputStream in = new DataInputStream(s.getInputStream());
        int len = in.readInt();
        byte[] enc = new byte[len];
        in.readFully(enc);
        Cipher c = Cipher.getInstance("DES");
        c.init(Cipher.DECRYPT_MODE, key);
        byte[] dec = c.doFinal(enc);
        System.out.println("Message = " + new String(dec));
        s.close();
        ss.close();
    }
}