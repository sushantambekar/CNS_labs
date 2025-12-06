import java.util.*;

class CC {
    public static void main(String[] ar) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter PT : ");
        String pt = sc.nextLine();

        System.out.print("Enter Shift key : ");
        int key = sc.nextInt();

        String ct = encrypt(pt, key);
        decrypt(ct, key);
    }

    public static String encrypt(String pt, int key) {

        StringBuilder ct = new StringBuilder();

        for (char ch : pt.toCharArray()) {

            if (ch >= 'a' && ch <= 'z') { 
                ch = (char) ((ch - 'a' + key) % 26 + 'a');
            } 
            else if (ch >= 'A' && ch <= 'Z') { 
                ch = (char) ((ch - 'A' + key) % 26 + 'A');
            }

            ct.append(ch);
        }

        System.out.println("Encrypted : " + ct);
        return ct.toString();
    }

    public static void decrypt(String ct, int key) {

        StringBuilder pt = new StringBuilder();

        for (char ch : ct.toCharArray()) {

            if (ch >= 'a' && ch <= 'z') { 
                ch = (char) ((ch - 'a' - key + 26) % 26 + 'a');
            } 
            else if (ch >= 'A' && ch <= 'Z') { 
                ch = (char) ((ch - 'A' - key + 26) % 26 + 'A');
            }

            pt.append(ch);
        }

        System.out.println("Decrypted : " + pt);
    }
}
