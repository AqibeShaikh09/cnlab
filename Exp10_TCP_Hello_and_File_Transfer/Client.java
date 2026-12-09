/* Experiment 10:
 * Write a program using TCP Berkeley socket primitives for wired/wireless network for
 * following. Demonstrate the packets captured traces using Wireshark/Fiddler for traffic
 * analysis tool in peer to peer mode. (a) Say Hello to Each other (b) File transfer
 */
// (a) Say hello. For two PCs, replace "localhost" with the server PC's IP.
import java.io.*;
import java.net.*;

public class Client {
    public static void main(String[] args) throws Exception {
        Socket s = new Socket("localhost", 5555);
        BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
        PrintWriter out = new PrintWriter(s.getOutputStream(), true);
        out.println("Hello from client");
        System.out.println("Server says: " + in.readLine());
        s.close();
    }
}
