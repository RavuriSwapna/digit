package digit;

public class firstdigitb3 { 
    public static int firstdigitb3(int n) {
        n = Math.abs(n);  // handle negative numbers
        while (n >= 10) {
            n /= 10;  // remove last digit until only the first digit remains
        }
        return n;
    }
}
