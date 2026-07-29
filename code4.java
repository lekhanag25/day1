import java.util.Scanner;

public class code4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Read the value of N
        int n = sc.nextInt();

        // Calculate the sum of first N natural numbers
        int sum = 0;
        for (int i = 1; i <= n; i++) {
            sum += i;
        }

        // Display the result
        System.out.println(sum);

        sc.close();
    }
}