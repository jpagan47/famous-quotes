package com.pluralsight;

import java.util.InputMismatchException;
import java.util.Scanner;

public class FamousQuotes {
    public static void main(String[] args) {
        boolean keepRunning = true;
        do {
            try {
                String[] quotes = {
                        "The only thing we have to fear is fear itself. – Franklin D. Roosevelt",
                        "I think, therefore I am. – René Descartes",
                        "That's one small step for man, one giant leap for mankind. – Neil Armstrong",
                        "In the middle of difficulty lies opportunity. – Albert Einstein",
                        "To be, or not to be, that is the question. – William Shakespeare",
                        "The unexamined life is not worth living. – Socrates",
                        "Stay hungry, stay foolish. – Steve Jobs",
                        "The journey of a thousand miles begins with a single step. – Lao Tzu",
                        "That which does not kill us makes us stronger. – Friedrich Nietzsche",
                        "Life is what happens when you're busy making other plans. – John Lennon"
                };
                System.out.println("Enter a number between 1-10 to select random quote");
                Scanner myScanner = new Scanner(System.in);

                int userInput = myScanner.nextInt();
                System.out.println(quotes[userInput]);
                keepRunning = false;
            } catch (IndexOutOfBoundsException e) {
                System.err.println("You are entering a number less than 0 or greater than 10");
            } catch (InputMismatchException e){
                System.err.println("You did not put a number in");
            }

        } while (keepRunning);
    }

}