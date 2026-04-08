import java.util.*;

class CaesarCipher {
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        String text, ctext = "", dtext = "";

        System.out.println("Enter text: ");
        text = sc.nextLine();   // use nextLine() for string

        System.out.println("Enter shift value: ");
        int shift = sc.nextInt();

        // Encryption
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);

            if (ch >= 'A' && ch <= 'Z') {
                ctext = ctext + (char) ((ch - 'A' + shift) % 26 + 'A');
            } 
            else if (ch >= 'a' && ch <= 'z') {
                ctext = ctext + (char) ((ch - 'a' + shift) % 26 + 'a');
            } 
            else {
                ctext = ctext + ch;
            }
        }

        // Decryption
        for (int i = 0; i < ctext.length(); i++) {
            char ch = ctext.charAt(i);

            if (ch >= 'A' && ch <= 'Z') {
                dtext = dtext + (char) ((ch - 'A' - shift + 26) % 26 + 'A');
            } 
            else if (ch >= 'a' && ch <= 'z') {
                dtext = dtext + (char) ((ch - 'a' - shift + 26) % 26 + 'a');
            } 
            else {
                dtext = dtext + ch;
            }
        }

        System.out.println("Encrypted text: " + ctext);
        System.out.println("Decrypted text: " + dtext);
    }
}