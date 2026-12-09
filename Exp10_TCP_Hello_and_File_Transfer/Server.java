/* Experiment 10:
 * Write a program using TCP Berkeley socket primitives for wired/wireless network for
 * following. Demonstrate the packets captured traces using Wireshark/Fiddler for traffic
 * analysis tool in peer to peer mode. (a) Say Hello to Each other (b) File transfer
 */
// (a) Say hello. Run Server first, then Client.
import java.io.*;
import java.net.*;

public class Server {
    public static void main(String[] args) throws Exception {
        ServerSocket ss = new ServerSocket(5555);
        System.out.println("Waiting for client...");
        Socket s = ss.accept();
        BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
        PrintWriter out = new PrintWriter(s.getOutputStream(), true);
        System.out.println("Client says: " + in.readLine());
        out.println("Hello from server");
        s.close();
        ss.close();
    }
}
