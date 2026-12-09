/* Experiment 5:
 * Write a program to simulate One Bit ARQ of Sliding Window Protocol in peer to peer mode
 * and demonstrate the packets captured traces using Wireshark Packet Analyzer Tool for peer
 * to peer mode.
 */
// One-bit sliding window (Stop-and-Wait). Run Receiver first.
// For two PCs, replace "localhost" with the receiver PC's IP.
import java.io.*;
import java.net.*;
import java.util.*;

public class Sender {
    public static void main(String[] args) throws Exception {
        Socket s = new Socket("localhost", 5555);
        s.setSoTimeout(2000);                       // 2-second timer
        PrintWriter out = new PrintWriter(s.getOutputStream(), true);
        BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
        System.out.print("Number of frames: ");
        int n = new Scanner(System.in).nextInt();
        Random r = new Random();

        for (int i = 0; i < n; i++) {
            int seq = i % 2;                        // sequence numbers 0,1,0,1...
            while (true) {
                if (r.nextInt(4) == 0) System.out.println("Frame " + i + " (seq " + seq + ") LOST");
                else {
                    out.println(seq);
                    System.out.println("Sent frame " + i + " (seq " + seq + ")");
                }
                try {
                    System.out.println("ACK " + in.readLine() + " received");
                    break;
                } catch (SocketTimeoutException e) {
                    System.out.println("Timeout! Resending frame " + i);
                }
            }
        }
        s.close();
    }
}
