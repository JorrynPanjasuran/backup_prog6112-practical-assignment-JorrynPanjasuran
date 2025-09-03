/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ecoheroapp;

/**
 * Abstract base class representing an environmental challenge in the EcoHero application.
 * This class demonstrates inheritance principles by providing a common structure
 * for all challenge types while allowing subclasses to implement their own scoring logic.
 * Information hiding is achieved through private fields and public getter methods.
 * 
 * @author jorry
 */
public abstract class Challenge {
    
    // Private fields demonstrate information hiding
    private final String id;
    private final String name;
    private final String type;     // RECYCLE / ENERGY / WATER
    private final int basePoints;  // used by subclasses

    /**
     * Protected constructor enforces inheritance - only subclasses can create instances.
     * Demonstrates constructor usage and parameter passing to initialize fields.
     * 
     * @param id Unique challenge identifier
     * @param name Display name for the challenge
     * @param type Category of challenge (RECYCLE/ENERGY/WATER)
     * @param basePoints Points used in subclass scoring calculations
     */
    protected Challenge(String id, String name, String type, int basePoints) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.basePoints = basePoints;
    }

    /**
     * Gets the unique identifier for this challenge.
     * Demonstrates information hiding with getter method.
     * @return The challenge ID
     */
    public String getId() { return id; }
    
    /**
     * Gets the display name for this challenge.
     * @return The challenge name
     */
    public String getName() { return name; }
    
    /**
     * Gets the category type for this challenge.
     * @return The challenge type (RECYCLE, ENERGY, or WATER)
     */
    public String getType() { return type; }
    
    /**
     * Gets the base points value used in scoring calculations.
     * Protected access allows subclasses to use this value.
     * @return The base points value
     */
    public int getBasePoints() { return basePoints; }

    /**
     * Abstract method that subclasses must implement to define their scoring logic.
     * This method demonstrates polymorphism - each subclass provides its own
     * implementation based on the specific challenge type.
     * 
     * @param quantity The amount of the activity performed (items recycled, minutes saved, etc.)
     * @return The calculated points for this completion
     */
    public abstract int computePoints(int quantity);
}