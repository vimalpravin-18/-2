import java.util.Scanner;

public class Vowels {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the String : ");
        String ch = sc.nextLine();
        int count = 0;

        for(int i=0; i<ch.length(); i++) {
            char res = ch.charAt(i);

            if(res == 'a' || res == 'e' || res == 'i' || res == 'o' || res == 'u') {
                count++;
            }
        }
        System.out.println(count);
    }
}