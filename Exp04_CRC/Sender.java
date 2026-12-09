/* Experiment 4:
 * Write a program for error detection and correction using CRC. Demonstrate the packets
 * captured traces using Wireshark Packet Analyzer Tool for peer to peer mode.
 */
// Run Receiver first. For two PCs, replace "localhost" with the receiver PC's IP.
import java.io.*;
import java.net.*;
import java.util.*;

public class Sender {
    static String rem(String m, String g) {         // modulo-2 (XOR) division
        char[] a = m.toCharArray();
        for (int i = 0; i + g.length() <= a.length; i++)
            if (a[i] == '1')
                for (int j = 0; j < g.length(); j++)
                    a[i + j] = (a[i + j] == g.charAt(j)) ? '0' : '1';
        return new String(a, a.length - g.length() + 1, g.length() - 1);
    }

    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter data bits: ");
        String data = sc.next();
        System.out.print("Enter generator: ");
        String gen = sc.next();

        String padded = data;
        for (int i = 1; i < gen.length(); i++) padded += "0";   // append n-1 zeros
        String crc = rem(padded, gen);
        String code = data + crc;
        System.out.println("CRC (remainder): " + crc);
        System.out.println("Codeword       : " + code);

        System.out.print("Bit position to corrupt (0 = none): ");
        int e = sc.nextInt();
        char[] c = code.toCharArray();
        if (e > 0) c[e - 1] ^= 1;
        System.out.println("Sending        : " + new String(c));

        Socket s = new Socket("localhost", 5555);
        PrintWriter out = new PrintWriter(s.getOutputStream(), true);
        out.println(new String(c));
        out.println(gen);
        s.close();
    }
}
