import java.util.*;

class PlayFair {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Plain Text: ");
        String pt = sc.nextLine().toUpperCase().replaceAll("[^A-Z]", "");
        System.out.print("Enter Security Key: ");
        String key = sc.next().toUpperCase();

        String ct = encrypt(pt, key);
        System.out.println("Encrypted Text: " + ct);

        String dt = decrypt(ct, key);
        System.out.println("Decrypted Text: " + dt);
    }

    public static String encrypt(String pt, String key) {
        char[][] grid = makeGrid(key);
        pt = formatPlainText(pt);
        StringBuilder ct = new StringBuilder();

        for (int i = 0; i < pt.length(); i += 2) {
            char a = pt.charAt(i);
            char b = pt.charAt(i + 1);
            int[] pos1 = findPos(grid, a);
            int[] pos2 = findPos(grid, b);

            if (pos1[0] == pos2[0]) {
                ct.append(grid[pos1[0]][(pos1[1] + 1) % 5]);
                ct.append(grid[pos2[0]][(pos2[1] + 1) % 5]);
            } else if (pos1[1] == pos2[1]) {
                ct.append(grid[(pos1[0] + 1) % 5][pos1[1]]);
                ct.append(grid[(pos2[0] + 1) % 5][pos2[1]]);
            } else {
                ct.append(grid[pos1[0]][pos2[1]]);
                ct.append(grid[pos2[0]][pos1[1]]);
            }
        }
        return ct.toString();
    }

    public static String decrypt(String ct, String key) {
        char[][] grid = makeGrid(key);
        StringBuilder pt = new StringBuilder();

        for (int i = 0; i < ct.length(); i += 2) {
            char a = ct.charAt(i);
            char b = ct.charAt(i + 1);
            int[] pos1 = findPos(grid, a);
            int[] pos2 = findPos(grid, b);

            if (pos1[0] == pos2[0]) {
                pt.append(grid[pos1[0]][(pos1[1] + 4) % 5]);
                pt.append(grid[pos2[0]][(pos2[1] + 4) % 5]);
            } else if (pos1[1] == pos2[1]) {
                pt.append(grid[(pos1[0] + 4) % 5][pos1[1]]);
                pt.append(grid[(pos2[0] + 4) % 5][pos2[1]]);
            } else {
                pt.append(grid[pos1[0]][pos2[1]]);
                pt.append(grid[pos2[0]][pos1[1]]);
            }
        }
        return pt.toString().replace("X", "");
    }

    public static char[][] makeGrid(String key) {
        key = key.replaceAll("J", "I");
        LinkedHashSet<Character> set = new LinkedHashSet<>();

        for (char c : key.toCharArray()) {
            if (Character.isLetter(c))
                set.add(c);
        }

        for (char c = 'A'; c <= 'Z'; c++) {
            if (c != 'J') set.add(c);
        }

        char[][] grid = new char[5][5];
        Iterator<Character> it = set.iterator();
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                if (it.hasNext())
                    grid[i][j] = it.next();
            }
        }

        System.out.println("\nPlayfair Grid:");
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++)
                System.out.print(grid[i][j] + " ");
            System.out.println();
        }
        return grid;
    }

    public static int[] findPos(char[][] grid, char c) {
        if (c == 'J') c = 'I';
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                if (grid[i][j] == c)
                    return new int[]{i, j};
            }
        }
        return null;
    }

    public static String formatPlainText(String pt) {
        StringBuilder sb = new StringBuilder();
        pt = pt.replaceAll("J", "I");

        for (int i = 0; i < pt.length(); i++) {
            char a = pt.charAt(i);
            char b = (i + 1 < pt.length()) ? pt.charAt(i + 1) : 'X';
            sb.append(a);
            if (a == b) {
                sb.append('X');
            } else {
                sb.append(b);
                i++;
            }
        }
        if (sb.length() % 2 != 0)
            sb.append('X');
        return sb.toString();
    }
}
