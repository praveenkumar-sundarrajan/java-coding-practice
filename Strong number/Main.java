import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();  // input number
        int temp = a;
        int sum = 0;
        while (temp > 0) {
            int t = temp % 10; // get last digit
            int fact = 1;

            // calculate factorial of t
            for (int i = 1; i <= t; i++) {
                fact *= i;
            }

            sum += fact; // add factorial to sum
            temp /= 10;  // remove last digit
        }

        if (sum == a) {
            System.out.println(a + " is a Strong Number");
        } else {
            System.out.println(a + " is NOT a Strong Number");
        }
    }
}
