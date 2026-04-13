package com.pluralsight;


import java.util.Scanner;

public class RentalCar {

    public static String pickupDate(Scanner input) {
        System.out.printf("Pickup a date:%n");
        return input.nextLine();
    }
    public static int numberDays(Scanner input) {
        System.out.printf("For how many days do you want to rent the car?%n");
        return input.nextInt();
    }
    public static String tollTag(Scanner input) {
        System.out.printf("Do you want to add an electronic toll tag? (yes/no)%n");
        return input.nextLine();

    }
}

