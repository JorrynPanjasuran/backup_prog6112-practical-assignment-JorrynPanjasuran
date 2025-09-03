/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ecoheroapp;

import java.util.Scanner;

/**
 * ECO HERO – Campus Sustainability Challenge (Console Application)
 * 
 * This application demonstrates all Section B requirements:
 * - Arrays: Challenge catalog array and Player completion arrays
 * - Advanced arrays (2D): Weekly scoring grid in Player class (Learning Unit 1)
 * - Loops: Menu system, array traversal, input validation
 * - Inheritance: Abstract Challenge class with subclasses (Learning Unit 2)  
 * - Constructors: Parameterized constructors in all classes
 * - Information hiding: Private fields with public getters
 * - Console report: Formatted report generation via ReportBuilder
 * - Unit tests: Comprehensive JUnit tests for validation
 * 
 * @author jorry
 */
public class EcoHeroApp {

    // Information hiding - private fields
    private final Scanner input = new Scanner(System.in);
    private final Player player;
    private final Challenge[] catalog = new Challenge[10]; // Array of Challenge objects
    private int catalogSize = 0;

    /**
     * Constructor initializes the application with a player and challenge catalog.
     * Demonstrates constructor usage and object composition.
     */
    public EcoHeroApp() {
        // Information hiding via constructor - Player encapsulates its data
        this.player = new Player("Eco Hero");

        // Preload catalog with different challenge types (inheritance + polymorphism)
        addChallengeToCatalog(new RecycleChallenge("R01", "Plastic Bottles", 2));  // 2 pts each
        addChallengeToCatalog(new RecycleChallenge("R02", "Paper/Cardboard", 1)); // 1 pt each
        addChallengeToCatalog(new EnergyChallenge("E01", "Lights Off Minutes", 5)); // 5 pts per 10 min
        addChallengeToCatalog(new WaterChallenge("W01", "Shorter Shower Minutes", 3)); // 3 pts/min
    }

    /**
     * Private helper method to add challenges to the catalog array.
     * Demonstrates array management and bounds checking.
     * 
     * @param challenge The challenge to add to the catalog
     */
    private void addChallengeToCatalog(Challenge challenge) {
        if (catalogSize < catalog.length) {
            catalog[catalogSize++] = challenge;
        }
    }

    /**
     * Main method - entry point for the application.
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {
        EcoHeroApp app = new EcoHeroApp();
        app.run();
    }

    /**
     * Main application loop that handles user interaction.
     * Demonstrates loops, input validation, and menu-driven programming.
     */
    private void run() {
        System.out.println("ECO HERO – 2025");
        System.out.println("****************************************");
        System.out.print("Enter (1) to launch menu or any other key to exit: ");
        String launch = input.nextLine().trim();
        if (!"1".equals(launch)) {
            System.out.println("Exiting application...");
            return;
        }

        // Main program loop - demonstrates loop usage
        while (true) {
            System.out.println();
            System.out.println("Please select one of the following menu items:");
            System.out.println("(1) View challenge catalog.");
            System.out.println("(2) Capture a completed challenge.");
            System.out.println("(3) Print Eco Report.");
            System.out.println("(4) Show weekly score grid.");
            System.out.println("(5) Exit Application.");
            System.out.print("Choice: ");

            int choice;
            try {
                choice = Integer.parseInt(input.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid selection. Please enter 1–5.");
                continue;
            }

            // Switch statement to handle menu choices
            switch (choice) {
                case 1:
                    printCatalog();
                    promptReturnOrExit();
                    break;
                case 2:
                    captureCompletion();
                    promptReturnOrExit();
                    break;
                case 3:
                    // Generate and display console report (requirement)
                    String report = ReportBuilder.buildReport(player, catalog, catalogSize);
                    System.out.println(report);
                    promptReturnOrExit();
                    break;
                case 4:
                    printScoreGrid();
                    promptReturnOrExit();
                    break;
                case 5:
                    System.out.println("Exiting application... Goodbye!");
                    return;
                default:
                    System.out.println("Invalid selection. Please enter 1–5.");
            }
        }
    }

    /**
     * Prompts user to return to menu or exit application.
     * Demonstrates input handling and program flow control.
     */
    private void promptReturnOrExit() {
        System.out.print("Enter (1) to launch menu or any other key to exit: ");
        if (!"1".equals(input.nextLine().trim())) {
            System.out.println("Exiting application...");
            System.exit(0);
        }
    }

    /**
     * Displays the available challenges from the catalog array.
     * Demonstrates array traversal using loops.
     */
    private void printCatalog() {
        if (catalogSize == 0) {
            System.out.println("No challenges in the catalog.");
            return;
        }
        System.out.println("\nAVAILABLE CHALLENGES");
        System.out.println("---------------------------------------");
        
        // Loop through catalog array - demonstrates array usage
        for (int i = 0; i < catalogSize; i++) {
            Challenge challenge = catalog[i];
            System.out.println((i + 1) + ") " + challenge.getId() + " - " + 
                             challenge.getName() + " [" + challenge.getType() + "]");
        }
        System.out.println("---------------------------------------");
    }

    /**
     * Captures a completed challenge from user input.
     * Demonstrates array access, input validation, and object creation.
     */
    private void captureCompletion() {
        printCatalog();
        if (catalogSize == 0) return;

        // Get challenge selection with input validation
        System.out.print("Enter catalog number (1-" + catalogSize + "): ");
        int index;
        try {
            index = Integer.parseInt(input.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid number.");
            return;
        }
        if (index < 1 || index > catalogSize) {
            System.out.println("Invalid selection.");
            return;
        }
        Challenge selectedChallenge = catalog[index - 1]; // Array access

        // Get quantity with validation
        System.out.print("Enter quantity (items or minutes): ");
        int quantity;
        try {
            quantity = Integer.parseInt(input.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid number.");
            return;
        }
        if (quantity < 0) {
            System.out.println("Quantity cannot be negative.");
            return;
        }

        // Advanced arrays: place score in a 4x7 weekly grid (Learning Unit 1)
        System.out.print("Enter week (1-4): ");
        int week = readRange(1, 4);
        System.out.print("Enter day of week (1=Mon .. 7=Sun): ");
        int day = readRange(1, 7);

        // Polymorphism - call appropriate subclass computePoints method
        int points = selectedChallenge.computePoints(quantity);
        
        // Create completion object and add to player
        Completion completion = new Completion(selectedChallenge, quantity, week - 1, day - 1, points);

        boolean added = player.addCompletion(completion);
        if (added) {
            // Update 2D array with points (demonstrates advanced arrays)
            player.addToGrid(week - 1, day - 1, points);
            System.out.println("Completion recorded. Points earned: " + points);
        } else {
            System.out.println("Storage full. Could not record completion.");
        }
    }

    /**
     * Reads and validates integer input within specified range.
     * Demonstrates input validation with loops.
     * 
     * @param min Minimum acceptable value
     * @param max Maximum acceptable value
     * @return Valid integer within range
     */
    private int readRange(int min, int max) {
        int value;
        // Loop until valid input - demonstrates loop usage
        while (true) {
            try {
                value = Integer.parseInt(input.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Please enter a number between " + min + " and " + max + ": ");
                continue;
            }
            if (value < min || value > max) {
                System.out.print("Please enter a number between " + min + " and " + max + ": ");
                continue;
            }
            return value;
        }
    }

    /**
     * Displays the weekly score grid in formatted table.
     * Demonstrates 2D array traversal and console formatting.
     */
    private void printScoreGrid() {
        int[][] grid = player.getWeeklyGrid(); // Get 2D array
        System.out.println("\nWEEKLY SCORE GRID (points)");
        System.out.println("        MON  TUE  WED  THU  FRI  SAT  SUN | TOTAL");
        System.out.println("-------------------------------------------------");
        
        // Nested loops for 2D array traversal (demonstrates advanced arrays)
        for (int week = 0; week < grid.length; week++) {
            int rowTotal = 0;
            System.out.print("Week " + (week + 1) + "  ");
            
            // Inner loop for days in week
            for (int day = 0; day < grid[week].length; day++) {
                int value = grid[week][day];
                rowTotal += value;
                // Format output based on number of digits
                if (value < 10) System.out.print("   " + value + " ");
                else if (value < 100) System.out.print("  " + value + " ");
                else System.out.print(" " + value + " ");
            }
            System.out.println("|  " + rowTotal);
        }
        System.out.println("-------------------------------------------------");
        System.out.println("Best day: " + player.bestDayLabel());
    }
}