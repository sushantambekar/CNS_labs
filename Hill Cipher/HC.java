import java.util.*;

public class HC {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter matrix size n: ");
        int n = sc.nextInt();

        int[][] key = new int[n][n];
        System.out.println("Enter " + (n * n) + " integers for " + n + "x" + n + " key matrix:");
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                key[i][j] = sc.nextInt();

        sc.nextLine();
        System.out.print("Enter Plaintext: ");
        String pt = sc.nextLine().toUpperCase().replaceAll("[^A-Z]", "");

        String ct = encrypt(pt, key, n);
        System.out.println("Encrypted: " + ct);

        String dt = decrypt(ct, key, n);
        System.out.println("Decrypted: " + dt);
    }

    public static String encrypt(String pt, int[][] key, int n) {

        while (pt.length() % n != 0)
            pt += "X"; // padding

        StringBuilder ct = new StringBuilder();

        for (int i = 0; i < pt.length(); i += n) {

            int[] p = new int[n];
            for (int j = 0; j < n; j++)
                p[j] = pt.charAt(i + j) - 'A';

            int[] c = multiplyMatrix(key, p, n);

            for (int x : c)
                ct.append((char) (x + 'A'));
        }
        return ct.toString();
    }

    public static String decrypt(String ct, int[][] key, int n) {

        int det = determinant(key, n) % 26;
        if (det < 0)
            det += 26;

        int invDet = modInverse(det, 26);

        int[][] adj = adjoint(key, n);
        int[][] invKey = new int[n][n];

        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++) {
                invKey[i][j] = (adj[i][j] * invDet) % 26;
                if (invKey[i][j] < 0)
                    invKey[i][j] += 26;
            }

        StringBuilder pt = new StringBuilder();

        for (int i = 0; i < ct.length(); i += n) {

            int[] c = new int[n];
            for (int j = 0; j < n; j++)
                c[j] = ct.charAt(i + j) - 'A';

            int[] p = multiplyMatrix(invKey, c, n);

            for (int x : p)
                pt.append((char) (x + 'A'));
        }

        while (pt.length() > 0 && pt.charAt(pt.length() - 1) == 'X')
            pt.deleteCharAt(pt.length() - 1);

        return pt.toString();
    }

    public static int[] multiplyMatrix(int[][] m, int[] v, int n) {
        int[] result = new int[n];
        for (int i = 0; i < n; i++) {
            int sum = 0;
            for (int j = 0; j < n; j++)
                sum += m[i][j] * v[j];
            result[i] = sum % 26;
        }
        return result;
    }

    public static int modInverse(int a, int m) {
        a = a % m;
        for (int x = 1; x < m; x++)
            if ((a * x) % m == 1)
                return x;
        return -1;
    }

    public static int determinant(int[][] a, int n) {
        if (n == 2)
            return a[0][0] * a[1][1] - a[0][1] * a[1][0];

        int det = 0;
        int sign = 1;

        for (int col = 0; col < n; col++) {
            det += sign * a[0][col] * determinant(minor(a, 0, col, n), n - 1);
            sign = -sign;
        }
        return det;
    }

    public static int[][] adjoint(int[][] a, int n) {
        int[][] adj = new int[n][n];

        if (n == 2) {
            adj[0][0] = a[1][1];
            adj[1][1] = a[0][0];
            adj[0][1] = -a[0][1];
            adj[1][0] = -a[1][0];
            return adj;
        }

        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++) {

                int[][] m = minor(a, i, j, n);
                int sign = ((i + j) % 2 == 0) ? 1 : -1;

                adj[j][i] = sign * determinant(m, n - 1);
            }
        return adj;
    }

    public static int[][] minor(int[][] a, int row, int col, int n) {
        int[][] m = new int[n - 1][n - 1];
        int r = 0;
        for (int i = 0; i < n; i++) {
            if (i == row)
                continue;
            int c = 0;
            for (int j = 0; j < n; j++) {
                if (j == col)
                    continue;
                m[r][c++] = a[i][j];
            }
            r++;
        }
        return m;
    }
}
