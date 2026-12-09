/* Experiment 13:
 * Write a program using UDP Berkeley Sockets for wired/wireless network to enable file
 * transfer (Script, Text, Audio and Video one file each) between two machines. Demonstrate
 * the packets captured traces using Wireshark/Fiddler for traffic analysis tool in peer to
 * peer mode.
 */
// UDP file sender. For two PCs, replace "localhost" with the receiver PC's IP.
import java.io.*;
import java.net.*;
import java.util.*;

public class Sender {
    public static void main(String[] args) throws Exception {
        System.out.print("File to send: ");
        String name = new Scanner(System.in).nextLine();
        DatagramSocket ds = new DatagramSocket();
        InetAddress ip = InetAddress.getByName("localhost");

        byte[] nm = new File(name).getName().getBytes();
        ds.send(new DatagramPacket(nm, nm.length, ip, 5555));      // file name first

        FileInputStream f = new FileInputStream(name);
        byte[] buf = new byte[4096];
        int n;
        while ((n = f.read(buf)) != -1) {
            ds.send(new DatagramPacket(buf, n, ip, 5555));
            Thread.sleep(1);                        // slow down so packets aren't dropped
        }
        ds.send(new DatagramPacket(buf, 0, ip, 5555));             // empty packet = end
        f.close();
        ds.close();
        System.out.println("File sent");
    }
}
