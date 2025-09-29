package com.pluralsight;

import java.util.Scanner;

public class FullNameApplication {
    public static void main(String[] args) {
        System.out.println("Please enter your name");
        Scanner nameDetails = new Scanner(System.in);
        System.out.println("What is your first name:");
        String firstName = nameDetails.nextLine();
        System.out.println(firstName.trim());
        System.out.println("What is your last name:");
        String lastName = nameDetails.nextLine();
        System.out.println(lastName.trim());
        System.out.println("What is your middle name:");
        String middleName = nameDetails.nextLine();
        System.out.println(middleName.trim());
        System.out.println("Please write preferable suffix");
        String suffix = nameDetails.nextLine();

        System.out.println(firstName + " " + middleName + " " + lastName+"," + suffix);

    }
}
