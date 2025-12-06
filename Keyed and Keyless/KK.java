import java.util.*;

class KK {
    static List<Character> hash1 = new ArrayList<>();
    static List<Character> hash2 = new ArrayList<>();

    public static void main(String[] ar) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Plain Text: ");
        String pt = sc.nextLine().replaceAll("\\s+", "");
        System.out.println("\nChoose Cipher Type:");
        System.out.println("1. Keyless Cipher");
        System.out.println("2. Keyed Cipher");
        System.out.print("Enter choice: ");
        int choice = sc.nextInt();
        sc.nextLine();
        if (choice == 1) {
            String ct = encryptKeyless(pt);
            decryptKeyless(ct);
        } else if (choice == 2) {
            System.out.print("Enter Key (word without spaces): ");
            String key = sc.nextLine().toUpperCase();
            String ct = encryptKeyed(pt, key);
            decryptKeyed(ct, key);
        } else {
            System.out.println("Invalid Choice!");
        }
    }

    public static String encryptKeyless(String pt) {
        StringBuilder ct = new StringBuilder();
        hash1.clear();
        hash2.clear();
        for (int i = 0; i < pt.length(); i++) {
            if (i % 2 == 0)
                hash1.add(pt.charAt(i));
            else
                hash2.add(pt.charAt(i));
        }
        for (char ch : hash1)
            ct.append(ch);
        for (char ch : hash2)
            ct.append(ch);
        System.out.println("\nCipher Text (Keyless): " + ct);
        return ct.toString();
    }

    public static void decryptKeyless(String ct) {
        int n = ct.length();
        int mid = (n + 1) / 2;
        StringBuilder pt = new StringBuilder(n);

        int i = 0;
        int j = mid;

        for (int k = 0; k < n; k++) {
            if ((k % 2) == 0) {
                pt.append(ct.charAt(i++));
            } else {
                pt.append(ct.charAt(j++));
            }
        }

        System.out.println("Decrypted Text (Keyless): " + pt + "\n");
    }

    public static String encryptKeyed(String pt, String key) {
        key = key.toUpperCase();
        int col = key.length();
        int row = (int) Math.ceil((double) pt.length() / col);
        char[][] grid = new char[row][col];
        int index = 0;
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                if (index < pt.length())
                    grid[i][j] = pt.charAt(index++);
                else
                    grid[i][j] = 'X';
            }
        }
        Integer[] order = getKeyOrder(key);
        StringBuilder ct = new StringBuilder();
        for (int num : order) {
            for (int i = 0; i < row; i++) {
                ct.append(grid[i][num]);
            }
        }
        System.out.println("\nCipher Text (Keyed): " + ct);
        return ct.toString();
    }

    public static void decryptKeyed(String ct, String key) {
        key = key.toUpperCase();
        int col = key.length();
        int row = (int) Math.ceil((double) ct.length() / col);
        char[][] grid = new char[row][col];
        Integer[] order = getKeyOrder(key);
        int index = 0;
        for (int num : order) {
            for (int i = 0; i < row; i++) {
                if (index < ct.length())
                    grid[i][num] = ct.charAt(index++);
            }
        }
        StringBuilder pt = new StringBuilder();
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                pt.append(grid[i][j]);
            }
        }
        System.out.println("Decrypted Text (Keyed): " + pt.toString().replaceAll("X+$", "") + "\n");
    }

    public static Integer[] getKeyOrder(String key) {
        Character[] keyArr = new Character[key.length()];
        for (int i = 0; i < key.length(); i++)
            keyArr[i] = key.charAt(i);
        Character[] sorted = keyArr.clone();
        Arrays.sort(sorted);
        Integer[] order = new Integer[key.length()];
        for (int i = 0; i < key.length(); i++) {
            for (int j = 0; j < key.length(); j++) {
                if (keyArr[i] == sorted[j]) {
                    order[j] = i;
                    sorted[j] = '#';
                    break;
                }
            }
        }
        return order;
    }
}
