package com.pluralsight;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try{

        Scanner scanner = new Scanner(System.in);
        String[] favoriteQuotes = new String[10];

        favoriteQuotes[0] = "What matters most is how well you walk through the fire";
        favoriteQuotes[1] = "A dream's only a dream if the work doesn't follow it.";
        favoriteQuotes[2] = "Do what you can, with what you have, where you are.";
        favoriteQuotes[3] = "The only limitations you'll ever have are those you place upon yourself.";
        favoriteQuotes[4] = "It's only one day at a time.";
        favoriteQuotes[5] = "It always seems impossible until it's done.";
        favoriteQuotes[6] = "Success is not final, failure is not fatal.";
        favoriteQuotes[7] = "By believing passionately in something that still does not exist, we create it.";
        favoriteQuotes[8] = "Don't watch the clock, do what it does.";
        favoriteQuotes[9] = "In the middle of difficulty lies opportunity.";


        System.out.print("Enter number between 1 and 10 to display quote: ");
        int number = scanner.nextInt();
        scanner.nextLine();

        System.out.println(favoriteQuotes[number - 1]); //numbers sub 1 because array starts at zero, if they put "1" its at index 0.
    }

}