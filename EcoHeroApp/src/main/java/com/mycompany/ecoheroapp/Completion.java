/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ecoheroapp;

/**
 * Represents a completed environmental challenge activity.
 * This class demonstrates object composition, constructors, and information hiding.
 * Used as elements in Player's completion array to show arrays of objects concept.
 * 
 * @author jorry
 */
public class Completion {
    // Information hiding - private fields with getter methods
    private final Challenge challenge;
    private final int quantity;
    private final int weekIndex; // 0..3 for 2D array indexing
    private final int dayIndex;  // 0..6 for 2D array indexing  
    private final int points;

    /**
     * Constructor creates a completion record with all necessary data.
     * Demonstrates constructor usage and parameter initialization.
     * 
     * @param challenge The challenge that was completed
     * @param quantity Amount of activity performed (items recycled, minutes saved, etc.)
     * @param weekIndex Week when completed (0-3 for array indexing)
     * @param dayIndex Day when completed (0-6 for array indexing)
     * @param points Points earned for this completion
     */
    public Completion(Challenge challenge, int quantity, int weekIndex, int dayIndex, int points) {
        this.challenge = challenge;
        this.quantity = quantity;
        this.weekIndex = weekIndex;
        this.dayIndex = dayIndex;
        this.points = points;
    }

    /**
     * Gets the challenge associated with this completion.
     * Demonstrates information hiding and object composition.
     * @return The Challenge object
     */
    public Challenge getChallenge() { return challenge; }
    
    /**
     * Gets the quantity of activity performed.
     * @return The quantity value
     */
    public int getQuantity() { return quantity; }
    
    /**
     * Gets the week index for 2D array positioning.
     * @return Week index (0-3)
     */
    public int getWeekIndex() { return weekIndex; }
    
    /**
     * Gets the day index for 2D array positioning.
     * @return Day index (0-6)
     */
    public int getDayIndex() { return dayIndex; }
    
    /**
     * Gets the points earned for this completion.
     * @return Points value
     */
    public int getPoints() { return points; }
}