package Dec;

import java.sql.SQLOutput;
import java.util.Scanner;

public class BreakAndContinue {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int input;
        do {
            System.out.println("----- MENU -----");
            System.out.println("1. Hello");
            System.out.println("2. Good Evening");
            System.out.println("3. Exit");
            System.out.println("Enter your input::");
            input = scanner.nextInt();
            switch (input) {
                case 1:
                    System.out.println("hello");
                    break;
                case 2:
                    System.out.println("good evening");
                    break;
                case 3:
                    System.out.println("exit");
                    break;
                case 4:
                    System.out.println("invalid input");
            }

        }
            while (input != 3) ;
        }
    }
