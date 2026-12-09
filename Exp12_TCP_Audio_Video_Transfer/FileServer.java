/* Experiment 12:
 * Write a program using TCP Berkeley socket primitives for wired/wireless network for
 * following. Demonstrate the packets captured traces using Wireshark/Fiddler for traffic
 * analysis tool in peer to peer mode. (a) Audio file transfer (b) Video file transfer
 */
// Audio/video transfer (send a .mp3, then a .mp4). Run FileServer first, then FileClient.
import java.io.*;
import java.net.*;

public class FileServer {
    public static void main(String[] args) throws Exception {
        ServerSocket ss = new ServerSocket(5555);
        System.out.println("Waiting for file...");
        Socket s = ss.accept();
        DataInputStream in = new DataInputStream(s.getInputStream());
        String name = "received_" + in.readUTF();   // file name comes first
        FileOutputStream f = new FileOutputStream(name);
        byte[] buf = new byte[4096];
        int n;
        while ((n = in.read(buf)) != -1) f.write(buf, 0, n);   // until client closes
        f.close();
        s.close();
        ss.close();
        System.out.println("Saved as " + name);
    }
}
