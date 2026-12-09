/* Experiment 19:
 * Write a program using UDP Berkeley socket primitives for wired/wireless network for
 * Multithreaded chat. Demonstrate the packets captured traces using Wireshark/Fiddler for
 * traffic analysis tool in peer to peer mode.
 */
// Run in two terminals. 1st: my port 5555, friend port 5556. 2nd: my port 5556, friend port 5555.
// Friend IP = localhost on one PC, or the other PC's IP. Type exit to leave.
import java.io.*;
import java.net.*;
import java.util.*;

public class UDPChat {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        System.out.print("My port: ");
        int myPort = sc.nextInt();
        System.out.print("Friend IP: ");
        InetAddress ip = InetAddress.getByName(sc.next());
        System.out.print("Friend port: ");
        int friendPort = sc.nextInt();
        sc.nextLine();
        DatagramSocket ds = new DatagramSocket(myPort);

        new Thread(() -> {                          // receiving thread
            try {
                while (true) {
                    DatagramPacket p = new DatagramPacket(new byte[1024], 1024);
                    ds.receive(p);
                    System.out.println("Friend: " + new String(p.getData(), 0, p.getLength()));
                }
            } catch (IOException e) { }
        }).start();

        while (true) {                              // main thread: sending
            String m = sc.nextLine();
            if (m.equals("exit")) break;
            byte[] b = m.getBytes();
            ds.send(new DatagramPacket(b, b.length, ip, friendPort));
        }
        ds.close();
    }
}
