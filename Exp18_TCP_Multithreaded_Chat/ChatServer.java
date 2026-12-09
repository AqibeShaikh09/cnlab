/* Experiment 18:
 * Write a program using TCP Berkeley socket primitives for wired/wireless network for
 * Multithreaded chat. Demonstrate the packets captured traces using Wireshark/Fiddler for
 * traffic analysis tool in peer to peer mode.
 */
// Run ChatServer first, then ChatClient in 2-3 terminals.
import java.io.*;
import java.net.*;
import java.util.*;

public class ChatServer {
    static List<PrintWriter> clients = new ArrayList<>();

    public static void main(String[] args) throws Exception {
        ServerSocket ss = new ServerSocket(5555);
        System.out.println("Chat server started");
        while (true) {
            Socket s = ss.accept();
            PrintWriter out = new PrintWriter(s.getOutputStream(), true);
            synchronized (clients) { clients.add(out); }

            new Thread(() -> {                      // one thread per client
                try {
                    BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
                    String msg;
                    while ((msg = in.readLine()) != null) {
                        System.out.println(msg);
                        synchronized (clients) {    // send to everyone else
                            for (PrintWriter c : clients) if (c != out) c.println(msg);
                        }
                    }
                } catch (IOException e) { }
                synchronized (clients) { clients.remove(out); }
            }).start();
        }
    }
}
