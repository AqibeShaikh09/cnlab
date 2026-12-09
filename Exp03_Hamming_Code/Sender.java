/* Experiment 3:
 * Write a program for error detection and correction for 7/8 bits ASCII codes using Hamming
 * Codes or CRC. Demonstrate the packets captured traces using Wireshark Packet Analyzer Tool
 * for peer to peer mode.
 */
// Run Receiver first. For two PCs, replace "localhost" with the receiver PC's IP.
import java.io.*;
import java.net.*;
import java.util.*;

public class Sender {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a character: ");
        char ch = sc.next().charAt(0);
        String data = String.format("%7s", Integer.toBinaryString(ch)).replace(' ', '0');
        System.out.println("7-bit ASCII : " + data);

        int[] h = new int[12];                      // positions 1..11
        for (int i = 1, j = 0; i <= 11; i++)
            if ((i & (i - 1)) != 0)                 // not a power of 2 -> data bit
                h[i] = data.charAt(j++) - '0';
        for (int p = 1; p <= 8; p *= 2)             // parity bits 1, 2, 4, 8 (even parity)
            for (int i = 1; i <= 11; i++)
                if ((i & p) != 0 && i != p) h[p] ^= h[i];

        String code = "";
        for (int i = 1; i <= 11; i++) code += h[i];
        System.out.println("Hamming code: " + code);

        System.out.print("Bit position to corrupt (1-11, 0 = none): ");
        int e = sc.nextInt();
        char[] c = code.toCharArray();
        if (e > 0) c[e - 1] ^= 1;                   // '0' <-> '1'
        System.out.println("Sending     : " + new String(c));

        Socket s = new Socket("localhost", 5555);
        new PrintWriter(s.getOutputStream(), true).println(new String(c));
        s.close();
    }
}
