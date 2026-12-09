/* Experiment 3:
 * Write a program for error detection and correction for 7/8 bits ASCII codes using Hamming
 * Codes or CRC. Demonstrate the packets captured traces using Wireshark Packet Analyzer Tool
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
        String code = new BufferedReader(new InputStreamReader(s.getInputStream())).readLine();
        System.out.println("Received : " + code);

        int[] h = new int[12];
        for (int i = 1; i <= 11; i++) h[i] = code.charAt(i - 1) - '0';

        int err = 0;                                // syndrome = error position
        for (int p = 1; p <= 8; p *= 2) {
            int x = 0;
            for (int i = 1; i <= 11; i++) if ((i & p) != 0) x ^= h[i];
            if (x == 1) err += p;
        }
        if (err == 0) System.out.println("No error");
        else {
            System.out.println("Error at position " + err + ", corrected");
            h[err] ^= 1;
        }

        String data = "";
        for (int i = 1; i <= 11; i++) if ((i & (i - 1)) != 0) data += h[i];
        System.out.println("Data bits: " + data + "  Character: " + (char) Integer.parseInt(data, 2));
        s.close();
        ss.close();
    }
}
