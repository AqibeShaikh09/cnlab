/* Experiment 13:
 * Write a program using UDP Berkeley Sockets for wired/wireless network to enable file
 * transfer (Script, Text, Audio and Video one file each) between two machines. Demonstrate
 * the packets captured traces using Wireshark/Fiddler for traffic analysis tool in peer to
 * peer mode.
 */
// UDP file receiver. Run this first, then Sender once for each file. Stop with Ctrl+C.
import java.io.*;
import java.net.*;

public class Receiver {
    public static void main(String[] args) throws Exception {
        DatagramSocket ds = new DatagramSocket(5555);
        byte[] buf = new byte[4096];
        while (true) {
            System.out.println("Waiting for file...");
            DatagramPacket p = new DatagramPacket(buf, buf.length);
            ds.receive(p);                              // first packet = file name
            String name = "received_" + new String(buf, 0, p.getLength());
            FileOutputStream f = new FileOutputStream(name);
            while (true) {
                p = new DatagramPacket(buf, buf.length);
                ds.receive(p);
                if (p.getLength() == 0) break;          // empty packet = end of file
                f.write(buf, 0, p.getLength());
            }
            f.close();
            System.out.println("Saved as " + name);
        }
    }
}
