package com.vol1.thesyntaxfoundation;
import java.util.Scanner;

public class breakContinue {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // BREAK: Stops the loop when i becomes 5
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {

            if (i == 5) {
                break;
            }

            System.out.print(i + " ");
        }

        System.out.println();

        // CONTINUE: Skips even numbers
        int b = sc.nextInt();

        for (int i = 1; i <= b; i++) {

            if (i % 2 == 0) {
                continue;
            }

            System.out.print(i + " ");
        }

        System.out.println();

        // LABELED BREAK: Exits the outer loop completely
        outer:
        for (int i = 1; i <= 3; i++) {

            for (int j = 1; j <= 3; j++) {

                if (i == 2 && j == 3) {
                    break outer;
                }

                System.out.println(i + " " + j);
            }
        }

        sc.close();
    }
}
