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

        double basicRental = 29.00;


    }

}

