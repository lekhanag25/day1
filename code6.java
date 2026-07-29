import java.util.Scanner;

public class code6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Read an integer
        int num = sc.nextInt();

        int reverse = 0;

        // Reverse the digits
        while (num != 0) {
            int digit = num % 10;
            reverse = reverse * 10 + digit;
            num = num / 10;
        }

        // Display the reversed number
        System.out.println(reverse);

        sc.close();
    }
}