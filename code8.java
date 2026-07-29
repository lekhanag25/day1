import java.util.Scanner;

public class code8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Read an integer
        int num = sc.nextInt();

        int count = 0;

        // Handle the case when the number is 0
        if (num == 0) {
            count = 1;
        } else {
            // Count the digits
            while (num != 0) {
                count++;
                num = num / 10;
            }
        }

        // Display the total number of digits
        System.out.println(count);

        sc.close();
    }
}