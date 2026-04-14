package com.pluralsight;

import java.util.Scanner;

public class RentalCarApp {

    public static String pickupDate(Scanner input) {
        System.out.printf("Pickup a date:%n");
        return input.nextLine();
    }
    public static int numberDays(Scanner input) {
        System.out.printf("For how many days do you want to rent the car?%n");
        return input.nextInt();
    }
    public static String tollTag(Scanner input) {
        System.out.printf("Do you want to add an electronic toll tag at $3.95/day? (yes/no)%n");
        return input.nextLine();
    }
    public static String gps(Scanner input) {
        System.out.printf("Do you want a GPS at $2.95/day (yes/no)%n");
        return input.nextLine();
    }
    public static String roadAssistance(Scanner input) {
        System.out.printf("Do you want roadside assistance at $3.95/day (yes/no)%n");
        return input.nextLine();
    }
    public static int age(Scanner input) {
        System.out.printf("How old are you?%n");
        return input.nextInt();
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String date = pickupDate(input);
        int numberDays = numberDays(input);
        input.nextLine();
        String tollTag = tollTag(input);
        String gps = gps(input);
        String roadAssistance = roadAssistance(input);
        int age = age(input);

        double surcharge = 0;
        double basicRental = 29.99;
        double rentalTotal = basicRental * numberDays;
        double basicRentalTotal;

        input.nextLine();

        if (tollTag.equals("yes")) {
            rentalTotal = rentalTotal + 3.95 * numberDays;
        }
        if (gps.equals("yes")) {
            rentalTotal = rentalTotal + 2.95 * numberDays;
        }
        if (roadAssistance.equals("yes")) {
            rentalTotal = rentalTotal + 3.95 * numberDays;
        }
        if (age <= 24) {
            surcharge = basicRental * 0.30 * numberDays;
            rentalTotal = rentalTotal + surcharge;
        }

        System.out.printf("%nBasic rental: $%.2f\nUnderage Surcharge: $%.2f\n\nTotal: $%.2f", basicRental, surcharge, rentalTotal);


        input.close();
    }

}

