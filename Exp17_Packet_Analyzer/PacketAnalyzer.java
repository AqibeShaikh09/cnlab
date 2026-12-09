/* Experiment 17:
 * Write a program to analyze following packet formats captured through Wireshark for wired
 * Network. 1. Ethernet 2. IP 3. TCP 4. UDP
 */
// In Wireshark: capture on Ethernet, then File > Save As > "Wireshark/tcpdump - pcap" (.pcap, not .pcapng).
import java.nio.file.*;
import java.util.*;

public class PacketAnalyzer {
    static byte[] f;
    static int u8(int i) { return f[i] & 0xFF; }
    static int u16(int i) { return u8(i) << 8 | u8(i + 1); }
    static long u32(int i) { return (long) u16(i) << 16 | u16(i + 2); }
    static String ip(int i) { return u8(i) + "." + u8(i + 1) + "." + u8(i + 2) + "." + u8(i + 3); }
    static String mac(int i) {
        String m = "";
        for (int k = 0; k < 6; k++) m += String.format("%02X", u8(i + k)) + (k < 5 ? ":" : "");
        return m;
    }

    public static void main(String[] args) throws Exception {
        System.out.print("Enter .pcap file name: ");
        f = Files.readAllBytes(Paths.get(new Scanner(System.in).next()));
        int i = 24, no = 1;                         // skip 24-byte pcap file header

        while (i + 16 <= f.length) {
            int len = u8(i + 8) | u8(i + 9) << 8 | u8(i + 10) << 16 | u8(i + 11) << 24;
            int p = i + 16;                         // skip 16-byte packet record header
            System.out.println("\n----- Packet " + no++ + " -----");
            System.out.println("Ethernet: Dst MAC " + mac(p) + "  Src MAC " + mac(p + 6)
                    + "  Type 0x" + String.format("%04X", u16(p + 12)));

            if (u16(p + 12) == 0x0800) {            // IPv4
                int h = p + 14, ihl = (u8(h) & 15) * 4, proto = u8(h + 9);
                System.out.println("IP: Version " + (u8(h) >> 4) + "  Header " + ihl + " bytes  Total length "
                        + u16(h + 2) + "  ID " + u16(h + 4) + "  TTL " + u8(h + 8) + "  Protocol " + proto
                        + "  Checksum 0x" + String.format("%04X", u16(h + 10))
                        + "  Src " + ip(h + 12) + "  Dst " + ip(h + 16));
                int t = h + ihl;
                if (proto == 6)
                    System.out.println("TCP: Src port " + u16(t) + "  Dst port " + u16(t + 2) + "  Seq " + u32(t + 4)
                            + "  Ack " + u32(t + 8) + "  Header " + (u8(t + 12) >> 4) * 4 + " bytes  Flags 0x"
                            + String.format("%02X", u8(t + 13)) + "  Window " + u16(t + 14));
                if (proto == 17)
                    System.out.println("UDP: Src port " + u16(t) + "  Dst port " + u16(t + 2) + "  Length "
                            + u16(t + 4) + "  Checksum 0x" + String.format("%04X", u16(t + 6)));
            }
            i = p + len;
        }
    }
}
