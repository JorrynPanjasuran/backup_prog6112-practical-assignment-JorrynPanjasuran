/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.seriesmanagementapp;

import java.util.Scanner;

/**
 *
 * @author jorryn
 */
public class SeriesManagementApp {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Series app = new Series(input);

        // Header & initial launch prompt (matches screenshot flow)
        System.out.println("LATEST SERIES - 2025");
        System.out.println("****************************************");
        System.out.print("Enter (1) to launch menu or any other key to exit: ");
        String launch = input.nextLine().trim();
        if (!"1".equals(launch)) {
            System.out.println("Exiting application...");
            return;
        }

        // Menu loop — plain int + switch (as in class activities)
        while (true) {
            System.out.println();
            System.out.println("Please select one of the following menu items:");
            System.out.println("(1) Capture a new series.");
            System.out.println("(2) Search for a series.");
            System.out.println("(3) Update series age restriction.");
            System.out.println("(4) Delete a series.");
            System.out.println("(5) Print series report - 2025");
            System.out.println("(6) Exit Application.");
            System.out.print("Choice: ");

            // read choice as integer, reject invalid input like in class demos
            int choice;
            try {
                choice = Integer.parseInt(input.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid selection. Please enter 1–6.");
                continue;
            }

            switch (choice) {
                case 1:
                    app.CaptureSeries();
                    // return-to-menu prompt inline (no boolean guards)
                    System.out.print("Enter (1) to launch menu or any other key to exit: ");
                    if (!"1".equals(input.nextLine().trim())) {
                        System.out.println("Exiting application...");
                        return;
                    }
                    break;

                case 2:
                    app.SearchSeries();
                    System.out.print("Enter (1) to launch menu or any other key to exit: ");
                    if (!"1".equals(input.nextLine().trim())) {
                        System.out.println("Exiting application...");
                        return;
                    }
                    break;

                case 3:
                    app.UpdateSeries();
                    System.out.print("Enter (1) to launch menu or any other key to exit: ");
                    if (!"1".equals(input.nextLine().trim())) {
                        System.out.println("Exiting application...");
                        return;
                    }
                    break;

                case 4:
                    app.DeleteSeries();
                    System.out.print("Enter (1) to launch menu or any other key to exit: ");
                    if (!"1".equals(input.nextLine().trim())) {
                        System.out.println("Exiting application...");
                        return;
                    }
                    break;

                case 5:
                    app.SeriesReport();
                    System.out.print("Enter (1) to launch menu or any other key to exit: ");
                    if (!"1".equals(input.nextLine().trim())) {
                        System.out.println("Exiting application...");
                        return;
                    }
                    break;

                case 6:
                    // Keep this simple and identical to examples
                    app.ExitSeriesApplication(); // may call System.exit(0)
                    return;

                default:
                    System.out.println("Invalid selection. Please enter 1–6.");
            }
        }
    }
}