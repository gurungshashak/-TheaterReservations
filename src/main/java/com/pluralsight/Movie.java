package com.pluralsight;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import java.util.Scanner;

public class Movie {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        LocalDate dateTo = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        String formattedDate = dateTo.format(formatter);


        System.out.print("Please enter your name: ");
        String name = input.nextLine();
        String [] name1 = name.split(" ");
        String firstName = name1[0];
        String lastName = name1[1];


        System.out.print("What days are you coming (mm/dd/yyyy): ");
        String date =  input.nextLine();

        System.out.print("How many ticket would you like: ");
        int ticket = input.nextInt();

        System.out.println(ticket + " tickets reserved for " + formattedDate +  " under " + firstName + ", " + lastName);


    }
}
