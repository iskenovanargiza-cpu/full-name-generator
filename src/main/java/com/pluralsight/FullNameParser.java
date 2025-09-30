package com.pluralsight;

import java.util.Scanner;

public class FullNameParser {
    public static void main(String[] args) {
        Scanner userInput = new Scanner(System.in);
        System.out.println("Please choose following format. Press 1 or 2.\n1.First/Last name\n2.First/Middle/Last name");
        int userOption = userInput.nextInt();

        if (userOption == 1) {
            format1();
        } else if (userOption == 2) {
            format2();
        } else {
            System.out.println("Please type correct number");
        }
        }
        public static void format1() {
            Scanner firstLast = new Scanner(System.in);
            System.out.println("What is your first name");
            String firstName = firstLast.nextLine().trim();
            System.out.println("What is your last name");
            String lastName = firstLast.nextLine().trim();
            System.out.printf("%s %s",firstName,lastName);

        }
        public static void format2() {
            Scanner firMidLastName = new Scanner(System.in);
            System.out.println("What is your first name");
            String firstName = firMidLastName.nextLine().trim();

            System.out.println("What is your middle name");
            String middleName = firMidLastName.nextLine().trim();

            System.out.println("What is your last name");
            String lastName = firMidLastName.nextLine().trim();

            System.out.printf("%s %s %s",firstName,middleName,lastName);
    }
}
