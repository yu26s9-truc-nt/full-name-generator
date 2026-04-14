package com.pluralsight;

import java.util.Scanner;

public class FullNameApplication 
{
    static Scanner scanner = new Scanner(System.in);
    static String promptString(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }

    public static void main(String[] args) {
        System.out.println("Please enter your name: ");
        String firstName = promptString("First name: ");
        String middleName = promptString("Middle name: ");
        String lastName = promptString("Last name: ");
        String suffix = promptString("Suffix: ");
        System.out.println();

        String fullName = firstName 
                        + (middleName != "" ? " " + middleName : "") 
                        + " " + lastName 
                        + (suffix != "" ? ", " + suffix : "");
        System.out.printf("Full name: %s\n", fullName);
    }
}
