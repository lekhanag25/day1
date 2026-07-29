import java.util.Scanner;

public class code5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Read the number
        int n = sc.nextInt();

        // Calculate factorial
        long factorial = 1;

        for (int i = 1; i <= n; i++) {
            factorial *= i;
        }

        // Display the result
        System.out.println(factorial);

        sc.close();
    }
}