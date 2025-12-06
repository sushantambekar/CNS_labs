import java.util.*;

class DH {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter prime number (q): ");
        int q = sc.nextInt();

        System.out.print("Enter primitive root of q (alpha): ");
        int alpha = sc.nextInt();

        System.out.print("Enter private key for A: ");
        int Xa = sc.nextInt();

        System.out.print("Enter private key for B: ");
        int Xb = sc.nextInt();

        int A = (int) Math.pow(alpha, Xa) % q;
        int B = (int) Math.pow(alpha, Xb) % q;
        
        int keyA = (int) Math.pow(B, Xa) % q;
        int keyB = (int) Math.pow(A, Xb) % q;

        System.out.println("Public key of A: " + A);
        System.out.println("Public key of B: " + B);
        System.out.println("Secret key for A: " + keyA);
        System.out.println("Secret key for B: " + keyB);
    }
}