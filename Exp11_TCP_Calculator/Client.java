/* Experiment 11:
 * Write a program using TCP Berkeley socket primitives for wired/wireless network for
 * following. Demonstrate the packets captured traces using Wireshark/Fiddler for traffic
 * analysis tool in peer to peer mode. (a) Calculator (Arithmetic) (b) Calculator
 * (Trigonometry)
 */
// Calculator client. For two PCs, replace "localhost" with the server PC's IP.
import java.io.*;
import java.net.*;
import java.util.*;

public class Client {
    public static void main(String[] args) throws Exception {
        Socket s = new Socket("localhost", 5555);
        BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
        PrintWriter out = new PrintWriter(s.getOutputStream(), true);
        Scanner sc = new Scanner(System.in);
        System.out.println("Examples: 12 + 5   7 / 2   sin 30   tan 45   (type exit to quit)");

        while (true) {
            System.out.print("> ");
            String q = sc.nextLine();
            if (q.equals("exit")) break;
            out.println(q);
            System.out.println("Answer: " + in.readLine());
        }
        s.close();
    }
}
