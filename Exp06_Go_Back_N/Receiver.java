/* Experiment 6:
 * Write a program to simulate Go back N of Sliding Window Protocol in peer to peer mode and
 * demonstrate the packets captured traces using Wireshark Packet Analyzer Tool for peer to
 * peer mode.
 */
// Run this first, then run Sender.
import java.io.*;
import java.net.*;

public class Receiver {
    public static void main(String[] args) throws Exception {
        ServerSocket ss = new ServerSocket(5555);
        System.out.println("Waiting for sender...");
        Socket s = ss.accept();
        BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
        PrintWriter out = new PrintWriter(s.getOutputStream(), true);
        int expected = 0;
        String f;

        while ((f = in.readLine()) != null) {
            int i = Integer.parseInt(f);
            if (i == expected) {
                System.out.println("Received frame " + i);
                expected++;
            } else System.out.println("Frame " + i + " out of order, discarded");
            out.println(expected - 1);              // cumulative ACK = last in-order frame
        }
        ss.close();
    }
}
