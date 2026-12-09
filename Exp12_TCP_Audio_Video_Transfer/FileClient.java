/* Experiment 12:
 * Write a program using TCP Berkeley socket primitives for wired/wireless network for
 * following. Demonstrate the packets captured traces using Wireshark/Fiddler for traffic
 * analysis tool in peer to peer mode. (a) Audio file transfer (b) Video file transfer
 */
// Audio/video transfer. For two PCs, replace "localhost" with the server PC's IP.
import java.io.*;
import java.net.*;
import java.util.*;

public class FileClient {
    public static void main(String[] args) throws Exception {
        System.out.print("File to send: ");
        String name = new Scanner(System.in).nextLine();
        Socket s = new Socket("localhost", 5555);
        DataOutputStream out = new DataOutputStream(s.getOutputStream());
        out.writeUTF(new File(name).getName());     // send file name first
        FileInputStream f = new FileInputStream(name);
        byte[] buf = new byte[4096];
        int n;
        while ((n = f.read(buf)) != -1) out.write(buf, 0, n);
        f.close();
        s.close();
        System.out.println("File sent");
    }
}
