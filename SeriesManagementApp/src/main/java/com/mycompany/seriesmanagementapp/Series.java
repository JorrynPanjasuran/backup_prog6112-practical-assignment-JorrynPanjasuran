package com.mycompany.seriesmanagementapp;

import java.util.Scanner;

public class Series {

    private static final int MIN_AGE = 2;
    private static final int MAX_AGE = 18;
    private static final int MAX_CAPACITY = 200;

    private final SeriesModel[] seriesStore = new SeriesModel[MAX_CAPACITY];
    private int size = 0;

    private final Scanner input;

    public Series(Scanner input) {
        this.input = input;
    }

    // (1) Capture a new series
    public void CaptureSeries() {
        System.out.println("CAPTURE A NEW SERIES");
        System.out.println("**************************");

        System.out.print("Enter the series id: ");
        String id = input.nextLine().trim();

        System.out.print("Enter the series name: ");
        String name = input.nextLine().trim();

        String ageStr = readValidAgeCapture(); // Returns String now

        System.out.print("Enter the number of episodes for " + name + ": ");
        String episodesStr = readPositiveIntAllowZeroAsString();

        if (size < seriesStore.length) {
            seriesStore[size++] = new SeriesModel(id, name, ageStr, episodesStr);
            System.out.println("Series processed successfully!!!");
        } else {
            System.out.println("Storage is full. Cannot capture more series.");
        }
    }

    // (2) Search by series id
    public void SearchSeries() {
        System.out.print("Enter the series id to search: ");
        String id = input.nextLine().trim();

        int idx = indexOfId(id);
        if (idx == -1) {
            System.out.println("Series with Series Id: " + id + " was not found!");
            return;
        }

        SeriesModel s = seriesStore[idx];
        System.out.println("-----------------------------------------------");
        System.out.println("SERIES ID: " + s.SeriesId);
        System.out.println("SERIES NAME: " + s.SeriesName);
        System.out.println("SERIES AGE RESTRICTION: " + s.SeriesAge);
        System.out.println("SERIES NUMBER OF EPISODES: " + s.SeriesNumberOfEpisodes);
        System.out.println("-----------------------------------------------");
    }

    // (3) Update series (menu says age restriction, screenshot typically shows all details)
    public void UpdateSeries() {
        System.out.print("Enter the series id to update: ");
        String id = input.nextLine().trim();

        int idx = indexOfId(id);
        if (idx == -1) {
            System.out.println("Series with Series Id: " + id + " was not found!");
            return;
        }

        SeriesModel s = seriesStore[idx];

        System.out.print("Enter the series name: ");
        s.SeriesName = input.nextLine().trim();

        s.SeriesAge = readValidAgeUpdate(); // Returns String now

        System.out.print("Enter the number of episodes: ");
        s.SeriesNumberOfEpisodes = readPositiveIntAllowZeroAsString();
    }

    // (4) Delete a series
    public void DeleteSeries() {
        System.out.print("Enter the series id to delete: ");
        String id = input.nextLine().trim();

        int idx = indexOfId(id);
        if (idx == -1) {
            System.out.println("Series with Series Id: " + id + " was not found!");
            return;
        }

        System.out.print("Are you sure you want to delete series " + id + " from the system? Yes (y) to delete: ");
        String confirm = input.nextLine().trim();

        if (confirm.equalsIgnoreCase("y")) {
            for (int i = idx; i < size - 1; i++) {
                seriesStore[i] = seriesStore[i + 1];
            }
            seriesStore[size - 1] = null;
            size--;

            System.out.println("-----------------------------------------------");
            System.out.println("Series with Series Id: " + id + " WAS deleted!");
            System.out.println("-----------------------------------------------");
        } else {
            System.out.println("Delete cancelled.");
        }
    }

    // (5) Print report
    public void SeriesReport() {
        if (size == 0) {
            System.out.println("No series found to display!");
            return;
        }

        for (int i = 0; i < size; i++) {
            SeriesModel s = seriesStore[i];
            System.out.println("Series " + (i + 1));
            System.out.println("-----------------------------------------------");
            System.out.println("SERIES ID: " + s.SeriesId);
            System.out.println("SERIES NAME: " + s.SeriesName);
            System.out.println("SERIES AGE RESTRICTION: " + s.SeriesAge);
            System.out.println("NUMBER OF EPISODES: " + s.SeriesNumberOfEpisodes);
            System.out.println("-----------------------------------------------");
        }
    }

    // (6) Exit
    public void ExitSeriesApplication() {
        System.out.println("Exiting application... Goodbye!");
        System.exit(0);
    }

    // ===== Helpers =====

    /** Returns true if age is within the allowed range (inclusive). */
    public boolean isAgeRestrictionValid(int age) {
        return age >= MIN_AGE && age <= MAX_AGE;
    }

    private int indexOfId(String id) {
        for (int i = 0; i < size; i++) {
            if (seriesStore[i].SeriesId.equals(id)) return i;
        }
        return -1;
    }

    // Capture prompt must be exactly: "Enter the series age restriction: "
    private String readValidAgeCapture() {
        while (true) {
            System.out.print("Enter the series age restriction: ");
            String text = input.nextLine().trim();

            int value;
            try {
                value = Integer.parseInt(text);
            } catch (NumberFormatException ex) {
                System.out.println("You have entered a incorrect series age!!!");
                System.out.print("Please re-enter the series age >> ");
                continue;
            }

            if (!isAgeRestrictionValid(value)) {
                System.out.println("You have entered a incorrect series age!!!");
                System.out.print("Please re-enter the series age >> ");
                continue;
            }
            return String.valueOf(value); // Return as String
        }
    }

    // Update prompt must be exactly: "Enter the age restriction: "
    private String readValidAgeUpdate() {
        while (true) {
            System.out.print("Enter the age restriction: ");
            String text = input.nextLine().trim();

            int value;
            try {
                value = Integer.parseInt(text);
            } catch (NumberFormatException ex) {
                System.out.println("You have entered a incorrect series age!!!");
                System.out.print("Please re-enter the series age >> ");
                continue;
            }

            if (!isAgeRestrictionValid(value)) {
                System.out.println("You have entered a incorrect series age!!!");
                System.out.print("Please re-enter the series age >> ");
                continue;
            }
            return String.valueOf(value); // Return as String
        }
    }

    private String readPositiveIntAllowZeroAsString() {
        while (true) {
            String text = input.nextLine().trim();
            try {
                int v = Integer.parseInt(text);
                if (v >= 0) return String.valueOf(v); // Return as String
            } catch (NumberFormatException ignore) { }
            System.out.print("Please enter a valid number: ");
        }
    }
}