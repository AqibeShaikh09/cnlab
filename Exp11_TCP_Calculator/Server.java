/* Experiment 11:
 * Write a program using TCP Berkeley socket primitives for wired/wireless network for
 * following. Demonstrate the packets captured traces using Wireshark/Fiddler for traffic
 * analysis tool in peer to peer mode. (a) Calculator (Arithmetic) (b) Calculator
 * (Trigonometry)
 */
// Calculator server (arithmetic + trigonometry). Run Server first, then Client.
import java.io.*;
import java.net.*;

public class Server {
    static double calc(String op, double a, double b) {
        switch (op) {
            case "+": return a + b;
            case "-": return a - b;
            case "*": return a * b;
            case "/": return a / b;
            case "sin": return Math.sin(Math.toRadians(a));   // degrees -> radians
            case "cos": return Math.cos(Math.toRadians(a));
            case "tan": return Math.tan(Math.toRadians(a));
        }
        return Double.NaN;
    }

    public static void main(String[] args) throws Exception {
        ServerSocket ss = new ServerSocket(5555);
        System.out.println("Calculator server ready");
        Socket s = ss.accept();
        BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
        PrintWriter out = new PrintWriter(s.getOutputStream(), true);
        String line;

        while ((line = in.readLine()) != null) {
            String[] t = line.trim().split(" ");
            double r;
            if (t.length == 3) r = calc(t[1], Double.parseDouble(t[0]), Double.parseDouble(t[2]));  // 12 + 5
            else r = calc(t[0], Double.parseDouble(t[1]), 0);                                      // sin 30
            String ans = Double.isNaN(r) || Double.isInfinite(r) ? "Error" : String.format("%.4f", r);
            System.out.println(line + " = " + ans);
            out.println(ans);
        }
        ss.close();
    }
}
