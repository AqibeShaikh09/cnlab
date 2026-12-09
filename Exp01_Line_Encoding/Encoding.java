/* Experiment 1:
 * Write a program in C++/JAVA to implement - Unipolar NRZ, Polar NRZ, NRZ Inverted, Bipolar
 * Encoding, Manchester Encoding and Differential Manchester Encoding.
 */
// Run: javac Encoding.java && java Encoding
import java.util.*;

public class Encoding {
    static char flip(char x) { return x == '+' ? '-' : '+'; }

    public static void main(String[] args) {
        System.out.print("Enter bits: ");
        String bits = new Scanner(System.in).next();
        String uni = "", pol = "", nrzi = "", ami = "", man = "", dman = "";
        char n = '-', a = '-', d = '+';   // starting levels

        for (char c : bits.toCharArray()) {
            boolean one = (c == '1');
            uni += one ? "+ " : "0 ";
            pol += one ? "+ " : "- ";

            if (one) n = flip(n);                 // NRZ-I: flip on 1
            nrzi += n + " ";

            if (one) { a = flip(a); ami += a + " "; }   // AMI: 1s alternate
            else ami += "0 ";

            man += one ? "-+ " : "+- ";           // Manchester: 0 high->low, 1 low->high

            if (!one) d = flip(d);                // Diff. Manchester: 0 = flip at start
            dman += "" + d + flip(d) + " ";
            d = flip(d);                          // always flip in the middle
        }
        System.out.println("Bits                   : " + bits);
        System.out.println("Unipolar NRZ           : " + uni);
        System.out.println("Polar NRZ              : " + pol);
        System.out.println("NRZ Inverted           : " + nrzi);
        System.out.println("Bipolar (AMI)          : " + ami);
        System.out.println("Manchester             : " + man);
        System.out.println("Differential Manchester: " + dman);
    }
}
