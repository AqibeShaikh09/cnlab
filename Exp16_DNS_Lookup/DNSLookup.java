/* Experiment 16:
 * Write a program for DNS lookup. Given an IP address as input, it should return URL and
 * vice Versa.
 */
// Enter a name (www.google.com) to get its IP, or an IP (8.8.8.8) to get its name.
import java.net.*;
import java.util.*;

public class DNSLookup {
    public static void main(String[] args) {
        System.out.print("Enter URL or IP: ");
        String s = new Scanner(System.in).next();
        try {
            InetAddress a = InetAddress.getByName(s);
            if (Character.isDigit(s.charAt(0))) System.out.println("Host name : " + a.getHostName());
            else System.out.println("IP address: " + a.getHostAddress());
        } catch (UnknownHostException e) {
            System.out.println("Not found");
        }
    }
}
