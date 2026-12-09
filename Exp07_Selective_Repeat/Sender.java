/* Experiment 7:
 * Write a program to simulate Selective Repeat Modes of Sliding Window Protocol in peer to
 * peer mode and demonstrate the packets captured traces using Wireshark Packet Analyzer Tool
 * for peer to peer mode.
 */
// Selective Repeat. Run Receiver first. For two PCs, replace "localhost" with the receiver PC's IP.
import java.io.*;
import java.net.*;
import java.util.*;

public class Sender {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        System.out.print("Total frames: ");
        int n = sc.nextInt();
        System.out.print("Window size: ");
        int w = sc.nextInt();
        System.out.print("Frame to lose: ");
        int lost = sc.nextInt();

        Socket s = new Socket("localhost", 5555);
        PrintWriter out = new PrintWriter(s.getOutputStream(), true);
        BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));

        boolean[] acked = new boolean[n];
        int base = 0;
        while (base < n) {
            int end = Math.min(base + w, n), sent = 0;
            for (int i = base; i < end; i++) {
                if (acked[i]) continue;             // send only frames not yet ACKed
                if (i == lost) {
                    System.out.println("Frame " + i + " LOST");
                    lost = -1;
                } else {
                    out.println(i);
                    System.out.println("Sent frame " + i);
                    sent++;
                }
            }
            for (int k = 0; k < sent; k++) {
                int a = Integer.parseInt(in.readLine());
                System.out.println("ACK " + a + " received");
                acked[a] = true;
            }
            for (int i = base; i < end; i++)
                if (!acked[i]) System.out.println("Timeout! Resending only frame " + i);
            while (base < n && acked[base]) base++; // slide window
        }
        s.close();
    }
}
