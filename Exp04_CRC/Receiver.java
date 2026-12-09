/* Experiment 4:
 * Write a program for error detection and correction using CRC. Demonstrate the packets
 * captured traces using Wireshark Packet Analyzer Tool for peer to peer mode.
 */
// Run this first, then run Sender.
import java.io.*;
import java.net.*;

public class Receiver {
    static String rem(String m, String g) {         // modulo-2 (XOR) division
        char[] a = m.toCharArray();
        for (int i = 0; i + g.length() <= a.length; i++)
            if (a[i] == '1')
                for (int j = 0; j < g.length(); j++)
                    a[i + j] = (a[i + j] == g.charAt(j)) ? '0' : '1';
        return new String(a, a.length - g.length() + 1, g.length() - 1);
    }

    public static void main(String[] args) throws Exception {
        ServerSocket ss = new ServerSocket(5555);
        System.out.println("Waiting for sender...");
        Socket s = ss.accept();
        BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
        String code = in.readLine(), gen = in.readLine();
        String r = rem(code, gen);
        System.out.println("Received : " + code);
        System.out.println("Remainder: " + r);
        if (r.contains("1")) System.out.println("Error detected! Ask sender to resend.");
        else System.out.println("No error. Data = " + code.substring(0, code.length() - gen.length() + 1));
        s.close();
        ss.close();
    }
}
