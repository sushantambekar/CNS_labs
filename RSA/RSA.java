
// import java.util.*;
// import java.math.BigInteger;
// class RSA {
//  public static void main(String[] args) {
//  Scanner sc = new Scanner(System.in);
//  System.out.print("Enter value of p: ");
//  BigInteger p = sc.nextBigInteger();
//  System.out.print("Enter value of q: ");
//  BigInteger q = sc.nextBigInteger();
//  BigInteger n = p.multiply(q);
//  BigInteger phi = p.subtract(BigInteger.ONE).multiply(q.subtract(BigInteger.ONE));
//  System.out.print("Enter value of e (public key): ");
//  BigInteger e = sc.nextBigInteger();
//  BigInteger d = e.modInverse(phi);
//  System.out.println("\nPublic Key: (" + e + ", " + n + ")");
//  System.out.println("Private Key: (" + d + ", " + n + ")");
//  System.out.print("\nEnter message (number): ");
//  BigInteger msg = sc.nextBigInteger();
//  BigInteger cipher = msg.modPow(e, n);
//  System.out.println("Encrypted message: " + cipher);
//  BigInteger plain = cipher.modPow(d, n);
//  System.out.println("Decrypted message: " + plain);
//  }
// } 

import java.util.*;

public class RSA {
    // Extended Euclidean: returns [x, y, gcd] such that a*x + b*y = gcd
    static long[] egcd(long a, long b) {
        if (b == 0) return new long[]{1, 0, a};
        long[] r = egcd(b, a % b);
        long x = r[0], y = r[1], g = r[2];
        return new long[]{ y, x - (a / b) * y, g };
    }

    // modular inverse of a mod m, or -1 if it doesn't exist
    static long modInverse(long a, long m) {
        a %= m; if (a < 0) a += m;
        long[] res = egcd(a, m);
        long g = res[2];
        if (g != 1) return -1;            // inverse doesn't exist
        long x = res[0];
        x %= m;
        if (x < 0) x += m;
        return x;
    }

    // fast modular exponentiation: base^exp % mod
    static long modPow(long base, long exp, long mod) {
        base %= mod;
        if (base < 0) base += mod;
        long result = 1 % mod;
        while (exp > 0) {
            if ((exp & 1) == 1) result = (result * base) % mod;
            base = (base * base) % mod;
            exp >>= 1;
        }
        return result;
    }

    // gcd
    static long gcd(long a, long b) {
        while (b != 0) {
            long t = a % b;
            a = b;
            b = t;
        }
        return Math.abs(a);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter prime p (small): ");
        long p = sc.nextLong();

        System.out.print("Enter prime q (small): ");
        long q = sc.nextLong();

        long n = p * q;
        long phi = (p - 1) * (q - 1);

        System.out.println("n = p * q = " + n);
        System.out.println("phi(n) = " + phi);

        System.out.print("Enter public exponent e (1 < e < phi, gcd(e,phi)=1): ");
        long e = sc.nextLong();

        if (gcd(e, phi) != 1) {
            System.out.println("Invalid e: gcd(e, phi) != 1. Choose another e.");
            return;
        }

        long d = modInverse(e, phi);
        if (d == -1) {
            System.out.println("Modular inverse for e doesn't exist. Abort.");
            return;
        }

        System.out.println("\nPublic Key (e, n): (" + e + ", " + n + ")");
        System.out.println("Private Key (d, n): (" + d + ", " + n + ")");

        System.out.print("\nEnter message (integer m, 0 <= m < n): ");
        long m = sc.nextLong();
        if (m < 0 || m >= n) {
            System.out.println("Message must satisfy 0 <= m < n.");
            return;
        }

        long cipher = modPow(m, e, n);
        System.out.println("Encrypted (cipher) = m^e mod n = " + cipher);

        long plain = modPow(cipher, d, n);
        System.out.println("Decrypted (plain) = cipher^d mod n = " + plain);

        sc.close();
    }
}
