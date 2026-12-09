/* Experiment 18:
 * Write a program using TCP Berkeley socket primitives for wired/wireless network for
 * Multithreaded chat. Demonstrate the packets captured traces using Wireshark/Fiddler for
 * traffic analysis tool in peer to peer mode.
 */
// For two PCs, replace "localhost" with the server PC's IP. Type exit to leave.
import java.io.*;
import java.net.*;
import java.util.*;

public class ChatClient {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        System.out.print("Your name: ");
        String name = sc.nextLine();
        Socket s = new Socket("localhost", 5555);
        BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
        PrintWriter out = new PrintWriter(s.getOutputStream(), true);

        new Thread(() -> {                          // receiving thread
            try {
                String m;
                while ((m = in.readLine()) != null) System.out.println(m);
            } catch (IOException e) { }
        }).start();

        while (true) {                              // main thread: sending
            String m = sc.nextLine();
            if (m.equals("exit")) break;
            out.println(name + ": " + m);
        }
        s.close();
    }
}
