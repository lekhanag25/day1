import java.util.Scanner;

public class code9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Read an integer
        int num = sc.nextInt();

        int sum = 0;

        // Calculate the sum of digits
        while (num != 0) {
            sum += num % 10;
            num = num / 10;
        }

        // Display the result
        System.out.println(sum);

        sc.close();
    }
}