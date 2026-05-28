// Count Factors

import java.util.*;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        if(n <= 1) {
            System.out.println("Not Prime");
            return;
        }

        for(int i = 2; i * i <= n; i++) {
            if(n % i == 0) {
                System.out.println("Not Prime");
                return;
            }
        }

        System.out.println("Prime");
    }
}

// Prime Check
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        printFirstNPrimes(n);
    }

    public static void printFirstNPrimes(int n) {

        boolean b[] = new boolean[n + 1];

        b[0] = true;
        b[1] = true;

        for(int i = 2; i * i <= n; i++) {
            if(!b[i]) {
                for(int j = i * i; j <= n; j += i) {
                    b[j] = true;
                }
            }
        }

        for(int i = 2; i <= n; i++) {
            if(!b[i]) {
                System.out.print(i + " ");
            }
        }
    }
}

// First N Prime Numbers

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        printFirstNPrimes(n);
    }

    public static void printFirstNPrimes(int n) {

        boolean b[] = new boolean[n + 1];

        b[0] = true;
        b[1] = true;

        for(int i = 2; i * i <= n; i++) {
            if(!b[i]) {
                for(int j = i * i; j <= n; j += i) {
                    b[j] = true;
                }
            }
        }

        for(int i = 2; i <= n; i++) {
            if(!b[i]) {
                System.out.print(i + " ");
            }
        }
    }
}