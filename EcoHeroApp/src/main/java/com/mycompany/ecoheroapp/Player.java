/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ecoheroapp;

/**
 * Represents a player in the EcoHero sustainability challenge game.
 * This class demonstrates arrays, advanced arrays (2D), loops, constructors,
 * and information hiding as required by the assignment rubric.
 * 
 * @author jorry
 */
public class Player {
    // Information hiding - private fields with public methods for access
    private final String name;

    // Array of objects (Completion objects) - demonstrates arrays concept
    private final Completion[] history = new Completion[200];
    private int completionCount = 0;

    // Advanced arrays: 4 weeks × 7 days grid of points (Learning Unit 1 requirement)
    private final int[][] weeklyGrid = new int[4][7];

    /**
     * Constructor that initializes a player with the given name.
     * Demonstrates constructor usage and information hiding.
     * 
     * @param name The player's name
     */
    public Player(String name) { 
        this.name = name; 
    }

    /**
     * Gets the player's name.
     * Demonstrates information hiding with getter method.
     * @return The player's name
     */
    public String getName() { return name; }

    /**
     * Adds a completion to the player's history array.
     * Demonstrates array usage and bounds checking.
     * 
     * @param completion The completion to add
     * @return true if added successfully, false if array is full
     */
    public boolean addCompletion(Completion completion) {
        if (completionCount >= history.length) return false;
        history[completionCount++] = completion;
        return true;
    }

    /**
     * Calculates total points from all completions.
     * Demonstrates array traversal using loops.
     * 
     * @return Total points earned by the player
     */
    public int totalPoints() {
        int sum = 0;
        // Loop through array to calculate total - demonstrates loop usage
        for (int i = 0; i < completionCount; i++) {
            sum += history[i].getPoints();
        }
        return sum;
    }

    /**
     * Calculates total points for a specific challenge type.
     * Demonstrates array processing and conditional logic with loops.
     * 
     * @param type The challenge type to calculate points for
     * @return Total points for the specified type
     */
    public int totalByType(String type) {
        int sum = 0;
        // Loop with condition - demonstrates loop usage with logic
        for (int i = 0; i < completionCount; i++) {
            if (history[i].getChallenge().getType().equals(type)) {
                sum += history[i].getPoints();
            }
        }
        return sum;
    }

    /**
     * Adds points to the weekly grid at specified position.
     * Demonstrates 2D array usage (Learning Unit 1 - Advanced arrays).
     * 
     * @param week Week index (0-3)
     * @param day Day index (0-6) 
     * @param points Points to add
     */
    public void addToGrid(int week, int day, int points) {
        weeklyGrid[week][day] += points;
    }

    /**
     * Gets the weekly grid array.
     * Demonstrates 2D array access and information hiding.
     * @return The 4x7 weekly points grid
     */
    public int[][] getWeeklyGrid() { return weeklyGrid; }

    /**
     * Finds and returns a label for the best scoring day.
     * Demonstrates 2D array traversal using nested loops.
     * 
     * @return String describing the best day with points
     */
    public String bestDayLabel() {
        int bestPoints = -1;
        int bestWeek = 0;
        int bestDay = 0;
        
        // Nested loops to traverse 2D array - demonstrates advanced array usage
        for (int week = 0; week < weeklyGrid.length; week++) {
            for (int day = 0; day < weeklyGrid[week].length; day++) {
                int currentPoints = weeklyGrid[week][day];
                if (currentPoints > bestPoints) {
                    bestPoints = currentPoints;
                    bestWeek = week;
                    bestDay = day;
                }
            }
        }
        
        // Return formatted string with best day information
        return "Week " + (bestWeek + 1) + ", " + getDayName(bestDay) + 
               " (" + (bestPoints < 0 ? 0 : bestPoints) + " pts)";
    }

    /**
     * Private helper method to convert day index to day name.
     * Demonstrates information hiding and method organization.
     * 
     * @param dayIndex Index of the day (0-6)
     * @return String name of the day
     */
    private String getDayName(int dayIndex) {
        // Switch statement for day name conversion
        switch (dayIndex) {
            case 0: return "Mon";
            case 1: return "Tue";
            case 2: return "Wed";
            case 3: return "Thu";
            case 4: return "Fri";
            case 5: return "Sat";
            default: return "Sun";
        }
    }
}