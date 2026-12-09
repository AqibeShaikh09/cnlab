/* Experiment 5:
 * Write a program to simulate One Bit ARQ of Sliding Window Protocol in peer to peer mode
 * and demonstrate the packets captured traces using Wireshark Packet Analyzer Tool for peer
 * to peer mode.
 */
// Run this first, then run Sender.
import java.io.*;
import java.net.*;
import java.util.*;

public class Receiver {
    public static void main(String[] args) throws Exception {
        ServerSocket ss = new ServerSocket(5555);
        System.out.println("Waiting for sender...");
        Socket s = ss.accept();
        BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
        PrintWriter out = new PrintWriter(s.getOutputStream(), true);
        Random r = new Random();
        int expected = 0;
        String f;

        while ((f = in.readLine()) != null) {
            int seq = Integer.parseInt(f);
            if (seq == expected) {
                System.out.println("Received frame seq " + seq);
                expected ^= 1;
            } else System.out.println("Duplicate frame seq " + seq + " discarded");

            if (r.nextInt(4) == 0) System.out.println("ACK " + seq + " LOST");
            else out.println(seq);
        }
        ss.close();
    }
}
