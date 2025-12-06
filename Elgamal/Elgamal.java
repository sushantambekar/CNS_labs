import java.math.BigInteger;
import java.util.*;

public class Elgamal {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // INPUTS
        System.out.print("Enter prime q: ");
        BigInteger q = sc.nextBigInteger();

        System.out.print("Enter alpha: ");
        BigInteger alpha = sc.nextBigInteger();

        System.out.print("Enter private key Xa: ");
        BigInteger Xa = sc.nextBigInteger();

        System.out.print("Enter message m: ");
        BigInteger m = sc.nextBigInteger();

        System.out.print("Enter random k: ");
        BigInteger k = sc.nextBigInteger();

        BigInteger qMinus1 = q.subtract(BigInteger.ONE);

        BigInteger Ya = alpha.modPow(Xa, q);

        BigInteger r = alpha.modPow(k, q);   

        BigInteger kInv = k.modInverse(qMinus1);  

        BigInteger temp = m.subtract(Xa.multiply(r));
        BigInteger s = kInv.multiply(temp).mod(qMinus1);  

        BigInteger V1 = alpha.modPow(m, q);  
        BigInteger V2 = (Ya.modPow(r, q).multiply(r.modPow(s, q))).mod(q);

        System.out.println("\n----- ElGamal Signature -----");
        System.out.println("q = " + q);
        System.out.println("alpha = " + alpha);
        System.out.println("Xa = " + Xa);
        System.out.println("Ya = " + Ya);

        System.out.println("\nSignature:");
        System.out.println("r (C1) = " + r);
        System.out.println("s (C2) = " + s);

        System.out.println("\nVerification:");
        System.out.println("V1 = " + V1);
        System.out.println("V2 = " + V2);

        if (V1.equals(V2))
            System.out.println("✔ Signature Verified Successfully");
        else
            System.out.println("✘ Signature Verification Failed");
    }
}
