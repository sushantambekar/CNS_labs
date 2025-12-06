import java.util.*;

class RC4 {

    static int[] S = new int[8];  

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Key: ");
        String key = sc.nextLine();

        System.out.print("Enter Plaintext: ");
        String pt = sc.nextLine();

        init(key);
        String ct = rc4(pt);
        System.out.println("Ciphertext: " + ct);

        init(key);
        String dt = rc4(ct);
        System.out.println("Decrypted Text: " + dt);
    }

    // Key Scheduling Algorithm (KSA)
    static void init(String key) {
        int j = 0;

        // Initialize S with 0–7
        for (int i = 0; i < 8; i++)
            S[i] = i;

        // Mix S using key
        for (int i = 0; i < 8; i++) {
            j = (j + S[i] + key.charAt(i % key.length())) % 8;

            // swap S[i] and S[j]
            int temp = S[i];
            S[i] = S[j];
            S[j] = temp;
        }
    }

    // PRGA – encrypt/decrypt (same function)
    static String rc4(String text) {

        int i = 0, j = 0;
        StringBuilder out = new StringBuilder();

        for (int n = 0; n < text.length(); n++) {

            i = (i + 1) % 8;
            j = (j + S[i]) % 8;

            // swap S[i] and S[j]
            int temp = S[i];
            S[i] = S[j];
            S[j] = temp;

            int t = (S[i] + S[j]) % 8;
            int k = S[t];   // keystream byte (0–7)

            // XOR must use k in full range
            char ch = (char)(text.charAt(n) ^ k);
            out.append(ch);
        }

        return out.toString();
    }
}
