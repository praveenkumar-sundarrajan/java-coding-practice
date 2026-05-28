binary to decimal

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a binary number: ");
        int num = sc.nextInt();   // user input

        int decimal = 0;
        int base = 1;   // 2^0

        while (num > 0) {
            int lastDigit = num % 10;
            decimal = decimal + lastDigit * base;
            base = base * 2;
            num = num / 10;
        }

        System.out.println("Decimal value: " + decimal);
    }
}

decimal to binary 

import java.util.*;

public class Main {
    public static void main(String[] args) {
        int num = 10;
        String binary = "";

        while (num > 0) {
            binary = (num % 2) + binary;
            num = num / 2;
        }

        System.out.println(binary);
    }
}


Binary → Octal


int binary = 1010;
int decimal = 0, base = 1;

while (binary > 0) {
    decimal += (binary % 10) * base;
    base *= 2;
    binary /= 10;
}

String octal = "";
while (decimal > 0) {
    octal = (decimal % 8) + octal;
    decimal /= 8;
}

System.out.println(octal);

