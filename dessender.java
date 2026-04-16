import java.net.*;
import java.io.*;
import javax.crypto.*;
import javax.crypto.spec.*;
class Main {
    public static void main(String[] args) throws Exception{
        Socket s= new Socket("localhost", 5000);
        String msg="HELLO";
    
        SecretKey key= new SecretKeySpec("12345678".getBytes(),"DES");
        Cipher c= Cipher.getInstance("DES");
        c.init(Cipher.ENCRYPT_MODE,key);
        byte[] enc=c.doFinal(msg.getBytes());
        DataOutputStream out = new DataOutputStream(s.getOutputStream());
        out.writeInt(enc.length);
        out.write(enc);
       s.close();
    }
}