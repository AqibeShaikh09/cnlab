/* Experiment 7:
 * Write a program to simulate Selective Repeat Modes of Sliding Window Protocol in peer to
 * peer mode and demonstrate the packets captured traces using Wireshark Packet Analyzer Tool
 * for peer to peer mode.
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
        boolean[] got = new boolean[1000];
        int expected = 0;
        String f;

        while ((f = in.readLine()) != null) {
            int i = Integer.parseInt(f);
            got[i] = true;
            System.out.println("Received frame " + i + (i > expected ? " (out of order, buffered)" : ""));
            while (got[expected]) expected++;       // deliver in order
            out.println(i);                         // individual ACK
        }
        ss.close();
    }
}
